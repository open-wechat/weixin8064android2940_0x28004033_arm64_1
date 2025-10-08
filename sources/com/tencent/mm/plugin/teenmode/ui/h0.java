package com.tencent.mm.plugin.teenmode.ui;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.TeenModeBindStruct;

/* loaded from: classes7.dex */
public final class h0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f163114a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BindGuardianMsgUI f163115b;

    public h0(com.tencent.mm.ui.widget.dialog.r3 r3Var, BindGuardianMsgUI bindGuardianMsgUI) {
        this.f163114a = r3Var;
        this.f163115b = bindGuardianMsgUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f163114a.dismiss();
        int i16 = fVar.f66521b;
        BindGuardianMsgUI bindGuardianMsgUI = this.f163115b;
        if (i16 == 0 && fVar.f66520a == 0) {
            TeenModeBindStruct teenModeBindStruct = new TeenModeBindStruct();
            teenModeBindStruct.f58156d = 1L;
            teenModeBindStruct.f58157e = 2L;
            teenModeBindStruct.f58158f = 2L;
            int i17 = BindGuardianMsgUI.f162916r;
            teenModeBindStruct.f58159g = teenModeBindStruct.b("targetUsername", bindGuardianMsgUI.L6(), true);
            return Boolean.valueOf(teenModeBindStruct.k());
        }
        String string = fVar.f66522c;
        int i18 = BindGuardianMsgUI.f162916r;
        TextView textView = (TextView) bindGuardianMsgUI.findViewById(R.id.dhj);
        textView.setVisibility(0);
        if (string == null) {
            string = bindGuardianMsgUI.getString(R.string.f46361tn);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        textView.setText(string);
        return oh5.f0.f319900a;
    }
}
