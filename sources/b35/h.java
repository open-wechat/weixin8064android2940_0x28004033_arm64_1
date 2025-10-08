package b35;

import androidx.appcompat.app.AppCompatActivity;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f11739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f11740e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity appCompatActivity, i iVar) {
        super(0);
        this.f11739d = appCompatActivity;
        this.f11740e = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        x25.l0 l0Var;
        p25.c cVar = new p25.c(this.f11739d);
        ft4.f fVarD3 = this.f11740e.D3();
        if (fVarD3 != null && (l0Var = (x25.l0) fVarD3.getState()) != null) {
            HashSet hashSet = l0Var.f419611p;
            kotlin.jvm.internal.o.g(hashSet, "<set-?>");
            cVar.f323969g = hashSet;
        }
        return cVar;
    }
}
