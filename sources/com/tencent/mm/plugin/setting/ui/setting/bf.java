package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class bf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f151422d;

    /* renamed from: e */
    public final /* synthetic */ df f151423e;

    public bf(df dfVar, int i16) {
        this.f151423e = dfVar;
        this.f151422d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI$AuthListAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        df dfVar = this.f151423e;
        int i16 = this.f151422d;
        if (dfVar.getItem(i16) != null) {
            lp3.w wVar = new lp3.w(dfVar.getItem(i16).f405677d, 1);
            ProgressDialog progressDialog = dfVar.f151497e.f151099h;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            rg0.j1.d().g(wVar);
            SettingsManageAuthUI settingsManageAuthUI = dfVar.f151497e;
            settingsManageAuthUI.f151099h = tw4.e1.P(settingsManageAuthUI, "", settingsManageAuthUI.getString(R.string.yb), false, true, new af(this, wVar));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI$AuthListAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
