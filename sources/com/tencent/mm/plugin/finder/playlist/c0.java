package com.tencent.mm.plugin.finder.playlist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m0 f115369d;

    /* renamed from: e */
    public final /* synthetic */ qi2.m f115370e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(m0 m0Var, qi2.m mVar) {
        super(1);
        this.f115369d = m0Var;
        this.f115370e = mVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        String strE = this.f115370e.e();
        m0 m0Var = this.f115369d;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(m0Var.k(), 0, false, true);
        View viewInflate = LayoutInflater.from(m0Var.k()).inflate(R.layout.dhn, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(R.id.bys);
        ((TextView) viewInflate.findViewById(R.id.qej)).setText(strE);
        viewFindViewById.setOnClickListener(new j0(v1Var));
        v1Var.k(viewInflate);
        v1Var.q();
        return oh5.f0.f319900a;
    }
}
