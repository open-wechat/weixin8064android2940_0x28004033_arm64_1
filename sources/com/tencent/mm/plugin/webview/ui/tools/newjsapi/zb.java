package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class zb implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176554e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f176555f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f176556g;

    public zb(gj4.j jVar, gj4.y2 y2Var, kotlin.jvm.internal.h0 h0Var, boolean z16) {
        this.f176553d = jVar;
        this.f176554e = y2Var;
        this.f176555f = h0Var;
        this.f176556g = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        String errMsg = (String) this.f176555f.f292782d;
        gj4.j env = this.f176553d;
        kotlin.jvm.internal.o.g(env, "env");
        gj4.y2 msg = this.f176554e;
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        env.f247399d.c(msg.f247558c, msg.f247564i + errMsg, null);
        Context context = env.f247396a;
        if (this.f176556g && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            activity.finish();
            activity.overridePendingTransition(0, 0);
        }
    }
}
