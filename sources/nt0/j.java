package nt0;

/* loaded from: classes7.dex */
public abstract class j implements com.tencent.mm.modelbase.t0 {

    /* renamed from: d */
    public static final m f314272d = new m();

    @Override // com.tencent.mm.modelbase.t0
    public void S6(com.tencent.mm.modelbase.r0 r0Var) {
    }

    public com.tencent.mm.storage.i8 b(com.tencent.mm.modelbase.p0 p0Var, String str, String str2, String str3) {
        wq4.b4 b4Var = p0Var.f66635a;
        String str4 = str3.equals(str) ? str2 : str;
        com.tencent.mm.storage.i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(str4, b4Var.f395294r);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseMsgExtension", "summerbadcr dkmsgid prepareMsgInfo svrid:%d localid:%d  from:%s to:%s talker:%s", Long.valueOf(b4Var.f395294r), Long.valueOf(i8VarH2.getMsgId()), str, str2, str4);
        if (i8VarH2.getMsgId() != 0 && i8VarH2.getCreateTime() + 604800000 < g9.m(str4, b4Var.f395291o)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseMsgExtension", "dkmsgid prepareMsgInfo msg Too Old Remove it. svrid:%d localid:%d", Long.valueOf(b4Var.f395294r), Long.valueOf(i8VarH2.getMsgId()));
            g9.f(i8VarH2.getMsgId(), i8VarH2.V0());
            i8VarH2.setMsgId(0L);
        }
        if (i8VarH2.getMsgId() == 0) {
            i8VarH2 = new com.tencent.mm.storage.i8();
            i8VarH2.G1(str4);
            i8VarH2.v1(b4Var.f395294r);
            i8VarH2.h1(g9.m(str4, b4Var.f395291o));
            i8VarH2.setType(b4Var.f395286g);
            String strG = yy0.j1.g(b4Var.f395287h);
            if (strG == null) {
                strG = "";
            }
            i8VarH2.g1(com.tencent.mm.sdk.platformtools.x8.o(strG));
        }
        return i8VarH2;
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x021b  */
    @Override // com.tencent.mm.modelbase.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.modelbase.q0 v5(final com.tencent.mm.modelbase.p0 r29) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.j.v5(com.tencent.mm.modelbase.p0):com.tencent.mm.modelbase.q0");
    }
}
