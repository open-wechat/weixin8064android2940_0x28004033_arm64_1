package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class ma implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f151808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f151809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f151810f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ na f151811g;

    public ma(na naVar, com.tencent.mm.modelbase.n1 n1Var, int i16, int i17) {
        this.f151811g = naVar;
        this.f151808d = n1Var;
        this.f151809e = i16;
        this.f151810f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        na naVar = this.f151811g;
        ProgressDialog progressDialog = naVar.f151846d.f150975f;
        if (progressDialog != null) {
            progressDialog.dismiss();
            naVar.f151846d.f150975f = null;
        }
        naVar.f151846d.f150983q = null;
        if (this.f151808d.getType() == 255) {
            boolean z16 = (this.f151809e == -3 && this.f151810f == 4) ? false : true;
            Intent intent = new Intent(naVar.f151846d, (Class<?>) SettingsAliasResultUI.class);
            intent.putExtra("has_pwd", z16);
            SettingsCreateAliasUI settingsCreateAliasUI = naVar.f151846d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(settingsCreateAliasUI, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsCreateAliasUI$5$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsCreateAliasUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(settingsCreateAliasUI, "com/tencent/mm/plugin/setting/ui/setting/SettingsCreateAliasUI$5$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            naVar.f151846d.finish();
        }
    }
}
