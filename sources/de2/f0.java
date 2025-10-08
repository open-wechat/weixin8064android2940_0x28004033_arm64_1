package de2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210381d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(k4 k4Var) {
        super(0);
        this.f210381d = k4Var;
    }

    @Override // di5.a
    public Object invoke() {
        k4 k4Var = this.f210381d;
        td2.a aVar = k4Var.f389172c;
        if (aVar != null) {
            AppCompatActivity appCompatActivity = k4Var.f389171b;
            kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            aVar.goGetLuckMoney((MMActivity) appCompatActivity, ((zd2.v0) k4Var.c(zd2.v0.class)).U4, true);
        }
        ((zd2.v0) k4Var.c(zd2.v0.class)).U4 = null;
        return oh5.f0.f319900a;
    }
}
