package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f187521d = new i0();

    public i0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = yy0.t1.f440489a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((gu.t0) ((iu.i) bv4.n0.c(iu.i.class))).getClass();
        if (gu.r.f256012a.f()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsNoticeMsgRepository", "batchExposedTmplMsg", null);
            com.tencent.wechat.mm.brand_service.e0 e0VarC = cv.n2.f206282a.c();
            if (e0VarC != null) {
                e0VarC.g(2147483647L, vu.d.f386160a);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsComponent", "onChattingPause batchSetReaded cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return oh5.f0.f319900a;
    }
}
