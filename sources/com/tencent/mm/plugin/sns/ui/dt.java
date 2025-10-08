package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes13.dex */
public class dt implements com.tencent.mm.ui.v9 {

    /* renamed from: d */
    public final /* synthetic */ String f158425d;

    /* renamed from: e */
    public final /* synthetic */ String f158426e;

    /* renamed from: f */
    public final /* synthetic */ String f158427f;

    /* renamed from: g */
    public final /* synthetic */ String f158428g;

    /* renamed from: h */
    public final /* synthetic */ String f158429h;

    /* renamed from: i */
    public final /* synthetic */ String f158430i;

    /* renamed from: m */
    public final /* synthetic */ String f158431m;

    /* renamed from: n */
    public final /* synthetic */ String f158432n;

    /* renamed from: o */
    public final /* synthetic */ String f158433o;

    /* renamed from: p */
    public final /* synthetic */ SnsTransparentUI f158434p;

    public dt(SnsTransparentUI snsTransparentUI, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.f158434p = snsTransparentUI;
        this.f158425d = str;
        this.f158426e = str2;
        this.f158427f = str3;
        this.f158428g = str4;
        this.f158429h = str5;
        this.f158430i = str6;
        this.f158431m = str7;
        this.f158432n = str8;
        this.f158433o = str9;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("mmOnActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1");
        SnsTransparentUI snsTransparentUI = this.f158434p;
        if (i17 == -1) {
            String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
            if (stringExtra == null || stringExtra.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsTransparentUI", "mmOnActivityResult fail, toUser is null", null);
                snsTransparentUI.finish();
                SnsMethodCalculate.markEndTimeMs("mmOnActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1");
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("SnsTransparentUI", "doTransimt snsAdNativeLadingPagesUI is ok", null);
            xp4.t3 t3Var = xp4.s3.f426108a;
            com.tencent.mm.ui.y9 controller = snsTransparentUI.getController();
            String str = this.f158426e;
            String str2 = this.f158427f;
            String str3 = this.f158428g;
            String string = snsTransparentUI.getResources().getString(R.string.ya);
            ct ctVar = new ct(this, this.f158425d, snsTransparentUI, stringExtra);
            ((ww.z0) t3Var).getClass();
            xp4.i1.j(controller, str, str2, str3, null, true, string, ctVar);
        } else {
            snsTransparentUI.finish();
        }
        SnsMethodCalculate.markEndTimeMs("mmOnActivityResult", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1");
    }
}
