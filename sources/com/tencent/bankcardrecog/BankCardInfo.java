package com.tencent.bankcardrecog;

import com.tenpay.ndk.Encrypt;

/* loaded from: classes10.dex */
public class BankCardInfo {
    public byte[] bitmapData;
    private int cardNumLen = 0;
    private String cardNum = "";
    private int[] rectY = new int[20];
    private int[] rectX = new int[20];
    public int width = 0;
    public int height = 0;
    public int bitmapLen = 0;

    public BankCardInfo(int i16, int i17) {
        double d16 = i16;
        this.bitmapData = new byte[(((int) (0.8d * d16)) * ((int) (d16 * 0.52d)) * 3) + 54];
    }

    public String getCardNum() {
        Encrypt encrypt = new Encrypt();
        return encrypt.desedeEncode(this.cardNum, encrypt.getRandomKey());
    }

    public int getCardNumLen() {
        return this.cardNumLen;
    }

    public int[] getRectX() {
        return this.rectX;
    }

    public int[] getRectY() {
        return this.rectY;
    }

    public void setCardNum(String str) {
        this.cardNum = str;
    }

    public void setCardNumLen(int i16) {
        this.cardNumLen = i16;
    }

    public void setRectX(int[] iArr) {
        this.rectX = iArr;
    }

    public void setRectY(int[] iArr) {
        this.rectY = iArr;
    }
}
