package um;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f374207d;

    /* renamed from: e */
    public final /* synthetic */ a0 f374208e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity appCompatActivity, a0 a0Var) {
        super(0);
        this.f374207d = appCompatActivity;
        this.f374208e = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        a0 a0Var = this.f374208e;
        String strJ3 = a0.J3(a0Var);
        kotlin.jvm.internal.o.f(strJ3, "access$getChatroomName(...)");
        String str = (String) ((oh5.n) a0Var.f374159g).getValue();
        kotlin.jvm.internal.o.f(str, "access$getManagerHeadDisplay(...)");
        return new q25.i(this.f374207d, strJ3, str);
    }
}
