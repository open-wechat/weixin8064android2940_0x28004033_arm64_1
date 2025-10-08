package com.tencent.mm.pluginsdk.model.app;

import android.os.Bundle;

/* loaded from: classes.dex */
public class r implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f178826a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f178827b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f178828c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f178829d;

    public r(Bundle bundle, String str, String str2, Runnable runnable) {
        this.f178826a = bundle;
        this.f178827b = str;
        this.f178828c = str2;
        this.f178829d = runnable;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        w.a(this.f178826a, 0, 1, "", 1, this.f178827b);
        if ("wx073f4a4daff0abe8".equalsIgnoreCase(this.f178828c)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15413, 2, "", "");
        }
        this.f178829d.run();
    }
}
