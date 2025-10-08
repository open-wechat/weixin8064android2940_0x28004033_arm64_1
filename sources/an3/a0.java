package an3;

import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.plugin.webview.core.c3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import rg0.j1;
import xb0.v3;
import yb0.d3;
import yb0.m2;

/* loaded from: classes6.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f4642d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(j0 j0Var) {
        super(0);
        this.f4642d = j0Var;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        androidx.lifecycle.o lifecycle;
        j0 j0Var = this.f4642d;
        j0Var.getClass();
        d3 d3Var = (d3) bv4.n0.c(d3.class);
        bn3.x xVar = bn3.x.f17152b;
        ((v3) d3Var).getClass();
        ArrayList arrayList = (ArrayList) gj4.d3.f247365b;
        if (arrayList.contains(xVar)) {
            arrayList.remove(xVar);
            arrayList.size();
        }
        s0 s0Var = j0Var.f4673n;
        if (s0Var != null) {
            if (s0Var.f4715e != null) {
                j1.d().d(s0Var.f4715e);
            }
            j1.d().s(1532, s0Var);
        }
        BoxWebView boxWebView = j0Var.f4672m;
        if (boxWebView != null) {
            boxWebView.destroy();
        }
        j0Var.f4672m = null;
        if (j0Var.f4674o != null) {
            r0.f4713g.f4708a.clear();
        }
        m2 m2Var = j0Var.f4670h;
        if (m2Var != null) {
            ((c3) m2Var).D0();
        }
        Object obj = j0Var.f4669g;
        if (obj == null) {
            kotlin.jvm.internal.o.o("mContext");
            throw null;
        }
        androidx.lifecycle.y yVar = obj instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) obj : null;
        if (yVar != null && (lifecycle = yVar.getLifecycle()) != null) {
            lifecycle.c(j0Var.E);
        }
        return oh5.f0.f319900a;
    }
}
