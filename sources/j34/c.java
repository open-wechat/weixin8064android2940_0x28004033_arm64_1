package j34;

import android.view.View;
import ck0.j;
import ck0.k;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import k34.e;
import kotlin.jvm.internal.o;
import o34.p;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c extends e {
    @Override // l23.c0
    public String f() {
        return "updatePagView";
    }

    @Override // k34.e
    public boolean w(int i16, View view, JSONObject data) {
        o.g(view, "view");
        o.g(data, "data");
        MMPAGView mMPAGView = (MMPAGView) ((CoverViewContainer) view).d(MMPAGView.class);
        if (mMPAGView == null) {
            m2.s("MicroMsg.MBJsApiUpdatePagView", "onUpdateView(viewId : " + i16 + ") failed, targetView is null", null);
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
