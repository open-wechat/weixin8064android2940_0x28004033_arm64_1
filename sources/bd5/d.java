package bd5;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.tencent.shadow.core.common.InstalledApk;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import dalvik.system.DexClassLoader;
import dalvik.system.InMemoryDexClassLoader;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes11.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f14673a = LoggerFactory.getLogger("Shadow.DexClassLoaderHelper");

    public static ClassLoader a(InstalledApk installedApk, ClassLoader classLoader) {
        f14673a.info("DexClassLoaderHelper create for %s", installedApk);
        if (installedApk.apkFilePath == null && installedApk.apkFd == null) {
            throw new IllegalArgumentException("InstalledApk not accept to ApkClassLoader");
        }
        ParcelFileDescriptor parcelFileDescriptor = installedApk.apkFd;
        if (parcelFileDescriptor != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                return new InMemoryDexClassLoader(c(parcelFileDescriptor), installedApk.libraryPath, classLoader);
            }
            throw new IllegalStateException("Android Q\u53ca\u4ee5\u4e0a\u7cfb\u7edfInMemoryDexClassLoader\u624d\u5f00\u59cb\u652f\u6301\u6307\u5b9alibrarySearchPath(load(libName)\u63a5\u53e3\u9700\u8981)");
        }
        File file = new File(installedApk.apkFilePath);
        if (file.exists()) {
            file.setReadable(true, false);
            file.setWritable(false, false);
        }
        return new DexClassLoader(installedApk.apkFilePath, installedApk.oDexPath, installedApk.libraryPath, classLoader);
    }

    public static ByteBuffer[] b(FileInputStream fileInputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(fileInputStream));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                zipInputStream.close();
                zipInputStream.close();
                ByteBuffer[] byteBufferArr = new ByteBuffer[arrayList.size()];
                arrayList.toArray(byteBufferArr);
                return byteBufferArr;
            }
            if (nextEntry.getName().endsWith(ShareConstants.DEX_SUFFIX)) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[16384];
                while (true) {
                    int i16 = zipInputStream.read(bArr);
                    if (i16 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i16);
                }
                arrayList.add(ByteBuffer.wrap(byteArrayOutputStream.toByteArray()));
            }
            zipInputStream.closeEntry();
        }
    }

    public static ByteBuffer[] c(ParcelFileDescriptor parcelFileDescriptor) throws ErrnoException {
        try {
            Os.lseek(parcelFileDescriptor.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
            return b(new FileInputStream(parcelFileDescriptor.getFileDescriptor()));
        } catch (ErrnoException e16) {
            throw new RuntimeException(e16);
        } catch (IOException e17) {
            throw new RuntimeException(e17);
        }
    }
}
