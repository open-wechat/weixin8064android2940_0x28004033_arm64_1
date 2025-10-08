package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public class q0 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f76662d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f76663e;

    public q0(r0 r0Var, i1 i1Var) {
        this.f76663e = r0Var;
        this.f76662d = i1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        this.f76662d.t();
        this.f76663e.f76673s = false;
    }
}
