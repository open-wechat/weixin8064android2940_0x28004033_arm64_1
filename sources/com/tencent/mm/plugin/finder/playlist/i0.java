package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m0 f115419d;

    public i0(m0 m0Var) {
        this.f115419d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$setPlayListHeader$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context contextK = this.f115419d.k();
        d05.z zVar = d05.z.f207384a;
        if (!(contextK instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) contextK).a(com.tencent.mm.plugin.finder.member.preview.e0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.member.preview.e0.J3((com.tencent.mm.plugin.finder.member.preview.e0) c1VarA, view, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$setPlayListHeader$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
