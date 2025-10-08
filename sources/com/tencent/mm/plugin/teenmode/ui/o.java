package com.tencent.mm.plugin.teenmode.ui;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.TeenModeAuthStruct;
import com.tencent.mm.sdk.platformtools.da;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f163179a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tn0.e f163180b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AuthorizationDetailUI f163181c;

    public o(com.tencent.mm.ui.widget.dialog.r3 r3Var, tn0.e eVar, AuthorizationDetailUI authorizationDetailUI) {
        this.f163179a = r3Var;
        this.f163180b = eVar;
        this.f163181c = authorizationDetailUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Map mapC;
        String str;
        rn0.q qVarU;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f163179a.dismiss();
        int i16 = fVar.f66521b;
        AuthorizationDetailUI authorizationDetailUI = this.f163181c;
        if (i16 == 0 && fVar.f66520a == 0) {
            tn0.e eVar = this.f163180b;
            if (eVar.f365977d == 3 && (mapC = da.c(eVar.f365978e, "content", null)) != null && (str = (String) mapC.get(".content")) != null && (qVarU = rn0.q.u(str)) != null) {
                TeenModeAuthStruct teenModeAuthStruct = new TeenModeAuthStruct();
                teenModeAuthStruct.f58150d = 2L;
                teenModeAuthStruct.f58151e = 2L;
                teenModeAuthStruct.f58152f = 3L;
                int i17 = AuthorizationDetailUI.f162896u;
                teenModeAuthStruct.f58153g = teenModeAuthStruct.b("requestID", String.valueOf(authorizationDetailUI.L6()), true);
                teenModeAuthStruct.f58154h = teenModeAuthStruct.b("requestResource", qVarU.f347439j, true);
                teenModeAuthStruct.k();
            }
        } else {
            String string = fVar.f66522c;
            int i18 = AuthorizationDetailUI.f162896u;
            TextView textView = (TextView) authorizationDetailUI.findViewById(R.id.dhj);
            textView.setVisibility(0);
            if (string == null) {
                string = authorizationDetailUI.getString(R.string.f46361tn);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            textView.setText(string);
        }
        return oh5.f0.f319900a;
    }
}
