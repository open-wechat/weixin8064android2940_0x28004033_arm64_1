package de2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k4 f210557d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(k4 k4Var) {
        super(0);
        this.f210557d = k4Var;
    }

    @Override // di5.a
    public Object invoke() {
        k4 k4Var = this.f210557d;
        td2.a aVar = k4Var.f389172c;
        AppCompatActivity appCompatActivity = k4Var.f389171b;
        if (aVar != null) {
            kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            aVar.goGetLuckMoney((MMActivity) appCompatActivity, ((zd2.v0) k4Var.c(zd2.v0.class)).U4, true);
        }
        ((zd2.v0) k4Var.c(zd2.v0.class)).U4 = null;
        md2.k4.f304092a.w(appCompatActivity, k4Var.f389186a, k4Var.f389172c);
        return oh5.f0.f319900a;
    }
}
