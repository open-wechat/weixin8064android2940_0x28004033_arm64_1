package com.tencent.qqmusicplayerprocess.audio.playermanager;

/* loaded from: classes14.dex */
public class EKeyDecryptor {

    /* renamed from: c, reason: collision with root package name */
    public static boolean f201871c;

    /* renamed from: a, reason: collision with root package name */
    public final Object f201872a;

    /* renamed from: b, reason: collision with root package name */
    public long f201873b;

    public EKeyDecryptor(String str) {
        Object obj = new Object();
        this.f201872a = obj;
        this.f201873b = 0L;
        synchronized (obj) {
            long jCreateInstWidthEKey = createInstWidthEKey(str);
            this.f201873b = jCreateInstWidthEKey;
            int i16 = (jCreateInstWidthEKey > 0L ? 1 : (jCreateInstWidthEKey == 0L ? 0 : -1));
        }
    }

    private native long createInstWidthEKey(String str);

    private native void destroyInst(long j16);

    private native void streamDecrypt(long j16, long j17, byte[] bArr, int i16);

    private native void streamEncrypt(long j16, long j17, byte[] bArr, int i16);

    public void a() {
        synchronized (this.f201872a) {
            long j16 = this.f201873b;
            if (j16 != 0) {
                destroyInst(j16);
                this.f201873b = 0L;
            }
        }
    }

    public boolean b(long j16, byte[] bArr, int i16) {
        synchronized (this.f201872a) {
            long j17 = this.f201873b;
            if (j17 == 0) {
                return false;
            }
            streamDecrypt(j17, j16, bArr, i16);
            return true;
        }
    }
}
