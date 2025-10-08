package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes6.dex */
public final class t implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yb0.f3 f177364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JsapiPermissionWrapper f177365e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f177366f;

    public t(yb0.f3 f3Var, JsapiPermissionWrapper jsapiPermissionWrapper, Activity activity) {
        this.f177364d = f3Var;
        this.f177365e = jsapiPermissionWrapper;
        this.f177366f = activity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        yb0.f3 f3Var = this.f177364d;
        JsapiPermissionWrapper jsapiPermissionWrapper = this.f177365e;
        boolean zF = ((d0) f3Var).f(jsapiPermissionWrapper, 21, 1);
        Activity activity = this.f177366f;
        if (zF) {
            g4Var.l(1, activity.getString(R.string.hr_), R.raw.bottomsheet_icon_transmit, false);
        }
        if (((d0) f3Var).f(jsapiPermissionWrapper, 23, 2)) {
            g4Var.l(2, activity.getString(R.string.hra), R.raw.bottomsheet_icon_moment, false);
        }
    }
}
