package com.tencent.mm.plugin.multitalk.model;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;
import com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView;
import com.tencent.mm.ui.oj;
import k83.a5;
import k83.b5;

/* loaded from: classes13.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f141103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar) {
        super(1);
        this.f141103d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        String f141536n;
        MultitalkFrameView multitalkFrameView;
        b5 elementPrev;
        MultitalkFrameView multitalkFrameView2;
        String wxUserName = (String) obj;
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        j jVar = this.f141103d;
        Integer num = (Integer) jVar.f141208m.get(wxUserName);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 3) {
                k83.j jVarG = jVar.g(wxUserName);
                if (jVarG != null && (multitalkFrameView2 = jVarG.f287450d) != null) {
                    multitalkFrameView2.c();
                }
                jVar.f141208m.put(wxUserName, 4);
                jVar.h().g(2, wxUserName);
                a2 a2VarN = e3.sa().n();
                if (a2VarN != null) {
                    c cVar = new c(jVar);
                    b83.j jVar2 = a2VarN.e().f432783i;
                    jVar2.getClass();
                    jVar2.f13060f.put(wxUserName, cVar);
                }
                r83.g.f343355a.b(4, 2);
                r83.g.f343375u.b();
                k kVar = jVar.f141205g;
                if (kVar != null) {
                    a5 a5Var = (a5) kVar;
                    Boolean bool = Boolean.TRUE;
                    a5Var.w(bool);
                    a5Var.o();
                    CollapseView collapseView = a5Var.H;
                    if (collapseView != null && a5Var.L) {
                        collapseView.f141501f.setTag(bool);
                        collapseView.a(collapseView.f141504i);
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = collapseView.f141501f.animate();
                        long j16 = collapseView.f141500e;
                        viewPropertyAnimatorAnimate.setDuration(j16).rotation(270);
                        collapseView.f141511s.setTag(bool);
                        ImageButton imageButton = collapseView.f141511s;
                        k83.p pVar = new k83.p(collapseView, imageButton, k83.i1.f287443o - k83.i1.f287439k);
                        pVar.setDuration(j16);
                        imageButton.startAnimation(pVar);
                    }
                }
                k83.j jVarG2 = jVar.g(wxUserName);
                if (jVarG2 != null) {
                    jVarG2.B = true;
                    m83.g gVar = jVarG2.f287469z;
                    if (gVar != null) {
                        gVar.b();
                    }
                }
                FrameLayout frameLayout = jVar.f141203e;
                ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                k kVar2 = jVar.f141205g;
                layoutParams2.topMargin = kVar2 != null ? oj.p(((a5) kVar2).f287289d) : 0;
                FrameLayout frameLayout2 = jVar.f141203e;
                if (frameLayout2 != null) {
                    frameLayout2.setLayoutParams(layoutParams2);
                }
                FrameLayout frameLayout3 = jVar.f141203e;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(0);
                }
                RecyclerView recyclerView = jVar.f141202d;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
                k83.j jVar3 = jVar.f141206h;
                if (jVar3 != null) {
                    jVar3.h();
                    jVar.f141211p = true;
                    MultitalkFrameView multitalkFrameView3 = jVar3.f287450d;
                    if (multitalkFrameView3 != null) {
                        multitalkFrameView3.g(wxUserName, r83.j.c(wxUserName));
                        multitalkFrameView3.e();
                        k83.j jVarG3 = jVar.g(wxUserName);
                        if (jVarG3 != null) {
                            MultitalkFrameView multitalkFrameView4 = jVarG3.f287450d;
                            if (multitalkFrameView4 != null && (elementPrev = multitalkFrameView4.getElementPrev()) != null) {
                                multitalkFrameView3.h(elementPrev);
                            }
                            if (jVarG3.f287468y == 2) {
                                k83.j jVar4 = jVar.f141206h;
                                if (jVar4 != null) {
                                    jVar4.i(true);
                                }
                                k83.j jVar5 = jVar.f141206h;
                                if (jVar5 != null) {
                                    jVar5.l(true, true);
                                }
                            }
                        }
                    }
                    jVar3.l(false, true);
                }
                RelativeLayout relativeLayout = jVar.f141204f;
                if (relativeLayout != null) {
                    ViewGroup.LayoutParams layoutParams3 = relativeLayout.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                    layoutParams4.width = -1;
                    layoutParams4.height = -1;
                    layoutParams4.leftMargin = 0;
                    layoutParams4.rightMargin = 0;
                    relativeLayout.setLayoutParams(layoutParams4);
                    relativeLayout.setVisibility(0);
                    k kVar3 = jVar.f141205g;
                    if (kVar3 != null) {
                        r83.j jVar6 = r83.j.f343390a;
                        Context context = relativeLayout.getContext();
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        k83.j jVar7 = jVar.f141206h;
                        if (jVar7 == null || (multitalkFrameView = jVar7.f287450d) == null || (f141536n = multitalkFrameView.getF141536n()) == null) {
                            f141536n = "";
                        }
                        ((a5) kVar3).r(jVar6.f(context, f141536n), false);
                    }
                }
                if (!kotlin.jvm.internal.o.b(wxUserName, nt0.w1.c())) {
                    e3.sa().getClass();
                }
                a2 a2VarN2 = e3.sa().n();
                if (a2VarN2 != null) {
                    a2VarN2.h(wxUserName);
                }
                String str = e3.sa().f141370t.f67482d;
            } else if (iIntValue != 4) {
                com.tencent.mm.sdk.platformtools.m2.e("AvatarViewManager", "unable to trans from " + num.intValue() + " to ScreenCastBig", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("AvatarViewManager", "trans state from screen cast big to screen cast big", null);
            }
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AvatarViewManager", "unable trans state to screen cast big", null);
        }
        return f0Var2;
    }
}
