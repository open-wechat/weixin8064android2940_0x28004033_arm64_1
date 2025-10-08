package com.tencent.mm.app.plugin;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelsimple.i1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import qo4.i0;
import tw4.u7;
import wq4.oc6;

/* loaded from: classes9.dex */
public class y implements i0 {

    /* renamed from: a */
    public final /* synthetic */ r3 f51114a;

    /* renamed from: b */
    public final /* synthetic */ URISpanHandlerSet.DeeplinkUriSpanHandler f51115b;

    public y(URISpanHandlerSet.DeeplinkUriSpanHandler deeplinkUriSpanHandler, r3 r3Var) {
        this.f51115b = deeplinkUriSpanHandler;
        this.f51114a = r3Var;
    }

    @Override // qo4.i0
    public void b(int i16, int i17, String str, n1 n1Var, boolean z16) {
        oc6 oc6VarL;
        r3 r3Var = this.f51114a;
        if (r3Var != null && r3Var.isShowing()) {
            r3Var.dismiss();
        }
        if (n1Var == null || i16 == 0 || i17 == 0 || !(n1Var instanceof i1) || (oc6VarL = ((i1) n1Var).L()) == null) {
            return;
        }
        URISpanHandlerSet.DeeplinkUriSpanHandler deeplinkUriSpanHandler = this.f51115b;
        if (URISpanHandlerSet.this.f50999a == null || x8.K0(oc6VarL.f406474g)) {
            return;
        }
        Context context = URISpanHandlerSet.this.f50999a;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(URISpanHandlerSet.this.f50999a.getString(R.string.yv));
        sb6.append(" : ");
        String str2 = oc6VarL.f406474g;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        u7.makeText(context, sb6.toString(), 0).show();
    }
}
