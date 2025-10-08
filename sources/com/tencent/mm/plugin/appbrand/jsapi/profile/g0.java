package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.DialogInterface;
import nt0.w6;
import nt0.x7;

/* loaded from: classes.dex */
public final class g0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f77912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProfileResult f77913e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f77914f;

    public g0(String str, ProfileResult profileResult, h0 h0Var) {
        this.f77912d = str;
        this.f77913e = profileResult;
        this.f77914f = h0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ((w6) x7.a()).e(this.f77912d);
        ProfileResult profileResult = this.f77913e;
        profileResult.f77881d = 2;
        this.f77914f.finishProcess(profileResult);
    }
}
