package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.widget.Toast;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m0 f80955d;

    public l0(m0 m0Var) {
        this.f80955d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Toast.makeText(this.f80955d.f80956a, "start v8 tracing...", 1).show();
        m2.j("MiroMsg.V8Tracing", "start v8 tracing...", null);
    }
}
