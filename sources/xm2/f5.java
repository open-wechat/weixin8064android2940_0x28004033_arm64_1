package xm2;

import com.tencent.thumbplayer.api.TPOptionalParam;

/* loaded from: classes6.dex */
public final class f5 {

    /* renamed from: a, reason: collision with root package name */
    public static final f5 f424907a = new f5();

    public final TPOptionalParam a() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_finder_player_use_soft_decoder, false);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderThumbPlayerParamFactory", "getTPOptionalParam " + zNa, null);
        if (zNa) {
            TPOptionalParam tPOptionalParamBuildLong = new TPOptionalParam().buildLong(203, 3L);
            kotlin.jvm.internal.o.d(tPOptionalParamBuildLong);
            return tPOptionalParamBuildLong;
        }
        TPOptionalParam tPOptionalParamBuildBoolean = new TPOptionalParam().buildBoolean(123, false);
        kotlin.jvm.internal.o.d(tPOptionalParamBuildBoolean);
        return tPOptionalParamBuildBoolean;
    }
}
