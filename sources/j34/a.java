package j34;

import android.content.Context;
import android.view.View;
import ck0.j;
import ck0.k;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxMBSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;
import o34.p;
import org.json.JSONObject;
import qy1.d;

/* loaded from: classes8.dex */
public final class a extends k34.a {
    @Override // l23.c0
    public String f() {
        return "insertPagView";
    }

    @Override // k34.a
    public View w(Context context, JSONObject data, int i16) {
        o.g(context, "context");
        o.g(data, "data");
        MMPAGView mMPAGView = new MMPAGView(context);
        mMPAGView.o(d.g().c(new RepairerConfigRfxMBSwitch()) == 1);
        return new CoverViewContainer(context, mMPAGView);
    }

    @Override // k34.a
    public boolean x(int i16, View view, JSONObject data) {
        o.g(view, "view");
        o.g(data, "data");
        MMPAGView mMPAGView = (MMPAGView) ((CoverViewContainer) view).d(MMPAGView.class);
        if (mMPAGView == null) {
            m2.s("MicroMsg.MBJsApiInsertPagView", "onInsertView(viewId : " + i16 + ") failed, targetView is null", null);
            return false;
        }
        p pVar = (p) this.f295323a;
        if (pVar == null) {
            return false;
        }
        pVar.h0();
        j jVar = k.f24423a;
        p pVar2 = (p) this.f295323a;
        t1 t1VarB = pVar2 != null ? pVar2.h0().b() : null;
        o.d(t1VarB);
        return jVar.a(t1VarB, data, mMPAGView);
    }
}
