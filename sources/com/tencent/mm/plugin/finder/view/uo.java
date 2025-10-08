package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class uo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ap f125145d;

    /* renamed from: e */
    public final /* synthetic */ EditText f125146e;

    /* renamed from: f */
    public final /* synthetic */ View f125147f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo(ap apVar, EditText editText, View view) {
        super(0);
        this.f125145d = apVar;
        this.f125146e = editText;
        this.f125147f = view;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zE = ap.e(this.f125145d, this.f125146e.getText().toString());
        View view = this.f125147f;
        ((TextView) view.findViewById(R.id.b2z)).setEnabled(zE);
        md2.k4 k4Var = md2.k4.f304092a;
        View viewFindViewById = view.findViewById(R.id.b2z);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        k4Var.X2((TextView) viewFindViewById, zE, false);
        return oh5.f0.f319900a;
    }
}
