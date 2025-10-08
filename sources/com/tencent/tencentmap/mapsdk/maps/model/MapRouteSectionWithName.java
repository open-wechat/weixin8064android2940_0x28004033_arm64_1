package com.tencent.tencentmap.mapsdk.maps.model;

/* loaded from: classes11.dex */
public class MapRouteSectionWithName {
    public static final int kMaxRoadNameLength = 128;
    public int color;
    public int endNum;
    public String roadName;
    public int startNum;

    public static int byteLength() {
        return 140;
    }

    private byte[] intToBytes(int i16) {
        return new byte[]{(byte) i16, (byte) (i16 >> 8), (byte) (i16 >> 16), (byte) (i16 >> 24)};
    }

    private byte[] stringToBytes(String str) {
        if (str != null) {
            try {
                return str.getBytes("UTF-16LE");
            } catch (Exception unused) {
            }
        }
        return new byte[0];
    }

    public byte[] toBytes() {
        byte[] bArr = new byte[byteLength()];
        System.arraycopy(intToBytes(this.startNum), 0, bArr, 0, 4);
        System.arraycopy(intToBytes(this.endNum), 0, bArr, 4, 4);
        System.arraycopy(intToBytes(this.color), 0, bArr, 8, 4);
        byte[] bArrStringToBytes = stringToBytes(this.roadName);
        if (bArrStringToBytes.length < 128) {
            System.arraycopy(bArrStringToBytes, 0, bArr, 12, bArrStringToBytes.length);
        } else {
            System.arraycopy(bArrStringToBytes, 0, bArr, 12, 128);
        }
        return bArr;
    }
}
