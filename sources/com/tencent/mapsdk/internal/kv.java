package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* loaded from: classes11.dex */
public final class kv {

    /* renamed from: a, reason: collision with root package name */
    private static final int f31630a = 49152;

    public static File a(File file, String str) throws IOException {
        if (file == null || !file.exists()) {
            return null;
        }
        File file2 = new File(str, file.getName() + ".zip");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
        try {
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file3 : fileArrListFiles) {
                        a(file3, zipOutputStream, file.getName());
                    }
                }
            } else {
                a(file, zipOutputStream, (String) null);
            }
            fileOutputStream.flush();
            zipOutputStream.finish();
            return file2;
        } finally {
            fileOutputStream.close();
            zipOutputStream.close();
        }
    }

    public static void b(File file, String str) throws IOException {
        a(file, str, (FilenameFilter) null);
    }

    private static void c(File file, String str) {
        try {
            a(new FileInputStream(file), new File(str));
        } catch (Exception unused) {
        }
    }

    private static byte[] b(byte[] bArr) {
        return a(bArr, bArr.length);
    }

    private static byte[] c(byte[] bArr) {
        return a(new ByteArrayInputStream(bArr));
    }

    private static void a(File file, ZipOutputStream zipOutputStream, String str) throws IOException {
        String name;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (!file2.isDirectory()) {
                        name = str;
                    } else if (TextUtils.isEmpty(str)) {
                        name = file2.getName();
                    } else {
                        name = str + File.separator + file2.getName();
                    }
                    a(file2, zipOutputStream, name);
                }
                return;
            }
            return;
        }
        byte[] bArr = new byte[f31630a];
        FileInputStream fileInputStream = new FileInputStream(file);
        zipOutputStream.setLevel(9);
        zipOutputStream.setMethod(8);
        zipOutputStream.putNextEntry(new ZipEntry(TextUtils.isEmpty(str) ? file.getName() : str + File.separator + file.getName()));
        while (true) {
            int i16 = fileInputStream.read(bArr);
            if (i16 != -1) {
                zipOutputStream.write(bArr, 0, i16);
            } else {
                zipOutputStream.closeEntry();
                fileInputStream.close();
                return;
            }
        }
    }

    public static void a(File file, String str, FilenameFilter filenameFilter) throws IOException {
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        ZipFile zipFile = new ZipFile(file);
        byte[] bArr = new byte[f31630a];
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            String name = zipEntryNextElement.getName();
            if (name == null || (!name.contains("../") && !name.contains(".."))) {
                if (filenameFilter == null || filenameFilter.accept(file2, zipEntryNextElement.getName())) {
                    if (zipEntryNextElement.isDirectory()) {
                        new File(str + File.separator + zipEntryNextElement.getName()).mkdir();
                    } else {
                        InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                        File file3 = new File(str + File.separator + zipEntryNextElement.getName());
                        if (!file3.exists()) {
                            File parentFile = file3.getParentFile();
                            if (!parentFile.exists()) {
                                parentFile.mkdirs();
                            }
                            file3.createNewFile();
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        while (true) {
                            int i16 = inputStream.read(bArr);
                            if (i16 <= 0) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i16);
                            }
                        }
                        fileOutputStream.flush();
                        inputStream.close();
                        fileOutputStream.close();
                    }
                }
            }
        }
        zipFile.close();
    }

    private static byte[] a(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream);
        try {
            deflaterOutputStream.write(bArr, 0, bArr.length);
            deflaterOutputStream.finish();
            deflaterOutputStream.flush();
            deflaterOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Exception unused) {
            return null;
        }
    }

    private static byte[] a(byte[] bArr, int i16) throws IOException {
        int i17;
        InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr, 0, i16));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[1024];
        do {
            try {
                try {
                    i17 = inflaterInputStream.read(bArr2);
                    if (i17 > 0) {
                        byteArrayOutputStream.write(bArr2, 0, i17);
                    }
                } catch (IOException unused) {
                    return null;
                }
            } catch (IOException unused2) {
                inflaterInputStream.close();
                return null;
            }
        } while (i17 > 0);
        inflaterInputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused3) {
        }
        return byteArray;
    }

    public static void a(InputStream inputStream, File file) throws IOException {
        if (!file.exists()) {
            file.mkdirs();
        }
        ZipInputStream zipInputStream = new ZipInputStream(inputStream);
        byte[] bArr = new byte[f31630a];
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name == null || (!name.contains("../") && !name.contains(".."))) {
                if (nextEntry.isDirectory()) {
                    new File(file + File.separator + nextEntry.getName().substring(0, r2.length() - 1)).mkdir();
                } else {
                    File file2 = new File(file, File.separator + nextEntry.getName());
                    if (!file2.exists()) {
                        File parentFile = file2.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        file2.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    while (true) {
                        int i16 = zipInputStream.read(bArr);
                        if (i16 <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i16);
                        }
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
        }
        inputStream.close();
        zipInputStream.close();
    }

    public static boolean a(File[] fileArr, File file, String str) throws Throwable {
        if (fileArr == null || fileArr.length <= 0) {
            return false;
        }
        File fileA = ks.a(file, str);
        for (File file2 : fileArr) {
            ks.b(file2, fileA);
        }
        try {
            a(fileA, file.getAbsolutePath());
            ks.f(fileA);
            return true;
        } catch (Exception unused) {
            ks.f(fileA);
            return false;
        } catch (Throwable th6) {
            ks.f(fileA);
            throw th6;
        }
    }

    private static byte[] a(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
        } catch (IOException unused) {
            byteArrayOutputStream = null;
        } catch (Throwable th6) {
            th = th6;
            byteArrayOutputStream = null;
        }
        if (!TextUtils.isEmpty(str)) {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            } catch (IOException unused2) {
            } catch (Throwable th7) {
                th = th7;
            }
            try {
                gZIPOutputStream.write(str.getBytes(rv.f32703b));
                gZIPOutputStream.finish();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kt.a(gZIPOutputStream);
                kt.a(byteArrayOutputStream);
                return byteArray;
            } catch (IOException unused3) {
                gZIPOutputStream2 = gZIPOutputStream;
                kt.a(gZIPOutputStream2);
                kt.a(byteArrayOutputStream);
                return new byte[0];
            } catch (Throwable th8) {
                th = th8;
                gZIPOutputStream2 = gZIPOutputStream;
                kt.a(gZIPOutputStream2);
                kt.a(byteArrayOutputStream);
                throw th;
            }
        }
        kt.a((Closeable) null);
        kt.a((Closeable) null);
        return new byte[0];
    }

    public static byte[] a(InputStream inputStream) throws Throwable {
        GZIPInputStream gZIPInputStream;
        GZIPInputStream gZIPInputStream2 = null;
        if (inputStream != null) {
            try {
                gZIPInputStream = new GZIPInputStream(inputStream);
            } catch (IOException unused) {
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                byte[] bArrB = kt.b(gZIPInputStream);
                kt.a((Closeable) gZIPInputStream);
                return bArrB;
            } catch (IOException unused2) {
                gZIPInputStream2 = gZIPInputStream;
            } catch (Throwable th7) {
                th = th7;
                gZIPInputStream2 = gZIPInputStream;
                kt.a((Closeable) gZIPInputStream2);
                throw th;
            }
        }
        kt.a((Closeable) gZIPInputStream2);
        return new byte[0];
    }
}
