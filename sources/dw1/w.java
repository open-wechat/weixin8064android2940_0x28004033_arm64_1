package dw1;

import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.ui.widget.dialog.t1;
import dl.jx;
import h21.b5;
import wq4.c06;

/* loaded from: classes7.dex */
public final class w implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b5 f216844a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c06 f216845b;

    public w(b5 b5Var, c06 c06Var) {
        this.f216844a = b5Var;
        this.f216845b = c06Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            String str2 = this.f216844a.field_username;
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = str2;
            jxVar.f213337b = this.f216845b.f396042m;
            jxVar.f213339d = com.tencent.mm.plugin.appbrand.ad.jsapi.c.CTRL_INDEX;
            startAppBrandUIFromOuterEvent.e();
        }
    }
}
