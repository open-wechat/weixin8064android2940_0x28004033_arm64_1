package xb2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import kotlin.jvm.internal.q;
import y00.i0;
import y00.l0;

/* loaded from: classes3.dex */
public final class l extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f422188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar) {
        super(0);
        this.f422188d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        l0 l0Var = (l0) n0.c(l0.class);
        Context context = this.f422188d.f111732d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        i0 i0VarDa = ((v00.q) l0Var).da((AppCompatActivity) context);
        ((fg2.i0) i0VarDa).f(y00.a.f428569d, 10);
        return i0VarDa;
    }
}
