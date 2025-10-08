package ee2;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220675d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(r2 r2Var) {
        super(0);
        this.f220675d = r2Var;
    }

    @Override // di5.a
    public Object invoke() {
        qw2.s1 s1Var = (qw2.s1) bv4.n0.c(qw2.s1.class);
        r2 r2Var = this.f220675d;
        AppCompatActivity appCompatActivity = r2Var.f389177b;
        String string = ((zd2.v0) r2Var.c(zd2.v0.class)).Q4;
        if (string == null && (string = ((zd2.x0) r2Var.c(zd2.x0.class)).f444317q.getString(22)) == null) {
            string = "";
        }
        int i16 = ((zd2.v0) r2Var.c(zd2.v0.class)).R4;
        Boolean bool = Boolean.FALSE;
        ((qw2.g1) s1Var).ga(appCompatActivity, string, i16, bool, bool, Long.valueOf(((zd2.x0) r2Var.c(zd2.x0.class)).f444317q.getLong(0)));
        td2.b bVar = r2Var.f389178c;
        if (bVar != null) {
            bVar.hideLoadingLayer(false);
        }
        ((zd2.v0) r2Var.c(zd2.v0.class)).E1 = false;
        td2.b bVar2 = r2Var.f389178c;
        if (bVar2 != null) {
            bVar2.postDelayed(new o2(r2Var), 200L);
        }
        return oh5.f0.f319900a;
    }
}
