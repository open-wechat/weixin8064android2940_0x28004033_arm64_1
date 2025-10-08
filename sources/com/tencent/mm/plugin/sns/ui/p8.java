package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.events.SightSendResultEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SightUploadUI f160184d;

    public p8(SightUploadUI sightUploadUI) {
        this.f160184d = sightUploadUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SightUploadUI$3");
        SightSendResultEvent sightSendResultEvent = new SightSendResultEvent();
        dl.ru ruVar = sightSendResultEvent.f52125g;
        ruVar.f214020a = 0;
        ruVar.f214021b = false;
        sightSendResultEvent.e();
        SightUploadUI sightUploadUI = this.f160184d;
        sightUploadUI.hideVKB();
        sightUploadUI.finish();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SightUploadUI$3");
        return true;
    }
}
