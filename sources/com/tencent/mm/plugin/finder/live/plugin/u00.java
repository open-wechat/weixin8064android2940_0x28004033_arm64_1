package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import java.util.ArrayList;
import wq4.it3;
import wq4.jt3;

/* loaded from: classes.dex */
public final class u00 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x00 f108481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f108482e;

    public u00(x00 x00Var, FinderJumpInfo finderJumpInfo) {
        this.f108481d = x00Var;
        this.f108482e = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iB;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveOneClickGameTipsPlugin$setClickJump3DDirect$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x00 x00Var = this.f108481d;
        x00Var.u1();
        x00Var.getClass();
        FinderJumpInfo finderJumpInfo = this.f108482e;
        if (finderJumpInfo != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            ViewGroup viewGroup = x00Var.f3734d;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            it3 it3Var = new it3();
            b43.x0 x0Var = b43.x0.f11923a;
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            int i16 = x0Var.a(context2).y;
            Context context3 = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type android.app.Activity");
            int i17 = i16 - com.tencent.mm.ui.oj.m((Activity) context3).bottom;
            MiniAppInfo mini_app_info = finderJumpInfo.getMini_app_info();
            int half_page_custom_height = mini_app_info != null ? mini_app_info.getHalf_page_custom_height() : 0;
            boolean zK = com.tencent.mm.ui.oj.k(viewGroup.getContext());
            if (half_page_custom_height > 0) {
                iB = is4.a.b(viewGroup.getContext(), half_page_custom_height) + (zK ? i17 : 0);
            } else {
                iB = 544;
            }
            com.tencent.mm.sdk.platformtools.m2.j(x00Var.f108934q, "half_page_custom_height=" + half_page_custom_height + " navHeight=" + i17 + " isNavigationBarVisibility=" + zK, null);
            jt3 jt3Var = new jt3();
            jt3Var.set(3, Integer.valueOf(iB));
            Boolean bool = Boolean.FALSE;
            jt3Var.set(0, bool);
            jt3Var.set(1, bool);
            jt3Var.set(2, Boolean.TRUE);
            it3Var.set(2, jt3Var);
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429611c = it3Var;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOneClickGameTipsPlugin$setClickJump3DDirect$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
