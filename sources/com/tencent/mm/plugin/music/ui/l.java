package com.tencent.mm.plugin.music.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import java.util.ArrayList;
import pa0.m4;
import vj.i9;
import vj.k9;

/* loaded from: classes9.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f141946d;

    public l(j jVar) {
        this.f141946d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/music/ui/MusicBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.MusicBanner", "clickBannerClose", null);
        j jVar = this.f141946d;
        jVar.getClass();
        i9 i9VarMa = ((m4) ((k9) bv4.n0.c(k9.class))).Ma();
        if (i9VarMa == null) {
            m2.e("MicroMsg.MusicBanner", "onClickBannerClose tingService is null", null);
        } else {
            k8 k8Var = (k8) i9VarMa;
            if (k8Var.Pa()) {
                k8Var.Zb();
            } else if (jVar.f141933s) {
                f84.a aVar = f84.a.f227371a;
                if (aVar.b()) {
                    if (aVar.a() != null) {
                        ((do5.n) aVar.a()).stop();
                    } else {
                        m2.e("MicroMsg.MusicBanner", "onClickBannerClose getRadioChannelPlayTask is null", null);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/music/ui/MusicBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
