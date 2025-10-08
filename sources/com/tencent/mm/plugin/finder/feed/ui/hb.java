package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.gv0;

/* loaded from: classes9.dex */
public final class hb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLivePostSecurityUI f104358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gv0 f104359e;

    public hb(FinderLivePostSecurityUI finderLivePostSecurityUI, gv0 gv0Var) {
        this.f104358d = finderLivePostSecurityUI;
        this.f104359e = gv0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLivePostSecurityUI$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLivePostSecurityUI finderLivePostSecurityUI = this.f104358d;
        String str = finderLivePostSecurityUI.f103603s;
        StringBuilder sb6 = new StringBuilder("confirmBtnView click, url = ");
        gv0 gv0Var = this.f104359e;
        sb6.append(gv0Var.getString(5));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        int i16 = finderLivePostSecurityUI.A;
        if (i16 == 2) {
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC, yc2.q1.Y1, finderLivePostSecurityUI.W6("157"), null, "157", null, null, false, 116, null);
        } else if (i16 == 3) {
            bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC2, yc2.q1.Z1, finderLivePostSecurityUI.W6("158"), null, "158", null, null, false, 116, null);
        } else if (i16 == 4) {
            bv4.m mVarC3 = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC3, yc2.q1.f434274a2, finderLivePostSecurityUI.W6("160"), null, "160", null, null, false, 116, null);
        }
        if (gv0Var.getInteger(4) == 1) {
            String string = gv0Var.getString(5);
            if (string != null) {
                if (finderLivePostSecurityUI.A == 3) {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).mf("159", FinderLivePostSecurityUI.X6(finderLivePostSecurityUI, null, null, 3, null));
                    bv4.m mVarC4 = bv4.n0.c(pp2.qa.class);
                    kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                    pp2.qa.w4((pp2.qa) mVarC4, yc2.r1.R1, finderLivePostSecurityUI.W6("159"), null, "159", null, null, false, 116, null);
                    Intent intent = new Intent();
                    intent.putExtra("open_custom_style_url", true);
                    intent.putExtra("forceHideShare", true);
                    intent.putExtra("show_native_web_view", true);
                    intent.putExtra("rawUrl", string);
                    intent.putExtra("screen_orientation", 1);
                    oq4.l.n(finderLivePostSecurityUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, finderLivePostSecurityUI.f103609y);
                } else {
                    FinderLivePostSecurityUI.U6(finderLivePostSecurityUI, string);
                }
            }
        } else {
            finderLivePostSecurityUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLivePostSecurityUI$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
