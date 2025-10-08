package com.tencent.mm.plugin.shake.ui;

import android.content.DialogInterface;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ShakeActionReportStruct;
import com.tencent.mm.storage.n9;

/* loaded from: classes7.dex */
public class m0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o0 f152556d;

    public m0(o0 o0Var) {
        this.f152556d = o0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        n9 n9Var = this.f152556d.f152563d.f152460e;
        n9Var.f183653d.delete(n9Var.getTableName(), null, null);
        this.f152556d.f152563d.f152461f.q();
        TextView textView = (TextView) this.f152556d.f152563d.findViewById(R.id.dfo);
        textView.setText(R.string.i8k);
        textView.setVisibility(0);
        this.f152556d.f152563d.enableOptionMenu(false);
        ShakeActionReportStruct shakeActionReportStruct = new ShakeActionReportStruct();
        rd5.u0 u0Var = rd5.t0.f344539d;
        aq3.a aVar = new aq3.a(shakeActionReportStruct, 152);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(aVar, 100L, null);
    }
}
