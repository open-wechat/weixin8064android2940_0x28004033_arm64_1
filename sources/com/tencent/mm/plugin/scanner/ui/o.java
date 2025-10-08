package com.tencent.mm.plugin.scanner.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicPreference f150264d;

    public o(MusicPreference musicPreference) {
        this.f150264d = musicPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/MusicPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicPreference musicPreference = this.f150264d;
        if (musicPreference.S == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/MusicPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getId() == R.id.l2t) {
            int i16 = 0;
            if (musicPreference.M) {
                musicPreference.M = false;
                musicPreference.L.setImageResource(R.drawable.auw);
            } else {
                musicPreference.M = true;
                musicPreference.L.setImageResource(R.drawable.auy);
            }
            j0 j0Var = (j0) musicPreference.S;
            j0Var.getClass();
            boolean zK0 = x8.K0(musicPreference.P);
            ProductUI productUI = j0Var.f150233a;
            if (zK0 && x8.K0(musicPreference.Q)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.scanner.ProductUI", "wifiurl = null,  wapurl = null", null);
                if (!x8.K0(musicPreference.R)) {
                    String str = musicPreference.R;
                    int i17 = ProductUI.T;
                    productUI.X6(str);
                }
            } else {
                String str2 = String.format("%s_cd_%s", musicPreference.P, musicPreference.f186190q);
                int i18 = ProductUI.T;
                if (productUI.T6(str2)) {
                    iv0.m.j();
                } else if (musicPreference.f186184h == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "onPlayBtnClick, getTitle() == null", null);
                } else {
                    y0 y0Var = productUI.A;
                    String strL = y0Var != null ? y0Var.l() : null;
                    String str3 = String.format("%s_cd_%s", musicPreference.P, musicPreference.f186190q);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = ((ArrayList) productUI.Q).iterator();
                    int i19 = -1;
                    while (it.hasNext()) {
                        MusicPreference musicPreference2 = (MusicPreference) it.next();
                        String str4 = String.format("%s_cd_%s", musicPreference2.P, musicPreference2.f186190q);
                        int i26 = str3.equals(str4) ? i16 : i19;
                        arrayList2.add(iv0.s.a(5, strL, musicPreference2.f186184h.toString(), "", musicPreference2.R, musicPreference2.Q, musicPreference2.P, str4, rg0.j1.u().e(), strL, "", "wx482a4001c37e2b74"));
                        i16++;
                        i19 = i26;
                    }
                    if (i19 >= 0) {
                        com.tencent.mm.sdk.platformtools.x3.h(new iv0.l(arrayList2, i19));
                    }
                }
                productUI.V6();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/MusicPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
