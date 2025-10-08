package de2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f210489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f210490e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(int i16, k4 k4Var) {
        super(0);
        this.f210489d = i16;
        this.f210490e = k4Var;
    }

    @Override // di5.a
    public Object invoke() {
        k4 k4Var = this.f210490e;
        int i16 = this.f210489d;
        if (i16 == -3301) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(k4Var.f389171b);
            AppCompatActivity appCompatActivity = k4Var.f389171b;
            r1Var.g(appCompatActivity.getResources().getString(R.string.d4i));
            r1Var.n(appCompatActivity.getResources().getString(R.string.d3z));
            r1Var.l(new l3(k4Var, i16));
            r1Var.o();
        } else {
            com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(k4Var.f389171b);
            AppCompatActivity appCompatActivity2 = k4Var.f389171b;
            r1Var2.g(appCompatActivity2.getResources().getString(R.string.d4i));
            r1Var2.n(appCompatActivity2.getResources().getString(R.string.f47355d41));
            r1Var2.l(new m3(k4Var, i16));
            r1Var2.j(appCompatActivity2.getResources().getString(R.string.f47354d40));
            r1Var2.i(new n3(k4Var, i16));
            r1Var2.o();
        }
        return oh5.f0.f319900a;
    }
}
