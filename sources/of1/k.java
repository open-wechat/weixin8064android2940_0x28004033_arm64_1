package of1;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import d05.z;
import kotlin.jvm.internal.q;
import ph5.c0;

/* loaded from: classes.dex */
public final class k extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f319280d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity appCompatActivity) {
        super(0);
        this.f319280d = appCompatActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f319280d;
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(j.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return c0.d(c1VarA);
    }
}
