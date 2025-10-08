package u32;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f369337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f369338e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(c75.s0 s0Var, sf2.y0 y0Var) {
        super(0);
        this.f369337d = s0Var;
        this.f369338e = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f369337d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(fk2.r.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        sf2.y0 y0Var = this.f369338e;
        ((fk2.r) c1VarA).E3(y0Var.f355659d.field_feedId, y0Var);
        return oh5.f0.f319900a;
    }
}
