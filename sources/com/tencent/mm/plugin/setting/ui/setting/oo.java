package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class oo implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ qo f151888d;

    public oo(qo qoVar) {
        this.f151888d = qoVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        qo qoVar = this.f151888d;
        g4Var.s(0, qoVar.f151944d.getString(R.string.h__), qoVar.f151944d.getString(R.string.inh), qoVar.f151944d.getResources().getDrawable(R.raw.circle_notreceive), false);
        g4Var.s(1, qoVar.f151944d.getString(R.string.h_b), qoVar.f151944d.getString(R.string.inh), qoVar.f151944d.getResources().getDrawable(R.raw.circle_notvisible), false);
    }
}
