package um;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f374204d;

    /* renamed from: e */
    public final /* synthetic */ a0 f374205e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity appCompatActivity, a0 a0Var) {
        super(0);
        this.f374204d = appCompatActivity;
        this.f374205e = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String strJ3 = a0.J3(this.f374205e);
        kotlin.jvm.internal.o.f(strJ3, "access$getChatroomName(...)");
        return new q25.d(this.f374204d, strJ3, ph5.p0.f327427d);
    }
}
