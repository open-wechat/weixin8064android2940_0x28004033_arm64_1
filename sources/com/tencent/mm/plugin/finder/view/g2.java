package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;

/* loaded from: classes3.dex */
public final class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f124225d;

    public g2(l2 l2Var) {
        this.f124225d = l2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2 l2Var = this.f124225d;
        Context context = l2Var.f124536c;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        ph5.p0 p0Var = ph5.p0.f327427d;
        long j16 = l2Var.f124537d;
        int i16 = l2Var.f124539f;
        String str = l2Var.f124540g;
        String str2 = str == null ? "" : str;
        String str3 = l2Var.f124541h;
        rg0.j1.d().g(new g32.x4(1, p0Var, j16, i16, str2, str3 == null ? "" : str3, l2Var.f124542i, al2VarJ3));
        Context context2 = l2Var.f124536c;
        tw4.u7.h(context2, context2.getResources().getString(R.string.f47230cp3));
        l2Var.f124543j = 1;
        l2Var.dismiss();
    }
}
