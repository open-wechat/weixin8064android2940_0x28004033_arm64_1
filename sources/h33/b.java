package h33;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.plugin.appbrand.jsapi.w7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.e;
import ue.h;

/* loaded from: classes.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return w7.NAME;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("phoneNumber");
        if (x8.K0(strOptString)) {
            r().invoke(h(-1, "no number"));
            return;
        }
        e eVar = this.f295323a;
        Activity activityB = eVar != null ? eVar.B() : null;
        if (activityB == null) {
            r().invoke(h(-2, "ui lost"));
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse("tel:" + Uri.encode(strOptString)));
            h.a(activityB).j(intent, new a(this));
        } catch (Exception unused) {
            m2.e("MicroMsg.MBJsApiMakePhoneCall", "startActivity failed", null);
            r().invoke(h(-3, "call system ui fail"));
        }
    }
}
