package com.tencent.mm.plugin.sns.model;

import android.content.Intent;
import android.os.Parcel;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class j6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f154568d;

    public j6(k6 k6Var, String str) {
        this.f154568d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.sns.storage.w1 w1VarO0;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager$2");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_clear_sns_tmp_file, true);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        Boolean boolValueOf = Boolean.valueOf(zNa);
        String str = this.f154568d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "removeDraftTmpFile clear:%s finalDraftKey:%s", boolValueOf, str);
        if (zNa && (w1VarO0 = l4.gc().O0(str)) != null) {
            byte[] bArr = w1VarO0.field_draft;
            if (!x8.M0(bArr)) {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(bArr, 0, bArr.length);
                parcelObtain.setDataPosition(0);
                try {
                    Intent intent = (Intent) Intent.CREATOR.createFromParcel(parcelObtain);
                    String stringExtra = intent.getStringExtra("KSightThumbPath");
                    String stringExtra2 = intent.getStringExtra("KSightPath");
                    SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
                    SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "delete %s, %s", stringExtra, stringExtra2);
                    kk3.c0 c0Var = kk3.c0.f290904a;
                    c0Var.l(stringExtra2);
                    c0Var.l(stringExtra);
                } catch (Exception unused) {
                    l4.gc().R0(str, null, 0);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager$2");
    }
}
