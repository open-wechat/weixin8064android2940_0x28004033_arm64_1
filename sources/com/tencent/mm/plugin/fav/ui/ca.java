package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class ca implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavVoiceBaseView f94984d;

    public ca(FavVoiceBaseView favVoiceBaseView) {
        this.f94984d = favVoiceBaseView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean zD;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavVoiceBaseView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (gp.b.C(view.getContext()) || gp.b.v(view.getContext()) || gp.b.e(view.getContext())) {
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavVoiceBaseView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean zB = eo.i.b();
        FavVoiceBaseView favVoiceBaseView = this.f94984d;
        if (!zB && !com.tencent.mm.sdk.platformtools.x8.K0(favVoiceBaseView.f94886h)) {
            tw4.u7.k(view.getContext(), null);
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavVoiceBaseView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = favVoiceBaseView.f94886h;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (!str.equals(favVoiceBaseView.f94887i.f387286e)) {
            FavVoiceBaseView.b(favVoiceBaseView);
        } else if (favVoiceBaseView.f94887i.b()) {
            favVoiceBaseView.c();
        } else {
            favVoiceBaseView.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavVoiceBaseView", "resume play", null);
            vz1.a3 a3Var = favVoiceBaseView.f94887i;
            a3Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavVoiceLogic", "resume play", null);
            com.tencent.mm.sdk.platformtools.f3.a("keep_app_silent");
            com.tencent.mm.modelbase.c1 c1Var = a3Var.f387285d;
            if (c1Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavVoiceLogic", "resum play error, player is null", null);
                zD = false;
            } else {
                zD = ((vk.j) c1Var).d();
            }
            da daVar = favVoiceBaseView.f94888m;
            daVar.f95009a = false;
            daVar.sendEmptyMessage(4096);
            FavVoiceBaseView favVoiceBaseView2 = daVar.f95014f;
            favVoiceBaseView2.f94884f.setImageResource(R.raw.voicepost_pauseicon);
            favVoiceBaseView2.f94884f.setContentDescription(favVoiceBaseView2.getContext().getResources().getString(R.string.f46482x5));
            favVoiceBaseView.f94883e.setKeepScreenOn(true);
            if (!zD) {
                FavVoiceBaseView.b(favVoiceBaseView);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavVoiceBaseView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
