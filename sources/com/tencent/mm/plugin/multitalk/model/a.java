package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView;

/* loaded from: classes13.dex */
public final class a implements c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f141072a;

    public a(j jVar) {
        this.f141072a = jVar;
    }

    public void a(String wxUserName) {
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        a2 a2VarN = e3.sa().n();
        if (a2VarN != null) {
            a2VarN.k();
        }
        j jVar = this.f141072a;
        k83.j jVarG = jVar.g(wxUserName);
        boolean z16 = false;
        if (jVarG != null) {
            MultitalkFrameView multitalkFrameView = jVarG.f287450d;
            if (!(multitalkFrameView != null ? multitalkFrameView.j() : false)) {
                jVarG = null;
            }
            if (jVarG != null) {
                jVarG.l(true, false);
            }
        }
        k83.j jVar2 = jVar.f141206h;
        if (jVar2 != null) {
            MultitalkFrameView multitalkFrameView2 = jVar2.f287450d;
            if (kotlin.jvm.internal.o.b(multitalkFrameView2 != null ? multitalkFrameView2.getF141535m() : null, wxUserName)) {
                MultitalkFrameView multitalkFrameView3 = jVar2.f287450d;
                if (multitalkFrameView3 != null ? multitalkFrameView3.j() : false) {
                    z16 = true;
                }
            }
            k83.j jVar3 = z16 ? jVar2 : null;
            if (jVar3 != null) {
                jVar3.l(true, true);
            }
        }
    }
}
