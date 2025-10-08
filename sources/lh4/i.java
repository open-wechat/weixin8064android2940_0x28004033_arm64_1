package lh4;

import bv4.n0;
import com.tencent.mm.plugin.webview.core.p1;
import com.tencent.mm.plugin.webview.core.r1;
import com.tencent.mm.plugin.webview.core.s1;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import vj.ma;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i f298206d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p1 p1Var = r1.f171936a;
        int i16 = s1.a().getInt("prefetchUsePkg", ma.a() ? 1 : -1);
        if (i16 == 0) {
            return Boolean.FALSE;
        }
        if (i16 == 1) {
            return Boolean.TRUE;
        }
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_open_prefetcher_use_pkg_v2, 0) == 1);
        boolean zBooleanValue = boolValueOf.booleanValue();
        k kVar = y.I;
        m2.j("MicroMsg.WebPrefetcherJsEngine", "prefetchUsePkgOpen open " + zBooleanValue, null);
        return boolValueOf;
    }
}
