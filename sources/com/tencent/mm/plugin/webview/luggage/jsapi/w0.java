package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes11.dex */
public class w0 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ x0 f172460a;

    public w0(x0 x0Var) {
        this.f172460a = x0Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && "com.tencent.mm.ACTION_LOCATION_FROM_JSAPI".equals(intent.getAction()) && intent.getIntExtra("key_permission_request_code", 0) == 75) {
            int intExtra = intent.getIntExtra("key_result_code", 0);
            x0 x0Var = this.f172460a;
            if (intExtra == -1) {
                x0Var.f(x0Var.f172472f);
            } else {
                x0Var.g(x0Var.f172472f, "fail");
            }
        }
    }
}
