package fe2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228394d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(l5 l5Var) {
        super(0);
        this.f228394d = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228394d;
        td2.c cVar = l5Var.f389183c;
        if (cVar != null) {
            AppCompatActivity appCompatActivity = l5Var.f389182b;
            kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            cVar.goGetLuckMoney((MMActivity) appCompatActivity, ((zd2.v0) l5Var.c(zd2.v0.class)).U4, !((zd2.v0) l5Var.c(zd2.v0.class)).c5());
        }
        ((zd2.v0) l5Var.c(zd2.v0.class)).U4 = null;
        return oh5.f0.f319900a;
    }
}
