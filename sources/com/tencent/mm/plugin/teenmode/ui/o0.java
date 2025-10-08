package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindGuardianMsgUI f163182d;

    public o0(BindGuardianMsgUI bindGuardianMsgUI) {
        this.f163182d = bindGuardianMsgUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/BindGuardianMsgUI$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindGuardianMsgUI bindGuardianMsgUI = this.f163182d;
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(bindGuardianMsgUI, "", bindGuardianMsgUI.getContext().getString(R.string.yb), true, false, null);
        ((TextView) bindGuardianMsgUI.findViewById(R.id.dhj)).setVisibility(8);
        int i16 = bindGuardianMsgUI.getIntent().getIntExtra("intent_extra_msg_type", 0) == 102 ? 1 : 0;
        String strL6 = bindGuardianMsgUI.L6();
        kotlin.jvm.internal.o.d(strL6);
        String str = (String) ((oh5.n) bindGuardianMsgUI.f162925p).getValue();
        kotlin.jvm.internal.o.d(str);
        ma5.g gVarJ = new m44.b1(strL6, str, i16).j();
        gVarJ.m(bindGuardianMsgUI);
        gVarJ.s(new h0(r3VarP, bindGuardianMsgUI));
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/BindGuardianMsgUI$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
