package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import nt0.d9;
import nt0.n8;
import tw4.u7;

/* loaded from: classes7.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f194670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f194671e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f194672f;

    public t(a0 a0Var, int i16, int i17) {
        this.f194672f = a0Var;
        this.f194670d = i16;
        this.f194671e = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/MainFrameBanner$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d9.e().b(this.f194670d, this.f194671e);
        a0 a0Var = this.f194672f;
        Context context = (Context) a0Var.f438412g.get();
        a0Var.getClass();
        if (context != null) {
            if (n8.b().F()) {
                Intent intent = new Intent();
                intent.putExtra("intent_set_avatar", true);
                intent.putExtra("KEnterFromBanner", true);
                oq4.l.j(context, "setting", ".ui.setting.SettingsPersonalInfoUI", intent, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 4, 1);
            } else {
                u7.k(context, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/MainFrameBanner$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
