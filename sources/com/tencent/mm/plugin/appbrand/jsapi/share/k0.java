package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes6.dex */
public class k0 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f78268d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f78269e;

    public k0(n0 n0Var, Activity activity) {
        this.f78269e = n0Var;
        this.f78268d = activity;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        n0 n0Var = this.f78269e;
        if (i16 != n0Var.f78303i.f78305g) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareImageMessage", "invoke, requestCode: %d is not match", Integer.valueOf(i16));
            return;
        }
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareImageMessage", "invoke, resultCode is not RESULT_OK: " + i17, null);
            n0Var.f78295a.a(n0Var.f78296b, n0Var.f78303i.o("cancel"));
            return;
        }
        ArrayList<String> stringArrayListExtra = intent == null ? null : intent.getStringArrayListExtra("SendMsgUsernames");
        if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareImageMessage", "invoke, toUsers is empty", null);
            n0Var.f78295a.a(n0Var.f78296b, n0Var.f78303i.o("fail:selected user is empty"));
            return;
        }
        Activity activity = this.f78268d;
        com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.fw6), null, activity, null, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareImageMessage", "invoke, toUser: " + Arrays.toString(stringArrayListExtra.toArray()), null);
        n0Var.f78295a.a(n0Var.f78296b, n0Var.f78303i.o("ok"));
    }
}
