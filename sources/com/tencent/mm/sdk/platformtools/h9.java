package com.tencent.mm.sdk.platformtools;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class h9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f182128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4.a f182129e;

    public h9(Context context, f4.a aVar) {
        this.f182128d = context;
        this.f182129e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zB = eo.q.b(null);
        Context context = this.f182128d;
        if (!zB) {
            co.a.makeText(context, R.string.f46362to, 1).show();
            return;
        }
        if ((context instanceof Activity) || ((context instanceof ContextWrapper) && (((ContextWrapper) context).getBaseContext() instanceof Activity))) {
            g9 g9Var = j9.f182305c;
            g9Var.f182107h = this.f182129e;
            g9Var.a(context);
        } else {
            StringBuilder sb6 = new StringBuilder("Business.Entry#showAlert error: the given context is not activty, context = ");
            sb6.append(context == null ? "null" : context.getClass());
            m2.j("MicroMsg.WeChatBrands", sb6.toString(), null);
        }
    }
}
