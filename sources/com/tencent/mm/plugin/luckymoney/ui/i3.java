package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class i3 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l3 f138392d;

    public i3(l3 l3Var) {
        this.f138392d = l3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l3 l3Var = this.f138392d;
        return ((Object) ((TextView) l3Var.findViewById(R.id.j06)).getText()) + l3Var.getString(R.string.gju);
    }
}
