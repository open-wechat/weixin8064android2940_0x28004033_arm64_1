package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes3.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final o2 f66032d = new o2();

    public o2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_music_search_direct_search_enabel, v55.y.RepairerConfig_Maas_DirectSearchEnable_Int, 1) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasAlbumTemplateGlobalConfig", "enableDirectSearch: " + z16, null);
        return Boolean.valueOf(z16);
    }
}
