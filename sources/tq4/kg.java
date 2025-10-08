package tq4;

import wq4.qe6;

/* loaded from: classes11.dex */
public abstract class kg extends pg implements ng {

    /* renamed from: b */
    public String f366613b;

    /* renamed from: c */
    public byte[] f366614c;

    /* renamed from: d */
    public byte[] f366615d;

    /* renamed from: e */
    public byte[] f366616e;

    /* renamed from: f */
    public byte[] f366617f;

    /* renamed from: a */
    public qe6 f366612a = new qe6();

    /* renamed from: g */
    public int f366618g = 0;

    public void a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f366615d = bArr;
        this.f366616e = bArr2;
        this.f366617f = bArr3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAuth", "summerauths setSession [%s] [%s], [%s]", com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(bArr)), com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(this.f366616e)), com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(this.f366617f)));
    }

    @Override // tq4.pg
    public byte[] getAuthResponse() {
        try {
            return this.f366612a.toByteArray();
        } catch (Exception unused) {
            return null;
        }
    }
}
