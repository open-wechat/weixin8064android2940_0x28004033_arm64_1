package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import nt0.d9;

/* loaded from: classes7.dex */
public class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f194673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f194674e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f194675f;

    public u(a0 a0Var, int i16, int i17) {
        this.f194675f = a0Var;
        this.f194673d = i16;
        this.f194674e = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/MainFrameBanner$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d9.e().b(this.f194673d, this.f194674e);
        a0 a0Var = this.f194675f;
        a0.m(a0Var, (Context) a0Var.f438412g.get(), false);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/MainFrameBanner$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
