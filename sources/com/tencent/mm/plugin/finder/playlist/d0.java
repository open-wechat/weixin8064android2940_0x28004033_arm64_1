package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m0 f115373d;

    /* renamed from: e */
    public final /* synthetic */ String f115374e;

    public d0(m0 m0Var, String str) {
        this.f115373d = m0Var;
        this.f115374e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$setPlayListHeader$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context contextK = this.f115373d.k();
        d05.z zVar = d05.z.f207384a;
        if (!(contextK instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        qi2.u0 u0Var = (qi2.u0) zVar.a((AppCompatActivity) contextK).e(qi2.u0.class);
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(view);
            u0Var.B3(view, this.f115374e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$setPlayListHeader$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
