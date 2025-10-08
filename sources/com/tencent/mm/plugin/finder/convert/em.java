package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class em implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lm f97717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97718e;

    public em(lm lmVar, c75.s0 s0Var) {
        this.f97717d = lmVar;
        this.f97718e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$onCreateViewHolder$onAvatarClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        od.A(this.f97717d, this.f97718e, 5, false, 0, 8, null);
        c75.s0 s0Var = this.f97718e;
        if (s0Var.getAdapterPosition() == 0) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            wl2.q qVar = ((wl2.w) zVar.a((AppCompatActivity) context).a(wl2.w.class)).f393450f;
            if (qVar != null) {
                qVar.a();
                qVar.b("headimage");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$onCreateViewHolder$onAvatarClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
