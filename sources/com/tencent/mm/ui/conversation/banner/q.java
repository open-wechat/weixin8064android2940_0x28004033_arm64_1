package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import nt0.d9;

/* loaded from: classes7.dex */
public class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f194658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f194659e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f194660f;

    public q(a0 a0Var, int i16, int i17) {
        this.f194660f = a0Var;
        this.f194658d = i16;
        this.f194659e = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/MainFrameBanner$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d9.e().b(this.f194658d, this.f194659e);
        a0 a0Var = this.f194660f;
        Context context = (Context) a0Var.f438412g.get();
        a0Var.getClass();
        oq4.l.j(context, "subapp", ".ui.autoadd.AutoAddFriendUI", new Intent(), null);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/MainFrameBanner$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
