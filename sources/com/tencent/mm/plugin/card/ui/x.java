package com.tencent.mm.plugin.card.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class x implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a0 f90052d;

    public x(a0 a0Var) {
        this.f90052d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a0 a0Var = this.f90052d;
        return ((TextView) a0Var.findViewById(R.id.a1o)).getText().toString() + ' ' + ((TextView) a0Var.findViewById(R.id.bcg)).getText().toString() + ' ' + ((TextView) a0Var.findViewById(R.id.c0u)).getText().toString();
    }
}
