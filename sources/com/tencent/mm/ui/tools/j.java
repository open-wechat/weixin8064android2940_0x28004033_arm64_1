package com.tencent.mm.ui.tools;

/* loaded from: classes12.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActionBarSearchView f197174d;

    public j(ActionBarSearchView actionBarSearchView) {
        this.f197174d = actionBarSearchView;
    }

    @Override // java.lang.Runnable
    public void run() {
        j7 j7Var;
        ActionBarSearchView actionBarSearchView = this.f197174d;
        actionBarSearchView.f196740e.setText("");
        o oVar = actionBarSearchView.f196746n;
        if (oVar == null || (j7Var = ((x6) oVar).f197507a.f197216i) == null) {
            return;
        }
        j7Var.I0();
    }
}
