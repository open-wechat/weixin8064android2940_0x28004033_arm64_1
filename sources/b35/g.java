package b35;

import androidx.appcompat.app.AppCompatActivity;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f11731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f11732e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity appCompatActivity, i iVar) {
        super(0);
        this.f11731d = appCompatActivity;
        this.f11732e = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        x25.l0 l0Var;
        p25.e eVar = new p25.e(this.f11731d);
        ft4.f fVarD3 = this.f11732e.D3();
        if (fVarD3 != null && (l0Var = (x25.l0) fVarD3.getState()) != null) {
            HashSet hashSet = l0Var.f419611p;
            kotlin.jvm.internal.o.g(hashSet, "<set-?>");
            eVar.f323974g = hashSet;
        }
        return eVar;
    }
}
