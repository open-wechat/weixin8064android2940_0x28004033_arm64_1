package gg5;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* loaded from: classes6.dex */
public abstract class u {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(int i16, File file) {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        String[] strArrSplit;
        String str;
        String str2;
        String strB;
        File file2;
        String strB2;
        w3.f("FileListMD5Checker", "checkFileListMd5, version:" + i16 + ", configFile:" + file);
        if (file == null || !file.exists()) {
            w3.g("FileListMD5Checker", "checkFileListMd5, config file not exist");
            return false;
        }
        FileInputStream fileInputStream2 = null;
        try {
            FileInputStream fileInputStream3 = new FileInputStream(file);
            try {
                inputStreamReader2 = new InputStreamReader(fileInputStream3);
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader2);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                v.l(fileInputStream3);
                                v.l(inputStreamReader2);
                                v.l(bufferedReader);
                                return true;
                            }
                            if (!line.isEmpty()) {
                                w3.f("FileListMD5Checker", "checkFileListMd5, line:" + line);
                                strArrSplit = line.split(":");
                                if (strArrSplit != null && strArrSplit.length == 2 && (str = strArrSplit[0]) != null && !str.isEmpty() && (str2 = strArrSplit[1]) != null && !str2.isEmpty()) {
                                    strB = "base.apk".equals(strArrSplit[0]) ? t3.b(i16) : t3.g(i16, strArrSplit[0]);
                                    file2 = new File(strB);
                                    strB2 = y.b(file2, 102400);
                                    if (strB2 == null || !strB2.equalsIgnoreCase(strArrSplit[1])) {
                                        break;
                                    }
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            fileInputStream2 = bufferedReader;
                            inputStreamReader = inputStreamReader2;
                            fileInputStream = fileInputStream2;
                            fileInputStream2 = fileInputStream3;
                            try {
                                w3.d("FileListMD5Checker", "checkFileListMd5 error", th);
                                return false;
                            } finally {
                                v.l(fileInputStream2);
                                v.l(inputStreamReader);
                                v.l(fileInputStream);
                            }
                        }
                    }
                    dg5.a.f211219b = strArrSplit[0];
                    w3.g("FileListMD5Checker", "checkFileListMd5 failed, filePath:" + strB + ", fileMd5:" + strB2 + ", expectedMd5:" + strArrSplit[1]);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("checkResFileListMd5, fileSize:");
                    sb6.append(v.j(file2, false));
                    w3.g("FileListMD5Checker", sb6.toString());
                    v.l(fileInputStream3);
                    v.l(inputStreamReader2);
                    v.l(bufferedReader);
                    return false;
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
                inputStreamReader2 = null;
            }
        } catch (Throwable th9) {
            th = th9;
            fileInputStream = null;
            inputStreamReader = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean b(int i16, File file) {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        String[] strArrSplit;
        String str;
        String str2;
        File file2;
        String strB;
        w3.f("FileListMD5Checker", "checkResFileListMd5, version:" + i16 + ", configFile:" + file);
        if (file == null || !file.exists()) {
            w3.g("FileListMD5Checker", "checkResFileListMd5, config file not exist");
            return false;
        }
        String strF = t3.f(i16);
        FileInputStream fileInputStream2 = null;
        try {
            FileInputStream fileInputStream3 = new FileInputStream(file);
            try {
                inputStreamReader2 = new InputStreamReader(fileInputStream3);
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader2);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                v.l(fileInputStream3);
                                v.l(inputStreamReader2);
                                v.l(bufferedReader);
                                return true;
                            }
                            if (!line.isEmpty()) {
                                w3.f("FileListMD5Checker", "checkResFileListMd5, line:" + line);
                                strArrSplit = line.split(":");
                                if (strArrSplit != null && strArrSplit.length == 2 && (str = strArrSplit[0]) != null && !str.isEmpty() && (str2 = strArrSplit[1]) != null && !str2.isEmpty() && ((strB = y.b((file2 = new File(strF, strArrSplit[0])), 102400)) == null || !strB.equalsIgnoreCase(strArrSplit[1]))) {
                                    break;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            fileInputStream2 = bufferedReader;
                            inputStreamReader = inputStreamReader2;
                            fileInputStream = fileInputStream2;
                            fileInputStream2 = fileInputStream3;
                            try {
                                w3.d("FileListMD5Checker", "checkResFileListMd5 error", th);
                                return false;
                            } finally {
                                v.l(fileInputStream2);
                                v.l(inputStreamReader);
                                v.l(fileInputStream);
                            }
                        }
                    }
                    dg5.a.f211218a = strArrSplit[0];
                    w3.g("FileListMD5Checker", "checkResFileListMd5 failed, resFile:" + strArrSplit[0] + ", fileMd5:" + strB + ", expectedMd5:" + strArrSplit[1]);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("checkResFileListMd5, fileSize:");
                    sb6.append(v.j(file2, false));
                    w3.g("FileListMD5Checker", sb6.toString());
                    v.l(fileInputStream3);
                    v.l(inputStreamReader2);
                    v.l(bufferedReader);
                    return false;
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
                inputStreamReader2 = null;
            }
        } catch (Throwable th9) {
            th = th9;
            fileInputStream = null;
            inputStreamReader = null;
        }
    }
}
