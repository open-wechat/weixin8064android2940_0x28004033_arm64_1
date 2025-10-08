package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class k8 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingSnsBackgroundUI f159646d;

    public k8(SettingSnsBackgroundUI settingSnsBackgroundUI) {
        this.f159646d = settingSnsBackgroundUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI$5");
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f159646d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI$5");
    }
}
