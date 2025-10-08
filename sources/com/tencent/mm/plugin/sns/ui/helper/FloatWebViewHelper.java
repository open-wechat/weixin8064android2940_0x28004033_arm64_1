package com.tencent.mm.plugin.sns.ui.helper;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.k0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nx3.f;

/* loaded from: classes4.dex */
public final class FloatWebViewHelper implements x {

    /* renamed from: d, reason: collision with root package name */
    public final f f158689d;

    /* renamed from: e, reason: collision with root package name */
    public k0 f158690e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f158691f;

    private FloatWebViewHelper(f fVar, ViewGroup viewGroup) {
        this.f158689d = fVar;
        this.f158691f = viewGroup;
    }

    public static FloatWebViewHelper b(f fVar, ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("newInstance", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
        FloatWebViewHelper floatWebViewHelper = new FloatWebViewHelper(fVar, viewGroup);
        SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
        return floatWebViewHelper;
    }

    public final void a() {
        f fVar;
        View viewV;
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
        ViewGroup viewGroup = this.f158691f;
        if (viewGroup != null && (fVar = this.f158689d) != null) {
            this.f158690e = new k0(viewGroup.getContext(), fVar, viewGroup);
            SnsMethodCalculate.markStartTimeMs("attachToParent", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
            k0 k0Var = this.f158690e;
            if (k0Var != null && (viewV = k0Var.v()) != null && viewGroup != null) {
                ViewGroup viewGroup2 = (ViewGroup) viewV.getParent();
                if (viewGroup2 == null) {
                    viewGroup.addView(viewV, viewGroup.getChildCount() - 1);
                } else if (viewGroup2 != viewGroup) {
                    viewGroup2.removeView(viewV);
                    viewGroup.addView(viewV, viewGroup.getChildCount() - 1);
                }
            }
            SnsMethodCalculate.markEndTimeMs("attachToParent", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
        }
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
    }

    @l0(m.ON_CREATE)
    public void onCreate(y yVar) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
        try {
            if (this.f158689d != null) {
                a();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
    }

    @l0(m.ON_DESTROY)
    public void onDestroy(y yVar) {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
        try {
            k0 k0Var = this.f158690e;
            if (k0Var != null) {
                k0Var.I();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
    }

    @l0(m.ON_PAUSE)
    public void onPause(y yVar) {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
        try {
            k0 k0Var = this.f158690e;
            if (k0Var != null) {
                k0Var.K();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
    }

    @l0(m.ON_RESUME)
    public void onResume(y yVar) {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
        try {
            k0 k0Var = this.f158690e;
            if (k0Var != null) {
                k0Var.H();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper");
    }
}
