package com.tencent.mm.pluginsdk.model.app;

import android.os.Bundle;

/* loaded from: classes.dex */
public class q implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f178807a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f178808b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f178809c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f178810d;

    public q(Bundle bundle, String str, String str2, t4 t4Var) {
        this.f178807a = bundle;
        this.f178808b = str;
        this.f178809c = str2;
        this.f178810d = t4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        w.a(this.f178807a, 0, 0, "", 0, this.f178808b);
        if ("wx073f4a4daff0abe8".equalsIgnoreCase(this.f178809c)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15413, 3, "", "");
        }
        t4 t4Var = this.f178810d;
        if (t4Var != null) {
            t4Var.a(false, true);
        }
    }
}
