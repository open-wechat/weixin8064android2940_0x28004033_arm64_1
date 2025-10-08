package vc1;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import java.util.concurrent.TimeUnit;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a */
    public static final c f380930a = new c();

    /* renamed from: b */
    public static final g f380931b = h.a(b.f380929d);

    public final void a() {
        if (a.c() && a.b()) {
            g gVar = f380931b;
            long j16 = ((r4) ((n) gVar).getValue()).getLong("KEY_LAST_CHECK_TIMESTAMP", 0L);
            boolean z16 = x8.f182599a;
            if (System.currentTimeMillis() - j16 <= TimeUnit.MINUTES.toMillis(((oy1.e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_android_appbrand_recommend_plugin_pkg_prefetch_interval, 60L))) {
                return;
            }
            ((r4) ((n) gVar).getValue()).putLong("KEY_LAST_CHECK_TIMESTAMP", System.currentTimeMillis());
            ((m5) n0.c(m5.class)).t7("gh_b489f391e008@app", 0);
        }
    }
}
