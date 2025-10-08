package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;
import nt0.d9;
import nt0.w1;

/* loaded from: classes7.dex */
public class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f194685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f194686e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f194687f;

    public y(a0 a0Var, int i16, int i17) {
        this.f194687f = a0Var;
        this.f194685d = i16;
        this.f194686e = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/MainFrameBanner$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d9.e().b(this.f194685d, this.f194686e);
        a0 a0Var = this.f194687f;
        Context context = (Context) a0Var.f438412g.get();
        a0Var.getClass();
        if ((w1.o() & 65536) == 0) {
            oq4.l.h(context, "masssend", ".ui.MassSendHistoryUI");
        } else {
            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", new Intent().putExtra("Contact_User", "masssendapp"), null);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 11, 1);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/MainFrameBanner$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
