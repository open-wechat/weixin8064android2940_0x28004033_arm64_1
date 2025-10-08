package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public final class w4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGameLiveAuthUI f104844d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(FinderGameLiveAuthUI finderGameLiveAuthUI) {
        super(0);
        this.f104844d = finderGameLiveAuthUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderGameLiveAuthUI activity = this.f104844d;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ((com.tencent.mm.plugin.finder.live.viewmodel.k2) zVar.a(activity).a(com.tencent.mm.plugin.finder.live.viewmodel.k2.class)).B3();
        activity.f103465w = true;
        AppCompatActivity context = activity.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        kd2.g0 g0Var = new kd2.g0((MMFragmentActivity) context, 0, 0L, 6, null);
        g0Var.f288473f = false;
        activity.f103467y = g0Var;
        androidx.lifecycle.c1 c1VarA = zVar.a(activity).a(com.tencent.mm.plugin.finder.live.viewmodel.k2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        d05.e.launchUI$default((d05.e) c1VarA, null, null, new v4(activity, null), 3, null);
        return oh5.f0.f319900a;
    }
}
