package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ek implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97711d;

    public ek(c75.s0 s0Var) {
        this.f97711d = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderImmersiveVideoConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f97711d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.viewmodel.component.lo) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.lo.class)).I3(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderImmersiveVideoConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
