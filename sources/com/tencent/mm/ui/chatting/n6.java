package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class n6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f189778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t6 f189779e;

    public n6(t6 t6Var, Intent intent) {
        this.f189779e = t6Var;
        this.f189778d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        Context context = this.f189779e.f190178b;
        String string = context.getString(R.string.azq);
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.w.u(context, this.f189778d, string, null, null);
    }
}
