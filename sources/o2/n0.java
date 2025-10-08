package o2;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.LinkedHashMap;

/* loaded from: classes12.dex */
public final class n0 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f316016a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f316017b;

    public n0(p0 p0Var, Object obj) {
        this.f316016a = p0Var;
        this.f316017b = obj;
    }

    public void a(int i16, long j16) {
        p0 p0Var = this.f316016a;
        q2.w wVar = (q2.w) ((LinkedHashMap) p0Var.f316035h).get(this.f316017b);
        if (wVar == null || !wVar.x()) {
            return;
        }
        int i17 = wVar.r().f285542f;
        if (i16 < 0 || i16 >= i17) {
            throw new IndexOutOfBoundsException("Index (" + i16 + ") is out of bound of [0, " + i17 + ')');
        }
        if (!(!wVar.A)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        q2.w wVar2 = p0Var.f316028a;
        wVar2.f332492q = true;
        q2.r1 r1VarA = q2.q0.a(wVar);
        q2.w layoutNode = (q2.w) wVar.r().f285540d[i16];
        kotlin.jvm.internal.o.g(layoutNode, "layoutNode");
        q2.d1 d1Var = ((AndroidComposeView) r1VarA).f6133J;
        d1Var.f(layoutNode, j16);
        d1Var.b(false);
        wVar2.f332492q = false;
    }
}
