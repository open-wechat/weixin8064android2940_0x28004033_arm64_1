package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import java.util.Set;

/* loaded from: classes3.dex */
public final class jg extends com.tencent.mm.ui.widget.dialog.d2 {

    /* renamed from: e */
    public final /* synthetic */ ah f112200e;

    public jg(ah ahVar) {
        this.f112200e = ahVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f112200e;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void b() {
        ah.c(this.f112200e);
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void c() {
        Window windowB;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f198375d;
        if (v1Var != null && (windowB = v1Var.b()) != null) {
            windowB.setSoftInputMode(50);
        }
        Set set = ah.H;
        ah ahVar = this.f112200e;
        ahVar.getClass();
        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
        if (v0Var != null) {
            v0Var.D1 = true;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", true);
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin = ahVar.getBasePlugin();
        if (basePlugin != null) {
            basePlugin.R0().statusChange(aj0.b.S2, bundle);
        }
    }
}
