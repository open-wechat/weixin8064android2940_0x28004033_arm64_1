package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMWebView;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class j4 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingDarkMode f151693a;

    public j4(SettingDarkMode settingDarkMode) {
        this.f151693a = settingDarkMode;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) throws JSONException, IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (z16) {
            com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e());
            SettingDarkMode settingDarkMode = this.f151693a;
            r4VarH.putBoolean("dark_mode_follow_system", settingDarkMode.f150832s);
            com.tencent.mm.ui.oj.u0();
            com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode", settingDarkMode.f150831r);
            if (settingDarkMode.f150832s) {
                com.tencent.mm.ui.vd.e(2, settingDarkMode.getTaskId());
            } else {
                boolean z17 = settingDarkMode.f150831r;
                com.tencent.mm.ui.vd.e(z17 ? 1 : 0, settingDarkMode.getTaskId());
            }
            settingDarkMode.N6();
            if (!settingDarkMode.f150832s) {
                com.tencent.xweb.z2.w(settingDarkMode.f150831r);
                MMWebView.S0(settingDarkMode.f150831r);
            }
            ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("resetSnsPostDescPreloadTextViewConfig", "com.tencent.mm.feature.sns.SnsFeatureService");
            com.tencent.mm.plugin.sns.ui.widget.c3.g();
            SnsMethodCalculate.markEndTimeMs("resetSnsPostDescPreloadTextViewConfig", "com.tencent.mm.feature.sns.SnsFeatureService");
            wt0.n nVar = (wt0.n) wt0.d0.f417016a.f416998e;
            synchronized (nVar.f417036a) {
                ((wt0.m) nVar.f417036a).clear();
            }
            if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da() != null) {
                ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().a();
                ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().i0();
            }
            Intent intent = new Intent();
            intent.putExtra("Intro_Need_Clear_Top ", true);
            intent.addFlags(67108864);
            intent.addFlags(536870912);
            ((com.tencent.mm.app.p7) hp3.g.b()).d(intent, settingDarkMode.getContext());
        }
    }
}
