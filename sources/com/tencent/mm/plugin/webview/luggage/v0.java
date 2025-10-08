package com.tencent.mm.plugin.webview.luggage;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f172603e;

    public v0(e0 e0Var, String str) {
        this.f172603e = e0Var;
        this.f172602d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        e0 e0Var = this.f172603e;
        e0Var.f172149q.setBackgroundColor(com.tencent.mm.plugin.webview.ui.tools.z0.c(this.f172602d, e0Var.f443406d.getResources().getColor(R.color.aak)));
        e0Var.f172149q.setPullDownViewVisibility(8);
    }
}
