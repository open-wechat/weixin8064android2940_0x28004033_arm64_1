package com.tencent.mm.plugin.appbrand.pip;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f82465d;

    public w(y yVar) {
        this.f82465d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view;
        y yVar = this.f82465d;
        m2.j(yVar.f82471a.f82422a, "onPlayEnd, onPlayEndWorkaround", null);
        o0 o0Var = yVar.f82471a;
        l61.l lVar = o0Var.f82433l;
        if (lVar == null || (view = o0Var.f82431j) == null) {
            return;
        }
        lVar.f(view);
    }
}
