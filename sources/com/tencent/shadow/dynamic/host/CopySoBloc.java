package com.tencent.shadow.dynamic.host;

import android.text.TextUtils;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes10.dex */
public class CopySoBloc {
    private static final Logger mLogger = LoggerFactory.getLogger("Shadow.CopySoBloc");
    private static ConcurrentHashMap<String, Object> sLocks = new ConcurrentHashMap<>();

    public static void copySo(File file, File file2, File file3, String str) {
        String absolutePath = file.getAbsolutePath();
        Object obj = sLocks.get(absolutePath);
        if (obj == null) {
            obj = new Object();
            sLocks.put(absolutePath, obj);
        }
        synchronized (obj) {
            if (!TextUtils.isEmpty(str) && !file3.exists()) {
                if (file2.exists() && file2.isFile()) {
                    throw new RuntimeException("soDir=" + file2.getAbsolutePath() + "\u5df2\u5b58\u5728\uff0c\u4f46\u5b83\u662f\u4e2a\u6587\u4ef6\uff0c\u4e0d\u6562\u8d38\u7136\u5220\u9664");
                }
                file2.mkdirs();
                ZipFile zipFile = null;
                try {
                    try {
                        ZipFile zipFile2 = new ZipFile(file);
                        try {
                            Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                            while (enumerationEntries.hasMoreElements()) {
                                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                                if (zipEntryNextElement.getName().startsWith(str)) {
                                    writeOutZipEntry(zipFile2, zipEntryNextElement, file2, zipEntryNextElement.getName().substring(str.length()));
                                }
                            }
                            try {
                                file3.createNewFile();
                                try {
                                    zipFile2.close();
                                } catch (IOException e16) {
                                    mLogger.warn("zip\u5173\u95ed\u65f6\u51fa\u9519\u5ffd\u7565", (Throwable) e16);
                                }
                            } catch (IOException e17) {
                                throw new RuntimeException("\u521b\u5efaso\u590d\u5236\u5b8c\u6bd5 \u521b\u5efatag\u6587\u4ef6\u5931\u8d25\uff1a" + file3.getAbsolutePath(), e17);
                            }
                        } catch (Exception e18) {
                            e = e18;
                            zipFile = zipFile2;
                            throw new RuntimeException("\u89e3\u538bso \u5931\u8d25 apkFile:" + file.getAbsolutePath() + " abi:" + str, e);
                        } catch (Throwable th6) {
                            th = th6;
                            zipFile = zipFile2;
                            if (zipFile != null) {
                                try {
                                    zipFile.close();
                                } catch (IOException e19) {
                                    mLogger.warn("zip\u5173\u95ed\u65f6\u51fa\u9519\u5ffd\u7565", (Throwable) e19);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Exception e26) {
                    e = e26;
                }
            }
        }
    }

    private static void writeOutInputStream(File file, String str, InputStream inputStream) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(file, str)));
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            byte[] bArr = new byte[8192];
            while (true) {
                int i16 = bufferedInputStream.read(bArr, 0, 8192);
                if (i16 < 0) {
                    bufferedOutputStream.close();
                    return;
                }
                bufferedOutputStream.write(bArr, 0, i16);
            }
        } catch (Throwable th7) {
            th = th7;
            bufferedOutputStream2 = bufferedOutputStream;
            if (bufferedOutputStream2 != null) {
                bufferedOutputStream2.close();
            }
            throw th;
        }
    }

    private static void writeOutZipEntry(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws Throwable {
        InputStream inputStream;
        try {
            inputStream = zipFile.getInputStream(zipEntry);
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
        }
        try {
            writeOutInputStream(file, str, inputStream);
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th7) {
            th = th7;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }
}
