package tq4;

import wq4.mk4;

/* loaded from: classes11.dex */
public class rh extends pg implements ng {

    /* renamed from: b */
    public byte[] f366662b;

    /* renamed from: c */
    public byte[] f366663c;

    /* renamed from: d */
    public byte[] f366664d;

    /* renamed from: e */
    public byte[] f366665e;

    /* renamed from: a */
    public mk4 f366661a = new mk4();

    /* renamed from: f */
    public int f366666f = 0;

    public void a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f366663c = bArr;
        this.f366664d = bArr2;
        this.f366665e = bArr3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReg2.Resp", "summerauths setSession [%s] [%s] [%s]", com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(bArr)), com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(this.f366664d)), com.tencent.mm.sdk.platformtools.x8.G1(com.tencent.mm.sdk.platformtools.x8.j(this.f366665e)));
    }

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        this.f366666f = 0;
        mk4 mk4Var = (mk4) new mk4().parseFrom(bArr);
        this.f366661a = mk4Var;
        qg.b(this, mk4Var.getBaseResponse());
        this.f366666f = 0;
        return this.f366661a.getBaseResponse().f403044d;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 0;
    }

    @Override // tq4.pg
    public byte[] getNewRegResponse() {
        try {
            return this.f366661a.toByteArray();
        } catch (Exception unused) {
            return null;
        }
    }
}
