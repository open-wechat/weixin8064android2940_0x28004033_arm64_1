package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class k6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f101311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f101312e;

    public k6(b7 b7Var, TextView textView) {
        this.f101311d = b7Var;
        this.f101312e = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b7 b7Var = this.f101311d;
        com.tencent.mm.plugin.finder.view.kk kkVar = new com.tencent.mm.plugin.finder.view.kk(b7Var.f100473d, null, 2, null);
        Context context = b7Var.f100473d;
        kkVar.setContentView(com.tencent.mm.ui.ad.b(context).inflate(R.layout.e2m, (ViewGroup) null, false));
        kkVar.f124506e = true;
        kkVar.f124513l = 5000L;
        kkVar.f124511j = -context.getResources().getDimensionPixelOffset(R.dimen.f36550dv);
        kkVar.f124514m = context.getResources().getDimensionPixelOffset(R.dimen.f36506cn);
        kkVar.c(this.f101312e);
    }
}
