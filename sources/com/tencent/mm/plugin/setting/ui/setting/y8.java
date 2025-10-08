package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.process.KillProcessHelperActivity;

/* loaded from: classes7.dex */
public final class y8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z8 f152231d;

    public y8(z8 z8Var) {
        this.f152231d = z8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        new Intent().putExtra("Intro_Need_Clear_Top ", true);
        qo4.r1 r1VarB = hp3.g.b();
        Activity context = this.f152231d.getContext();
        ((com.tencent.mm.app.p7) r1VarB).getClass();
        KillProcessHelperActivity.f181689d.a(context, false);
    }
}
