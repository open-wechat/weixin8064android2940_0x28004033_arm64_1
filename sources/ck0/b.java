package ck0;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxMBSwitch;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import di5.l;
import kotlin.jvm.internal.o;
import l23.s;
import oh5.n;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class b extends bk0.c {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f24402e = oh5.h.a(new a(this));

    @Override // l23.c0
    public String f() {
        return "insertPagView";
    }

    @Override // bk0.c
    public void y(JSONObject data, j23.i coverViewDelegate, l callback) {
        o.g(data, "data");
        o.g(coverViewDelegate, "coverViewDelegate");
        o.g(callback, "callback");
        if (((s) this.f295323a) == null) {
            m2.e("MicroMsg.MBJsApiInsertPagView", "hy: no activity provided! fail to insert PAG View", null);
            callback.invoke(null);
            return;
        }
        l23.e eVar = this.f295323a;
        o.d(eVar);
        Context contextB = ((s) eVar).B();
        if (contextB == null) {
            contextB = a3.f181960a;
        }
        o.d(contextB);
        MMPAGView mMPAGView = new MMPAGView(contextB);
        mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxMBSwitch()) == 1);
        k.f24423a.a((t1) ((n) this.f24402e).getValue(), data, mMPAGView);
        callback.invoke(mMPAGView);
    }
}
