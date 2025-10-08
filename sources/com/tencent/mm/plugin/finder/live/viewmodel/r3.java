package com.tencent.mm.plugin.finder.live.viewmodel;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes.dex */
public final class r3 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f110907d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.tools.z3 f110908e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.j0 f110909f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110907d = "Finder.FinderLiveKeyboardUIC";
        this.f110909f = new androidx.lifecycle.j0(new o3(false, 0));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f110907d, "[LiveLifecycler]onPause " + this, null);
        super.onPause();
        com.tencent.mm.ui.tools.z3 z3Var = this.f110908e;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f110907d, "[LiveLifecycler]onResume " + this, null);
        com.tencent.mm.sdk.platformtools.x3.h(new q3(this));
    }
}
