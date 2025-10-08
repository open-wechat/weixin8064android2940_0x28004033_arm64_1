package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.LauncherUI;
import java.util.ArrayList;
import nt0.d9;
import nt0.n8;
import nt0.na;

/* loaded from: classes7.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f194667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f194668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f194669f;

    public s(a0 a0Var, int i16, int i17) {
        this.f194669f = a0Var;
        this.f194667d = i16;
        this.f194668e = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/MainFrameBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d9.e().b(this.f194667d, this.f194668e);
        Context context = (Context) this.f194669f.f438412g.get();
        if (context != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11002, 5, 1);
            boolean zN1 = x8.n1((Boolean) n8.b().q().l(4103, null));
            new Intent().putExtra("KEnterFromBanner", true);
            if (zN1) {
                na naVarB = na.b();
                if (naVarB == null) {
                    oq4.l.h(context, "nearby", ".ui.NearbyPersonalInfoUI");
                } else {
                    String strD = naVarB.d();
                    if (strD == null) {
                        strD = "";
                    }
                    int iJ1 = x8.j1(Integer.valueOf(naVarB.f314349b), 0);
                    if (x8.K0(strD) || iJ1 == 0) {
                        oq4.l.h(context, "nearby", ".ui.NearbyPersonalInfoUI");
                    } else {
                        LauncherUI launcherUI = LauncherUI.getInstance();
                        if (launcherUI != null) {
                            launcherUI.V6().o("tab_find_friend");
                        }
                        oo4.a.a(context, new Intent());
                    }
                }
            } else {
                oq4.l.h(context, "nearby", ".ui.NearbyFriendsIntroUI");
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/MainFrameBanner$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
