package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavChatVoiceView f95702d;

    public r0(FavChatVoiceView favChatVoiceView) {
        this.f95702d = favChatVoiceView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavChatVoiceView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object[] objArr = new Object[3];
        FavChatVoiceView favChatVoiceView = this.f95702d;
        objArr[0] = favChatVoiceView.f94763h;
        objArr[1] = favChatVoiceView.f94765m.b() ? "true" : "false";
        objArr[2] = favChatVoiceView.f94765m.f387286e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavChatVoiceView", "clicked path:%s, player isPlay:%s, path:%s", objArr);
        if (gp.b.C(favChatVoiceView.f94762g) || gp.b.v(favChatVoiceView.f94762g) || gp.b.e(favChatVoiceView.f94762g)) {
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavChatVoiceView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!eo.i.b() && !com.tencent.mm.sdk.platformtools.x8.K0(favChatVoiceView.f94763h)) {
            tw4.u7.k(view.getContext(), null);
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavChatVoiceView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = favChatVoiceView.f94763h;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals(favChatVoiceView.f94765m.f387286e) && favChatVoiceView.f94765m.b()) {
            favChatVoiceView.d();
        } else {
            FavChatVoiceView.b(favChatVoiceView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavChatVoiceView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
