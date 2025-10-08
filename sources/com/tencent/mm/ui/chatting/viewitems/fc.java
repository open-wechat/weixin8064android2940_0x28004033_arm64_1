package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class fc extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public MMNeat7extView f191023b;

    public fc a(View view) {
        super.create(view);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) view.findViewById(R.id.bkl);
        this.f191023b = mMNeat7extView;
        mMNeat7extView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(mMNeat7extView, new com.tencent.mm.pluginsdk.ui.span.w0(this.f191023b.getContext())));
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
        return this;
    }

    public void b(fc fcVar, com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str, a0 a0Var, boolean z16) throws Exception {
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null || qVarU.f347435i != 47) {
            return;
        }
        String strReplace = qVarU.f347451m;
        Bundle bundle = new Bundle();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347448l0)) {
            if (strReplace.contains("{recver}")) {
                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                String str2 = qVarU.f347448l0;
                ((o53.a) u0Var).getClass();
                strReplace = strReplace.replace("{recver}", nt0.x1.c(str2));
            }
            bundle.putString("receiver_name", qVarU.f347448l0);
        }
        bundle.putString("rawUrl", qVarU.f347439j);
        bundle.putString("sender_name", i8Var.V0());
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        int textSize = (int) fcVar.f191023b.getTextSize();
        ((w90.e) xVar).getClass();
        fcVar.f191023b.c(com.tencent.mm.pluginsdk.ui.span.a0.l(context, strReplace, textSize, 4, bundle, true), TextView.BufferType.SPANNABLE, null);
        fcVar.f191023b.setTag(new gt(i8Var, cVar.B(), fcVar, i8Var.V0()));
        if (nt0.n8.b().F()) {
            fcVar.f191023b.setOnLongClickListener(a0Var.q(cVar));
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f191023b;
    }
}
