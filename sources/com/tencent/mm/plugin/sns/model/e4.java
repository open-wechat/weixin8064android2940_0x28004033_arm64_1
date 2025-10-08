package com.tencent.mm.plugin.sns.model;

import android.content.SharedPreferences;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f154387d;

    /* renamed from: e */
    public final /* synthetic */ int f154388e;

    /* renamed from: f */
    public final /* synthetic */ f4 f154389f;

    public e4(f4 f4Var, String str, int i16) {
        this.f154389f = f4Var;
        this.f154387d = str;
        this.f154388e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1$4");
        SharedPreferences.Editor editorEdit = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("sns_ad_download_resource_preferences", 0).edit();
        String str = this.f154387d;
        editorEdit.putBoolean(str, true).commit();
        g4.e(this.f154389f.f154404d).n(str, this.f154388e);
        l4.Zb().x(str, null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1$4");
    }
}
