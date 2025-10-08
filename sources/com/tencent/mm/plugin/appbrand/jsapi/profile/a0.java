package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class a0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f77890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o60.a f77891e;

    public a0(c0 c0Var, o60.a aVar) {
        this.f77890d = c0Var;
        this.f77891e = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.AppBrand.OpenWeComUserProfile", "handleRequest, cancel", null);
        this.f77890d.finishProcess(new JumpToProfileResult(z.f77946g, ""));
        ((q60.d) this.f77891e).a();
    }
}
