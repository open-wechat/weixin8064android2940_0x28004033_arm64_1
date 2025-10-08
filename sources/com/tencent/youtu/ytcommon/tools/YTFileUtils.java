package com.tencent.youtu.ytcommon.tools;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes6.dex */
public class YTFileUtils {
    private YTFileUtils() {
        throw new AssertionError();
    }

    public static boolean copyAsset(AssetManager assetManager, String str, String str2) throws IOException {
        try {
            InputStream inputStreamOpen = assetManager.open(str);
            new File(str2).createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            copyFile(inputStreamOpen, fileOutputStream);
            inputStreamOpen.close();
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i16 = inputStream.read(bArr);
            if (i16 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i16);
            }
        }
    }

    public static void copyFileOrDir(AssetManager assetManager, String str, String str2) throws IOException {
        try {
            String[] list = assetManager.list(str);
            if (list.length == 0) {
                copyAsset(assetManager, str, str2 + "/" + str);
                return;
            }
            String str3 = File.separator;
            File file = new File(str2.endsWith(str3) ? str2 + str : str2 + str3 + str);
            if (!file.exists()) {
                file.mkdir();
            }
            for (String str4 : list) {
                copyFileOrDir(assetManager, str + "/" + str4, str2);
            }
        } catch (IOException unused) {
        }
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        Bitmap bitmapCreateBitmap = (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) ? Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static String getLastPathComponent(String str) {
        String[] strArrSplit = str.split("/");
        return strArrSplit.length == 0 ? "" : strArrSplit[strArrSplit.length - 1];
    }

    public static StringBuilder readAssetFile(Context context, String str) throws Throwable {
        StringBuilder sb6 = new StringBuilder("");
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open(str)));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            try {
                                bufferedReader2.close();
                                return sb6;
                            } catch (IOException e16) {
                                throw new RuntimeException("IOException occurred. ", e16);
                            }
                        }
                        if (!sb6.toString().equals("")) {
                            sb6.append(APLogFileUtil.SEPARATOR_LINE);
                        }
                        sb6.append(line);
                    } catch (IOException e17) {
                        e = e17;
                        throw new RuntimeException("IOException occurred. ", e);
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e18) {
                                throw new RuntimeException("IOException occurred. ", e18);
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e19) {
                e = e19;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static StringBuilder readFile(String str) throws Throwable {
        File file = new File(str);
        StringBuilder sb6 = new StringBuilder("");
        BufferedReader bufferedReader = null;
        if (!file.isFile()) {
            return null;
        }
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            try {
                                bufferedReader2.close();
                                return sb6;
                            } catch (IOException e16) {
                                throw new RuntimeException("IOException occurred. ", e16);
                            }
                        }
                        if (!sb6.toString().equals("")) {
                            sb6.append(APLogFileUtil.SEPARATOR_LINE);
                        }
                        sb6.append(line);
                    } catch (IOException e17) {
                        e = e17;
                        bufferedReader = bufferedReader2;
                        throw new RuntimeException("IOException occurred. ", e);
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e18) {
                                throw new RuntimeException("IOException occurred. ", e18);
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException e19) {
            e = e19;
        }
    }

    public static boolean zipFileAtPath(String str, String str2) throws IOException {
        File file = new File(str);
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(str2)));
            if (!file.isDirectory()) {
                byte[] bArr = new byte[2048];
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(str), 2048);
                zipOutputStream.putNextEntry(new ZipEntry(getLastPathComponent(str)));
                while (true) {
                    int i16 = bufferedInputStream.read(bArr, 0, 2048);
                    if (i16 == -1) {
                        break;
                    }
                    zipOutputStream.write(bArr, 0, i16);
                }
            } else {
                zipSubFolder(zipOutputStream, file, file.getParent().length());
            }
            zipOutputStream.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static void zipSubFolder(ZipOutputStream zipOutputStream, File file, int i16) throws IOException {
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                zipSubFolder(zipOutputStream, file2, i16);
            } else {
                byte[] bArr = new byte[2048];
                String path = file2.getPath();
                String strSubstring = path.substring(i16);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(path), 2048);
                zipOutputStream.putNextEntry(new ZipEntry(strSubstring));
                while (true) {
                    int i17 = bufferedInputStream.read(bArr, 0, 2048);
                    if (i17 == -1) {
                        break;
                    } else {
                        zipOutputStream.write(bArr, 0, i17);
                    }
                }
                bufferedInputStream.close();
            }
        }
    }
}
