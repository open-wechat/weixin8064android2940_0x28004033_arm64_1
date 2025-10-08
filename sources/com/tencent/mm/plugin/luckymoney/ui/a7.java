package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class a7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d7 f138036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(d7 d7Var) {
        super(1);
        this.f138036d = d7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d7 d7Var = this.f138036d;
        TextView textView = (TextView) d7Var.findViewById(R.id.j06);
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) (textView != null ? textView.getText() : null));
        sb6.append(d7Var.getString(R.string.gju));
        return sb6.toString();
    }
}
