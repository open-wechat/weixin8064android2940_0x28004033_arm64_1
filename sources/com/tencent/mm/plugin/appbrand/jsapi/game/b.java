package com.tencent.mm.plugin.appbrand.jsapi.game;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r1;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f76465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f76466e;

    public b(f fVar, Context context, String str) {
        this.f76465d = context;
        this.f76466e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f76465d;
        r1 r1Var = new r1(context);
        r1Var.g(this.f76466e);
        r1Var.n(context.getString(R.string.l_e));
        r1Var.o();
    }
}
