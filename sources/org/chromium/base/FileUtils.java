package org.chromium.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import org.chromium.base.annotations.JNINamespace;

@JNINamespace("base::android")
/* loaded from: classes11.dex */
public class FileUtils {
    public static Function<String, Boolean> DELETE_ALL = new FileUtils$$a();
    private static final String TAG = "FileUtils";
    private byte _hellAccFlag_;

    public interface Natives {
        String getAbsoluteFilePath(String str);
    }

    public static void batchDeleteFiles(List<String> list, Function<String, Boolean> function) {
        for (String str : list) {
            if (function == null || function.apply(str).booleanValue()) {
                if (ContentUriUtils.isContentUri(str)) {
                    ContentUriUtils.delete(str);
                } else {
                    File file = new File(str);
                    if (file.exists()) {
                        recursivelyDeleteFile(file, function);
                    }
                }
            }
        }
    }

    public static void copyStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i16 = inputStream.read(bArr);
            if (i16 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i16);
            }
        }
    }

    public static void copyStreamToFile(InputStream inputStream, File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            Log.i(TAG, "Writing to %s", file);
            copyStream(inputStream, fileOutputStream);
            fileOutputStream.close();
            if (!file2.renameTo(file)) {
                throw new IOException();
            }
        } catch (Throwable th6) {
            try {
                fileOutputStream.close();
            } catch (Throwable th7) {
                th6.addSuppressed(th7);
            }
            throw th6;
        }
    }

    public static String getAbsoluteFilePath(String str) {
        return FileUtilsJni.get().getAbsoluteFilePath(str);
    }

    public static String getExtension(String str) {
        int iLastIndexOf = str.lastIndexOf(47);
        int iLastIndexOf2 = str.lastIndexOf(46);
        return iLastIndexOf >= iLastIndexOf2 ? "" : str.substring(iLastIndexOf2 + 1).toLowerCase(Locale.US);
    }

    public static long getFileSizeBytes(File file) {
        long fileSizeBytes = 0;
        if (file == null) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (File file2 : fileArrListFiles) {
            fileSizeBytes += getFileSizeBytes(file2);
        }
        return fileSizeBytes;
    }

    public static Uri getUriForFile(File file) {
        Uri contentUriFromFile;
        try {
            contentUriFromFile = ContentUriUtils.getContentUriFromFile(file);
        } catch (IllegalArgumentException e16) {
            Log.e(TAG, "Could not create content uri: " + e16);
            contentUriFromFile = null;
        }
        return contentUriFromFile == null ? Uri.fromFile(file) : contentUriFromFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$static$0(String str) {
        return Boolean.TRUE;
    }

    public static Bitmap queryBitmapFromContentProvider(Context context, Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            try {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    Log.w(TAG, "Null ParcelFileDescriptor from uri " + uri);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                if (fileDescriptor == null) {
                    Log.w(TAG, "Null FileDescriptor from uri " + uri);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(fileDescriptor);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "org/chromium/base/FileUtils", "queryBitmapFromContentProvider", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFileDescriptor", "(Ljava/io/FileDescriptor;)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor((FileDescriptor) arrayList.get(0));
                ie0.a.e(obj, bitmapDecodeFileDescriptor, "org/chromium/base/FileUtils", "queryBitmapFromContentProvider", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFileDescriptor", "(Ljava/io/FileDescriptor;)Landroid/graphics/Bitmap;");
                if (bitmapDecodeFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return bitmapDecodeFileDescriptor;
                }
                Log.w(TAG, "Failed to decode image from uri " + uri);
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            } finally {
            }
        } catch (IOException unused) {
            Log.w(TAG, "IO exception when reading uri " + uri);
            return null;
        }
    }

    public static byte[] readStream(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copyStream(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static boolean recursivelyDeleteFile(File file, Function<String, Boolean> function) {
        File[] fileArrListFiles;
        if (!file.exists()) {
            file.delete();
            return true;
        }
        if (function != null && !function.apply(file.getPath()).booleanValue()) {
            return true;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                recursivelyDeleteFile(file2, function);
            }
        }
        boolean zDelete = file.delete();
        if (!zDelete) {
            Log.e(TAG, "Failed to delete: %s", file);
        }
        return zDelete;
    }
}
