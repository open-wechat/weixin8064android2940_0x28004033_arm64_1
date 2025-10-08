package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class qg implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vg f124839d;

    public qg(vg vgVar) {
        this.f124839d = vgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vg vgVar = this.f124839d;
        Context context = vgVar.f125179c;
        tw4.u7.h(context, context.getResources().getString(R.string.f47230cp3));
        vgVar.dismiss();
    }
}
