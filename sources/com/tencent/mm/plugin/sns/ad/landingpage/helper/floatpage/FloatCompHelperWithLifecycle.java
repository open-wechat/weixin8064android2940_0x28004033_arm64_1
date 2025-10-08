package com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import bv3.y0;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import nx3.d0;

/* loaded from: classes4.dex */
public abstract class FloatCompHelperWithLifecycle<INFO extends d0, COMP extends a2> implements x {

    /* renamed from: d, reason: collision with root package name */
    public final d0 f153429d;

    /* renamed from: e, reason: collision with root package name */
    public a2 f153430e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f153431f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f153432g;

    public FloatCompHelperWithLifecycle(INFO info, ViewGroup viewGroup) {
        this.f153429d = info;
        this.f153431f = viewGroup;
        this.f153432g = viewGroup != null ? viewGroup.getContext() : a3.f181960a;
    }

    public abstract a2 a(Context context, d0 d0Var, ViewGroup viewGroup);

    public void b(View view) {
        SnsMethodCalculate.markStartTimeMs("prepareContentViewLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
        SnsMethodCalculate.markEndTimeMs("prepareContentViewLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
    }

    @l0(m.ON_CREATE)
    public final void doCreate(y yVar) {
        SnsMethodCalculate.markStartTimeMs("doCreate", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
        try {
            onCreate(yVar);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("doCreate", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
    }

    @l0(m.ON_DESTROY)
    public final void doDestroy(y yVar) {
        SnsMethodCalculate.markStartTimeMs("doDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
        try {
            SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
            a2 a2Var = this.f153430e;
            if (a2Var != null) {
                a2Var.I();
            }
            SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("doDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
    }

    @l0(m.ON_PAUSE)
    public final void doPause(y yVar) {
        SnsMethodCalculate.markStartTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
        try {
            SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
            a2 a2Var = this.f153430e;
            if (a2Var != null) {
                a2Var.K();
            }
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
    }

    @l0(m.ON_RESUME)
    public final void doResume(y yVar) {
        SnsMethodCalculate.markStartTimeMs("doResume", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
        try {
            SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
            a2 a2Var = this.f153430e;
            if (a2Var != null) {
                a2Var.H();
            }
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("doResume", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
    }

    public void onCreate(y yVar) {
        ViewGroup viewGroup;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
        d0 d0Var = this.f153429d;
        if (d0Var == null || (viewGroup = this.f153431f) == null) {
            m2.s("FloatCompHelperWithLifecycle", "the info or container is null, please check input param", null);
        } else {
            this.f153430e = a(viewGroup.getContext(), d0Var, viewGroup);
            SnsMethodCalculate.markStartTimeMs("attachToContainer", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
            a2 a2Var = this.f153430e;
            if (viewGroup == null || a2Var == null) {
                m2.s("FloatCompHelperWithLifecycle", "the comp is null, please check config!!!!", null);
            } else {
                View viewV = a2Var.v();
                if (viewV != null) {
                    b(viewV);
                    y0.b(viewGroup, viewV, viewGroup.getChildCount() - 1);
                }
            }
            SnsMethodCalculate.markEndTimeMs("attachToContainer", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
    }
}
