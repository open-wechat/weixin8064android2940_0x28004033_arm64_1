package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class rj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kk f188054d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(kk kkVar) {
        super(0);
        this.f188054d = kkVar;
    }

    @Override // di5.a
    public Object invoke() {
        kk kkVar = this.f188054d;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(kkVar.f186947d.g(), 0, 2, true);
        o3Var.q(kkVar.f186947d.g().getString(R.string.b6i));
        LinearLayout linearLayout = new LinearLayout(kkVar.f186947d.g());
        linearLayout.setOrientation(1);
        linearLayout.addView((WxRecyclerView) ((oh5.n) kkVar.f187680n).getValue());
        oh5.g gVar = kkVar.f187681o;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        linearLayout.addView((View) value);
        o3Var.k(linearLayout, 0, 0);
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((View) value2).setOnClickListener(new uj(kkVar));
        o3Var.f198543o = true;
        return o3Var;
    }
}
