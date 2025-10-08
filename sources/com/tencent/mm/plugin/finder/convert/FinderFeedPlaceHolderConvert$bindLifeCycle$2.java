package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindLifeCycle$2", "Lt52/c;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedPlaceHolderConvert$bindLifeCycle$2 implements t52.c {

    /* renamed from: d */
    public final /* synthetic */ ji f97318d;

    /* renamed from: e */
    public final /* synthetic */ MMFragmentActivity f97319e;

    public FinderFeedPlaceHolderConvert$bindLifeCycle$2(ji jiVar, MMFragmentActivity mMFragmentActivity) {
        this.f97318d = jiVar;
        this.f97319e = mMFragmentActivity;
    }

    @Override // t52.c
    public void onCreate(androidx.lifecycle.y var1) {
        kotlin.jvm.internal.o.g(var1, "var1");
    }

    @Override // t52.c
    public void onDestroy(androidx.lifecycle.y var1) {
        kotlin.jvm.internal.o.g(var1, "var1");
        ji jiVar = this.f97318d;
        com.tencent.mm.plugin.finder.view.r9 r9Var = jiVar.F;
        if (r9Var != null) {
            MMActivity activity = jiVar.f98099f.getF115726d();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).f125541n.remove(r9Var);
        }
        jiVar.z();
        t52.c cVar = jiVar.E;
        if (cVar != null) {
            String str = jiVar.f98101h;
            StringBuilder sb6 = new StringBuilder("auto life remove ");
            MMFragmentActivity mMFragmentActivity = this.f97319e;
            sb6.append(mMFragmentActivity);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            mMFragmentActivity.getLifecycle().c(cVar);
            jiVar.E = null;
        }
    }

    @Override // t52.c
    public void onPause(androidx.lifecycle.y var1) {
        kotlin.jvm.internal.o.g(var1, "var1");
        ji jiVar = this.f97318d;
        com.tencent.mm.sdk.platformtools.m2.j(jiVar.f98101h, "onPause life " + this.f97319e, null);
        xm2.o9 o9Var = jiVar.C;
        if (o9Var != null) {
            o9Var.pause();
        }
    }

    @Override // t52.c
    public void onResume(androidx.lifecycle.y var1) {
        kotlin.jvm.internal.o.g(var1, "var1");
        ji jiVar = this.f97318d;
        com.tencent.mm.sdk.platformtools.m2.j(jiVar.f98101h, "onResume life " + this.f97319e, null);
        jiVar.s("onActivityResume");
    }

    @Override // t52.c
    public void onStart(androidx.lifecycle.y var1) {
        kotlin.jvm.internal.o.g(var1, "var1");
    }

    @Override // t52.c
    public void onStop(androidx.lifecycle.y var1) {
        kotlin.jvm.internal.o.g(var1, "var1");
    }
}
