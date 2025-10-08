package ee2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f220635e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(r2 r2Var, int i16) {
        super(0);
        this.f220634d = r2Var;
        this.f220635e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        r2 r2Var = this.f220634d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(r2Var.f389177b);
        AppCompatActivity appCompatActivity = r2Var.f389177b;
        r1Var.g(appCompatActivity.getResources().getString(R.string.d4i));
        r1Var.n(appCompatActivity.getResources().getString(R.string.f47355d41));
        int i16 = this.f220635e;
        r1Var.l(new g2(r2Var, i16));
        r1Var.j(appCompatActivity.getResources().getString(R.string.f47354d40));
        r1Var.i(new h2(r2Var, i16));
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
