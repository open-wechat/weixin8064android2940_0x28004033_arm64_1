package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class n0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f80957d;

    /* renamed from: e */
    public final /* synthetic */ o0 f80958e;

    public n0(o0 o0Var, String str) {
        this.f80958e = o0Var;
        this.f80957d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f80958e.f80959a;
        StringBuilder sb6 = new StringBuilder("stop v8 tracing: ");
        String str = this.f80957d;
        sb6.append(str);
        Toast.makeText(context, sb6.toString(), 1).show();
        m2.j("MiroMsg.V8Tracing", "stop v8 tracing: " + str, null);
    }
}
