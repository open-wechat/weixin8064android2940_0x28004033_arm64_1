package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes6.dex */
public final class t1 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f78377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f78378b;

    public t1(Intent intent, Activity activity) {
        this.f78377a = intent;
        this.f78378b = activity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        Intent intent = this.f78377a;
        intent.putExtra("custom_send_text", str);
        ue.h.a(this.f78378b).g(x1.f78430a, z16 ? -1 : 0, intent);
    }
}
