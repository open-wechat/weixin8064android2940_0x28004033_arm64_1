package com.tencent.mm.plugin.sns.ui;

import android.content.SharedPreferences;
import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p0 implements r {

    /* renamed from: a */
    public final /* synthetic */ ArtistUI f160160a;

    public p0(ArtistUI artistUI) {
        this.f160160a = artistUI;
    }

    public void a(wq4.ea eaVar) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onGetAuthor", "com.tencent.mm.plugin.sns.ui.ArtistUI$5");
        ArtistUI artistUI = this.f160160a;
        if (ArtistUI.L6(artistUI) != null) {
            ArtistUI.L6(artistUI).setVisibility(0);
            ArtistUI.L6(artistUI).setUserName(eaVar);
            String str = eaVar.f398061d;
            if (str != null && !str.equals("")) {
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.ArtistUI");
                SharedPreferences sharedPreferences = artistUI.f156480m;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.ArtistUI");
                sharedPreferences.edit().putString("artist_name", str).commit();
            }
            if (ArtistUI.K6(artistUI) != null) {
                ArtistUI.K6(artistUI).notifyDataSetChanged();
            }
        }
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        com.tencent.mm.ui.widget.dialog.r3 r3Var = artistUI.f156479i;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.ArtistUI");
        r3Var.dismiss();
        SnsMethodCalculate.markEndTimeMs("onGetAuthor", "com.tencent.mm.plugin.sns.ui.ArtistUI$5");
    }
}
