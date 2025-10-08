package com.tencent.mm.plugin.webview.luggage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.pluginsdk.ui.tools.b9;

/* loaded from: classes6.dex */
public class c3 implements b9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w3 f172121a;

    public c3(w3 w3Var) {
        this.f172121a = w3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.b9
    public void a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("img_path", str);
        Context context = this.f172121a.f172637j.f443406d;
        Intent intent = new Intent();
        intent.putExtra("task_class_name", v3.class.getName());
        intent.putExtra("input_data", bundle);
        intent.putExtra("orientation", -1);
        oq4.l.j(context, "webview", ".luggage.ipc.IpcProxyUI", intent, null);
    }
}
