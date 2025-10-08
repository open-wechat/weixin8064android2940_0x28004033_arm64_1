package j52;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f276997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(AppCompatActivity appCompatActivity) {
        super(0);
        this.f276997d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f276997d;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(x3.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (x3) c1VarA;
    }
}
