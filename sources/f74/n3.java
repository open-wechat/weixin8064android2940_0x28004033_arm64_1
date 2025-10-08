package f74;

import android.content.Context;
import com.tencent.mm.plugin.ting.TingFlutterActivityBasic;
import gf5.vc0;

/* loaded from: classes9.dex */
public final class n3 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f226853a = oh5.h.a(l3.f226819d);

    public n3() {
        oh5.h.a(new m3(this));
    }

    public void a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        u01.b0 b0VarA = u01.d0.f368711d.a();
        if (b0VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("TingFlutterPluginHelperImpl", "gotoPlayerPage failed, hybridRouter is null", null);
            return;
        }
        c94.s sVarA = c94.s.f21088f.a(vc0.TingScene_UnDefined);
        sVarA.o0("basic_player");
        sVarA.g0(ph5.c1.j(new oh5.l("play_app_id", 0), new oh5.l("intentFlags", 536870912), new oh5.l("activityClass", TingFlutterActivityBasic.class)));
        ((u01.d0) b0VarA).g0(sVarA, k3.f226789d);
    }
}
