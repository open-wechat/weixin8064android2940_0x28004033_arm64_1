package com.tencent.mm.plugin.finder.profile.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

/* loaded from: classes2.dex */
public final class y5 extends a6 {

    /* renamed from: e */
    public boolean f117504e;

    /* renamed from: f */
    public boolean f117505f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3() {
        this.f117505f = false;
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().T(false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f117504e = getIntent().getIntExtra("report_scene", -1) == 19;
        this.f117505f = getIntent().getBooleanExtra("key_hide_float_ball", false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        if (this.f117504e && getIntent().getBooleanExtra("key_hide_float_ball", false)) {
            ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().T(false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f117505f) {
            ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().T(true);
            ji1.h0.a(true, false, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
