package tq4;

/* loaded from: classes11.dex */
public class oh extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f366647a = null;

    /* renamed from: b, reason: collision with root package name */
    public long f366648b = -1;

    @Override // tq4.og
    public int getCmdId() {
        return 1000000190;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 268369922;
    }

    @Override // tq4.og
    public boolean getShortSupport() {
        return false;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        byte[] bArr = new byte[this.f366647a.length + 8];
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.f366648b);
        bArr[0] = (byte) ((iCurrentTimeMillis >> 24) & 255);
        bArr[1] = (byte) ((iCurrentTimeMillis >> 16) & 255);
        bArr[2] = (byte) ((iCurrentTimeMillis >> 8) & 255);
        bArr[3] = (byte) (iCurrentTimeMillis & 255);
        byte[] bArr2 = this.f366647a;
        bArr[4] = (byte) ((bArr2.length >> 24) & 255);
        bArr[5] = (byte) ((bArr2.length >> 16) & 255);
        bArr[6] = (byte) ((bArr2.length >> 8) & 255);
        bArr[7] = (byte) (bArr2.length & 255);
        System.arraycopy(bArr2, 0, bArr, 8, bArr2.length);
        com.tencent.mm.sdk.platformtools.x8.j(bArr);
        return bArr;
    }
}
