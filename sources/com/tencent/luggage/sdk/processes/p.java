package com.tencent.luggage.sdk.processes;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f29192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f29193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f29194f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f29195g;

    public p(Context context, Intent intent, x xVar, s sVar) {
        this.f29192d = context;
        this.f29193e = intent;
        this.f29194f = xVar;
        this.f29195g = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f29192d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f29193e);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/luggage/sdk/processes/LuggageMiniProgramProcessManager$onStartWxaApp$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/luggage/sdk/processes/LuggageMiniProgramProcessManager$onStartWxaApp$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        m2.j("Luggage.LuggageMiniProgramProcessManager", "onStartWxaApp--END-- strategy:" + this.f29194f + ", app:" + this.f29195g, null);
    }
}
