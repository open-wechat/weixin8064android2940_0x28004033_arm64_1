package com.tencent.mm.plugin.appbrand.trade;

import android.content.res.Resources;
import cb1.j0;
import cb1.m0;
import cb1.n0;
import cb1.r1;
import cb1.z0;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.q;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Map;
import ph5.c1;
import wq4.f17;
import wq4.g17;
import wq4.y5;

/* loaded from: classes8.dex */
public final class h implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k6 f84031a;

    public h(k6 k6Var) {
        this.f84031a = k6Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, o oVar) throws Resources.NotFoundException {
        com.tencent.mm.protobuf.f fVar;
        boolean z16;
        boolean z17;
        if (i16 == 0 && i17 == 0 && oVar != null && (fVar = oVar.f66621b.f66604a) != null && (fVar instanceof y5)) {
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.AfterLaunchWxaAppResponse");
            y5 y5Var = (y5) fVar;
            k6 runtime = this.f84031a;
            if (y5Var.f414935f == 1) {
                i iVar = new i(runtime);
                kotlin.jvm.internal.o.g(runtime, "runtime");
                String string = a3.f181964e.getString(R.string.mjq);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                z0 z0Var = z0.f21722e;
                r1 r1Var = new r1(string, null, null, Integer.valueOf(R.drawable.c5w), 128, true, new n0(runtime), 6, null);
                runtime.f70493y.f21687e.c(new j0(1, 0, 2, 1500L, r1Var.f21659e, 0L, r1Var, 0, 0L, iVar, 418, null));
                z16 = true;
            } else {
                m0 m0Var = runtime.f70493y.f21687e;
                z0 z0Var2 = z0.f21722e;
                LinkedList linkedList = m0Var.f21617f;
                j0 j0Var = (j0) linkedList.peekFirst();
                if ((j0Var != null ? j0Var.f21569e : Integer.MIN_VALUE) == 128) {
                    linkedList.clear();
                }
                z16 = false;
            }
            if (z16) {
                return;
            }
            f17 f17Var = y5Var.f414934e;
            if (!(f17Var != null) || x8.K0(f17Var.f398704d)) {
                StringBuilder sb6 = new StringBuilder("response.comment_dish:");
                sb6.append(y5Var.f414934e);
                sb6.append(" response.comment_dish.text:");
                f17 f17Var2 = y5Var.f414934e;
                sb6.append(f17Var2 != null ? f17Var2.f398704d : null);
                sb6.append(" is null ");
                m2.j("MicroMsg.AppBrandTradeManager", sb6.toString(), null);
                z17 = false;
            } else {
                k6 k6Var = this.f84031a;
                kotlin.jvm.internal.o.g(k6Var, "<this>");
                q qVar = (q) k6Var.Y(q.class);
                if (qVar == null) {
                    qVar = new q();
                    k6Var.l(qVar);
                }
                f17 f17Var3 = y5Var.f414934e;
                qVar.f81922d = f17Var3;
                k6 runtime2 = this.f84031a;
                String text = f17Var3.f398704d;
                kotlin.jvm.internal.o.f(text, "text");
                f17 f17Var4 = y5Var.f414934e;
                String str2 = f17Var4.f398707g;
                String str3 = str2 == null ? "" : str2;
                String str4 = f17Var4.f398708h;
                if (str4 == null) {
                    str4 = "";
                }
                z0 z0Var3 = z0.f21722e;
                r1 r1Var2 = new r1(text, str3, str4, null, 64, true, new f(this.f84031a));
                g gVar = new g(this.f84031a);
                kotlin.jvm.internal.o.g(runtime2, "runtime");
                runtime2.f70493y.f21687e.c(new j0(0, 0, 1, 1500L, r1Var2.f21659e, 0L, r1Var2, 0, 7000L, gVar, 163, null));
                z17 = true;
            }
            g17 g17Var = y5Var.f414933d;
            if (g17Var != null) {
                String str5 = g17Var.f399565d;
                if ((str5 == null || str5.length() == 0) || z17) {
                    return;
                }
                m2.j("MicroMsg.AppBrandTradeManager", "[cgiGetScoreAfterLaunch] content = " + y5Var.f414933d, null);
                oh5.l lVar = new oh5.l("key_type", cb1.a.TRADE);
                oh5.l lVar2 = new oh5.l("key_appid", this.f84031a.f70470m);
                g17 g17Var2 = y5Var.f414933d;
                Map mapJ = c1.j(lVar, lVar2, new oh5.l("key_img_url", g17Var2.f399568g), new oh5.l("key_img_url_dark", g17Var2.f399569h), new oh5.l("key_content", g17Var2.f399565d), new oh5.l("key_show_duration", Long.valueOf(g17Var2.f399567f * 1000)), new oh5.l("key_allow_animation", Boolean.FALSE), new oh5.l("key_show_duration_after_intercepted", 5000L));
                k6 k6Var2 = this.f84031a;
                long j16 = y5Var.f414933d.f399566e * 1000;
                LifecycleScope lifecycleScope = k6Var2.P;
                if (lifecycleScope != null) {
                    kotlinx.coroutines.l.d(lifecycleScope, null, null, new j(j16, k6Var2, mapJ, null), 3, null);
                }
            }
        }
    }
}
