package tq4;

import wq4.nh5;

/* loaded from: classes11.dex */
public class tg extends og implements mg {

    /* renamed from: a, reason: collision with root package name */
    public final wq4.vg f366669a = new wq4.vg();

    @Override // tq4.mg
    public int getFuncId() {
        return 145;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        setRsaInfo(bi.d());
        nh5 nh5Var = new nh5();
        nh5Var.d(com.tencent.mm.sdk.platformtools.x8.r0());
        wq4.vg vgVar = this.f366669a;
        vgVar.f412484q = nh5Var;
        vgVar.setBaseRequest(qg.a(this));
        return vgVar.toByteArray();
    }
}
