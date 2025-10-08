package com.tencent.youtu.sdkkitframework.common;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Log;
import com.tencent.wxmm.v2encoder;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class YTImageData {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "YTImageData";
    public String checksum;
    public int height;
    public byte[] imgData;
    public int width;
    public float[] xys;

    public YTImageData() {
    }

    private int[] convertBGRByteToColor(byte[] bArr) {
        int i16;
        int length = bArr.length;
        if (length == 0) {
            return null;
        }
        int i17 = 0;
        int i18 = length % 3 != 0 ? 1 : 0;
        int i19 = (length / 3) + i18;
        int[] iArr = new int[i19];
        if (i18 == 0) {
            while (i17 < i19) {
                int i26 = i17 * 3;
                iArr[i17] = ((bArr[i26 + 2] << v2encoder.enumCODEC_vcodec2) & 16711680) | (bArr[i26] & 255) | ((bArr[i26 + 1] << 8) & 65280) | (-16777216);
                i17++;
            }
        } else {
            while (true) {
                i16 = i19 - 1;
                if (i17 >= i16) {
                    break;
                }
                int i27 = i17 * 3;
                iArr[i17] = ((bArr[i27 + 2] << v2encoder.enumCODEC_vcodec2) & 16711680) | (bArr[i27] & 255) | ((bArr[i27 + 1] << 8) & 65280) | (-16777216);
                i17++;
            }
            iArr[i16] = -16777216;
        }
        return iArr;
    }

    private int[] convertRGBByteToColor(byte[] bArr) {
        int i16;
        int length = bArr.length;
        if (length == 0) {
            return null;
        }
        int i17 = 0;
        int i18 = length % 3 != 0 ? 1 : 0;
        int i19 = (length / 3) + i18;
        int[] iArr = new int[i19];
        if (i18 == 0) {
            while (i17 < i19) {
                int i26 = i17 * 3;
                iArr[i17] = (bArr[i26 + 2] & 255) | ((bArr[i26] << v2encoder.enumCODEC_vcodec2) & 16711680) | ((bArr[i26 + 1] << 8) & 65280) | (-16777216);
                i17++;
            }
        } else {
            while (true) {
                i16 = i19 - 1;
                if (i17 >= i16) {
                    break;
                }
                int i27 = i17 * 3;
                iArr[i17] = (bArr[i27 + 2] & 255) | ((bArr[i27] << v2encoder.enumCODEC_vcodec2) & 16711680) | ((bArr[i27 + 1] << 8) & 65280) | (-16777216);
                i17++;
            }
            iArr[i16] = -16777216;
        }
        return iArr;
    }

    public Bitmap bgr2Bitmap() {
        int[] iArrConvertBGRByteToColor = convertBGRByteToColor(this.imgData);
        int i16 = this.width;
        return Bitmap.createBitmap(iArrConvertBGRByteToColor, 0, i16, i16, this.height, Bitmap.Config.ARGB_8888);
    }

    public byte[] bgr2JPEG() {
        return bgr2JPEG(100);
    }

    public Object clone() {
        YTImageData yTImageData = new YTImageData();
        yTImageData.imgData = (byte[]) this.imgData.clone();
        yTImageData.width = this.width;
        yTImageData.height = this.height;
        return yTImageData;
    }

    public byte[] compressBitmap(int i16) {
        byte[] bArr = this.imgData;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapDecodeByteArray.compress(Bitmap.CompressFormat.JPEG, i16, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public int getHeight() {
        return this.height;
    }

    public byte[] getImgData() {
        return this.imgData;
    }

    public int getWidth() {
        return this.width;
    }

    public Bitmap jpeg2Bitmap() {
        byte[] bArr = this.imgData;
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }

    public void resize(int i16, int i17, int i18) {
        Bitmap bitmapJpeg2Bitmap = jpeg2Bitmap();
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapJpeg2Bitmap, i16, i17, true);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i18, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        bitmapJpeg2Bitmap.recycle();
        this.width = i16;
        this.height = i17;
        this.imgData = byteArray;
    }

    public void setHeight(int i16) {
        this.height = i16;
    }

    public void setImgData(byte[] bArr) {
        this.imgData = bArr;
    }

    public void setWidth(int i16) {
        this.width = i16;
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("img", new String(this.imgData));
            jSONObject.put("checksum", this.checksum);
            return jSONObject;
        } catch (JSONException e16) {
            YtLogger.e(TAG, "video data tojson error:" + Log.getStackTraceString(e16));
            return new JSONObject();
        }
    }

    public String toString() {
        return "ImageData{imgDataSize=" + this.imgData.length + ", width=" + this.width + ", height=" + this.height + '}';
    }

    public void writeImg2LocalDisk(Bitmap bitmap, String str, String str2) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(FileUtils.createFile(str, str2));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException | IOException unused) {
        }
    }

    public void writeImgByteArray2LocalDisk(String str, String str2) throws IOException {
        File fileCreateFile = FileUtils.createFile(str, str2);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.imgData);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateFile);
            byte[] bArr = new byte[1024];
            while (true) {
                int i16 = byteArrayInputStream.read(bArr);
                if (i16 == -1) {
                    fileOutputStream.close();
                    byteArrayInputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i16);
            }
        } catch (FileNotFoundException e16) {
            throw new RuntimeException(e16);
        } catch (IOException e17) {
            throw new RuntimeException(e17);
        }
    }

    public void writeJPEGImg2LocalDisk(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        File fileCreateFile = FileUtils.createFile(str, str2);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(fileCreateFile);
            } catch (Exception unused) {
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                fileOutputStream.write(this.imgData);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception unused2) {
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
            } catch (Throwable th7) {
                th = th7;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException unused4) {
        }
    }

    public Bitmap yuv2Bitmap() {
        YuvImage yuvImage = new YuvImage(this.imgData, 17, this.width, this.height, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, yuvImage.getWidth(), yuvImage.getHeight()), 95, byteArrayOutputStream);
        return BitmapFactory.decodeByteArray(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
    }

    public byte[] yuv2JPEG(int i16) {
        YuvImage yuvImage = new YuvImage(this.imgData, 17, this.width, this.height, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, yuvImage.getWidth(), yuvImage.getHeight()), i16, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public YTImageData(byte[] bArr, int i16, int i17) {
        this.imgData = bArr;
        this.width = i16;
        this.height = i17;
    }

    public byte[] bgr2JPEG(int i16) {
        int[] iArrConvertBGRByteToColor = convertBGRByteToColor((byte[]) this.imgData.clone());
        int i17 = this.width;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArrConvertBGRByteToColor, 0, i17, i17, this.height, Bitmap.Config.ARGB_8888);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, i16, byteArrayOutputStream);
        bitmapCreateBitmap.recycle();
        return byteArrayOutputStream.toByteArray();
    }

    public YTImageData(byte[] bArr, float[] fArr, int i16, int i17) {
        this.imgData = bArr;
        this.xys = fArr;
        this.width = i16;
        this.height = i17;
    }
}
