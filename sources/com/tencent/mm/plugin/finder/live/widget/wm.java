package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import wq4.th1;

/* loaded from: classes3.dex */
public final class wm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zm f113549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f113550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ th1 f113551f;

    public wm(zm zmVar, String str, th1 th1Var) {
        this.f113549d = zmVar;
        this.f113550e = str;
        this.f113551f = th1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget$updateProfile$1$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f113550e;
        zm zmVar = this.f113549d;
        zmVar.getClass();
        int i16 = 1;
        if (!(str == null || str.length() == 0) && !md2.k4.f304092a.d2(str)) {
            qb2.d4 d4Var = qb2.d4.f334257a;
            Context context = zmVar.f111497e;
            tb2.e eVar = new tb2.e(null, i16, 0 == true ? 1 : 0);
            Context context2 = zmVar.f111497e;
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            qb2.d4.k(d4Var, context, eVar, false, str, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context2).c(pp2.k9.class))).J3(), false, null, 96, null);
        }
        zm.Q(zmVar, 2, zmVar.W(zmVar.Q), Integer.valueOf(this.f113551f.getInteger(7)));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMemebrProfileWidget$updateProfile$1$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
