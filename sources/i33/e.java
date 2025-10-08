package i33;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.i1;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

/* loaded from: classes.dex */
public final class e extends b0 {
    @Override // l23.c0
    public String f() {
        return "showActionSheet";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        Context contextB;
        i1 i1Var;
        o.g(data, "data");
        String strOptString = data.optString("headTitle", "");
        String strOptString2 = data.optString("headIconUrl", "");
        String strOptString3 = data.optString("cancelText", "");
        m2.j("MBJsApiShowActionSheet", "headTitle: " + strOptString + ", headIconUrl: " + strOptString2 + ", cancelText: " + strOptString3, null);
        l23.e eVar = this.f295323a;
        if (eVar == null || (contextB = eVar.B()) == null) {
            contextB = a3.f181960a;
        }
        if (x8.K0(strOptString)) {
            i1Var = new i1(contextB, 1, false);
        } else if (x8.K0(strOptString2)) {
            i1 i1Var2 = new i1(contextB, 1, true);
            i1Var2.q(strOptString, 17, 0);
            i1Var = i1Var2;
        } else {
            i1 i1Var3 = new i1(contextB, 1, false);
            View viewInflate = ad.b(contextB).inflate(R.layout.b_e, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(R.id.ocb);
            o.f(viewFindViewById, "findViewById(...)");
            wu0.f fVar = new wu0.f();
            fVar.f417282c = true;
            vu0.a.b().h(strOptString2, (ImageView) viewFindViewById, fVar.a());
            View viewFindViewById2 = viewInflate.findViewById(R.id.odf);
            o.f(viewFindViewById2, "findViewById(...)");
            ((TextView) viewFindViewById2).setText(strOptString);
            i1Var3.r(viewInflate, false);
            i1Var = i1Var3;
        }
        i1Var.f198461i = new a(data, this);
        i1Var.f198469q = new b(this);
        if (!x8.K0(strOptString3)) {
            i1Var.m(strOptString3);
        }
        i1Var.A = new c(this);
        i1Var.p(new d(this));
        i1Var.u();
    }
}
