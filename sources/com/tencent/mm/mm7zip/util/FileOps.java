package com.tencent.mm.mm7zip.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes6.dex */
public class FileOps {
    public static void deleteFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static boolean exists(String str) {
        return new File(str).exists();
    }

    public static String getParentPath(String str) {
        int iLastIndexOf = str.lastIndexOf(File.separatorChar);
        if (iLastIndexOf <= 0) {
            return null;
        }
        return str.substring(0, iLastIndexOf);
    }

    public static void makeSureExist(String str, boolean z16) throws IOException {
        File file = new File(str);
        if (z16) {
            file.mkdirs();
            return;
        }
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    public static int unzipFolder(String str, String str2) throws Throwable {
        ZipInputStream zipInputStream = null;
        try {
            ZipInputStream zipInputStream2 = new ZipInputStream(new FileInputStream(str));
            try {
                HashSet hashSet = new HashSet();
                byte[] bArr = new byte[4096];
                while (true) {
                    ZipEntry nextEntry = zipInputStream2.getNextEntry();
                    if (nextEntry != null) {
                        String name = nextEntry.getName();
                        if (!name.contains("../") && !name.contains("..\\")) {
                            if (nextEntry.isDirectory()) {
                                String strSubstring = name.substring(0, name.length() - 1);
                                if (hashSet.add(strSubstring)) {
                                    new File(str2 + File.separator + strSubstring).mkdirs();
                                }
                            } else {
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(str2);
                                String str3 = File.separator;
                                sb6.append(str3);
                                sb6.append(name);
                                File file = new File(sb6.toString());
                                String parentPath = getParentPath(name);
                                if (parentPath != null && hashSet.add(parentPath)) {
                                    new File(str2 + str3 + parentPath).mkdirs();
                                }
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                while (true) {
                                    int i16 = zipInputStream2.read(bArr);
                                    if (i16 == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, i16);
                                }
                                fileOutputStream.close();
                            }
                        }
                    } else {
                        try {
                            break;
                        } catch (IOException unused) {
                        }
                    }
                }
                zipInputStream2.close();
                return 0;
            } catch (FileNotFoundException unused2) {
                zipInputStream = zipInputStream2;
                if (zipInputStream != null) {
                    try {
                        zipInputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return -1;
            } catch (IOException unused4) {
                zipInputStream = zipInputStream2;
                if (zipInputStream == null) {
                    return -2;
                }
                try {
                    zipInputStream.close();
                    return -2;
                } catch (IOException unused5) {
                    return -2;
                }
            } catch (Throwable th6) {
                th = th6;
                zipInputStream = zipInputStream2;
                if (zipInputStream != null) {
                    try {
                        zipInputStream.close();
                    } catch (IOException unused6) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused7) {
        } catch (IOException unused8) {
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
