package com.tencent.qqpinyin.voicerecoapi;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f201874a = null;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f201875b = null;

    /* renamed from: c, reason: collision with root package name */
    public long f201876c = 0;

    /* renamed from: d, reason: collision with root package name */
    public long f201877d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final TRSpeexNative f201878e = new TRSpeexNative();

    public byte[] a(byte[] bArr, int i16, int i17) throws b {
        long j16 = this.f201877d;
        if (j16 == 0) {
            throw new b(-102);
        }
        if (bArr == null || bArr.length == 0) {
            throw new b(-104);
        }
        int iNativeTRSpeexDecode = this.f201878e.nativeTRSpeexDecode(j16, bArr, i16, i17, this.f201875b);
        if (iNativeTRSpeexDecode < 0) {
            throw new b(iNativeTRSpeexDecode);
        }
        if (iNativeTRSpeexDecode == 0) {
            return null;
        }
        byte[] bArr2 = new byte[iNativeTRSpeexDecode];
        System.arraycopy(this.f201875b, 0, bArr2, 0, iNativeTRSpeexDecode);
        return bArr2;
    }

    public int b() {
        if (this.f201877d != 0) {
            return -103;
        }
        long jNativeTRSpeexDecodeInit = this.f201878e.nativeTRSpeexDecodeInit();
        if (jNativeTRSpeexDecodeInit == -1) {
            return (int) jNativeTRSpeexDecodeInit;
        }
        this.f201877d = jNativeTRSpeexDecodeInit;
        this.f201875b = new byte[30000];
        return 0;
    }

    public int c() {
        long j16 = this.f201877d;
        if (j16 == 0) {
            return -102;
        }
        this.f201875b = null;
        int iNativeTRSpeexDecodeRelease = this.f201878e.nativeTRSpeexDecodeRelease(j16);
        this.f201877d = 0L;
        return iNativeTRSpeexDecodeRelease;
    }

    public byte[] d(byte[] bArr, int i16, int i17) throws b {
        long j16 = this.f201876c;
        if (j16 == 0) {
            throw new b(-102);
        }
        if (bArr == null || bArr.length == 0) {
            throw new b(-104);
        }
        int iNativeTRSpeexEncode = this.f201878e.nativeTRSpeexEncode(j16, bArr, i16, i17, this.f201874a);
        if (iNativeTRSpeexEncode < 0) {
            throw new b(iNativeTRSpeexEncode);
        }
        if (iNativeTRSpeexEncode == 0) {
            return null;
        }
        byte[] bArr2 = new byte[iNativeTRSpeexEncode];
        System.arraycopy(this.f201874a, 0, bArr2, 0, iNativeTRSpeexEncode);
        return bArr2;
    }

    public int e() {
        if (this.f201876c != 0) {
            return -103;
        }
        long jNativeTRSpeexInit = this.f201878e.nativeTRSpeexInit();
        if (jNativeTRSpeexInit == -1) {
            return (int) jNativeTRSpeexInit;
        }
        this.f201876c = jNativeTRSpeexInit;
        this.f201874a = new byte[20000];
        return 0;
    }

    public int f() {
        long j16 = this.f201876c;
        if (j16 == 0) {
            return -102;
        }
        this.f201874a = null;
        int iNativeTRSpeexRelease = this.f201878e.nativeTRSpeexRelease(j16);
        this.f201876c = 0L;
        return iNativeTRSpeexRelease;
    }
}
