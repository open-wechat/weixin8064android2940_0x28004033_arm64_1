package com.tencent.mm.plugin.nearlife.ui;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes10.dex */
public class z implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearLifeCreatePoiUI f143528d;

    public z(NearLifeCreatePoiUI nearLifeCreatePoiUI) {
        this.f143528d = nearLifeCreatePoiUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        g0 g0Var = g0.INSTANCE;
        NearLifeCreatePoiUI nearLifeCreatePoiUI = this.f143528d;
        g0Var.c(11138, "3", "0", nearLifeCreatePoiUI.f143452s);
        nearLifeCreatePoiUI.setResult(0, new Intent());
        nearLifeCreatePoiUI.finish();
    }
}
