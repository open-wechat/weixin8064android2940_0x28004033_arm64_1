package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import nt0.d9;

/* loaded from: classes7.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f194682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f194683e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f194684f;

    public x(a0 a0Var, int i16, int i17) {
        this.f194684f = a0Var;
        this.f194682d = i16;
        this.f194683e = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/MainFrameBanner$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d9.e().b(this.f194682d, this.f194683e);
        a0 a0Var = this.f194684f;
        Context context = (Context) a0Var.f438412g.get();
        a0Var.getClass();
        oq4.l.h(context, "game", ".ui.GameCenterUI");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 9, 1);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/MainFrameBanner$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
