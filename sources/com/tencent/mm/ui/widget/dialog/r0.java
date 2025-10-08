package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import android.widget.AdapterView;
import tw4.h4;
import tw4.s4;

/* loaded from: classes6.dex */
public class r0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f198586d;

    public r0(i1 i1Var) {
        this.f198586d = i1Var;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        i1 i1Var = this.f198586d;
        if (i16 < i1Var.f198449J.size() || i1Var.K.size() <= 0 || i16 >= i1Var.f198449J.size() + i1Var.K.size()) {
            return true;
        }
        h4 h4Var = (h4) i1Var.K.getItem(i16 - i1Var.f198449J.size());
        if (h4Var == null || h4Var.f367662r) {
            return false;
        }
        s4 s4Var = i1Var.f198473s;
        if (s4Var == null) {
            return true;
        }
        s4Var.a(h4Var, i16);
        return true;
    }
}
