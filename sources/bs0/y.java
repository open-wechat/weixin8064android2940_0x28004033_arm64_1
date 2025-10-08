package bs0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final y f17700d = new y();

    public y() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_finder_maas_spring_offline, false);
        m2.j("FinderMaasXConfigImpl", "offlineStrategy: " + zNa, null);
        return Boolean.valueOf(zNa);
    }
}
