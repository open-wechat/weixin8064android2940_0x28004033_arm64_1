package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import dl.jx;
import wq4.c06;

/* loaded from: classes7.dex */
public final class j7 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h21.b5 f93988a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c06 f93989b;

    public j7(h21.b5 b5Var, c06 c06Var) {
        this.f93988a = b5Var;
        this.f93989b = c06Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            String str2 = this.f93988a.field_username;
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = str2;
            jxVar.f213337b = this.f93989b.f396042m;
            jxVar.f213339d = com.tencent.mm.plugin.appbrand.ad.jsapi.c.CTRL_INDEX;
            startAppBrandUIFromOuterEvent.e();
        }
    }
}
