package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class g6 implements com.tencent.mm.plugin.exdevice.model.e3 {

    /* renamed from: a */
    public final /* synthetic */ ExdeviceRankInfoUI f93921a;

    public g6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f93921a = exdeviceRankInfoUI;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.e3
    public void a(String str) {
        Intent intent = new Intent();
        intent.putExtra("Ksnsupload_appid", "wx7fa037cc7dfabad5");
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f93921a;
        intent.putExtra("Ksnsupload_appname", exdeviceRankInfoUI.getString(R.string.c5n));
        intent.putExtra("Ksnsupload_source", 1);
        intent.putExtra("need_result", true);
        String strA = nt0.k2.a("wx_sport");
        nt0.k2.d().c(strA, true).i("prePublishId", "wx_sport");
        intent.putExtra("reportSessionId", strA);
        intent.putExtra("Ksnsupload_type", 0);
        intent.putExtra("sns_kemdia_path", str);
        oq4.l.n(exdeviceRankInfoUI, "sns", ".ui.SnsUploadUI", intent, 2);
    }
}
