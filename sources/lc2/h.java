package lc2;

import android.content.Context;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.assist.z3;
import dz0.pa;
import kotlin.jvm.internal.o;
import nz.r;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class h extends g {

    /* renamed from: f, reason: collision with root package name */
    public boolean f297458f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ViewGroup root) {
        super(root);
        o.g(root, "root");
    }

    @Override // lc2.g
    public int c() {
        if (this.f297458f) {
            return 0;
        }
        this.f297458f = true;
        z3 z3Var = z3.f97244a;
        String strB = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        z3Var.a(strB, "", fx1.b.c(), "person_page_private_letter", "");
        return 0;
    }

    @Override // lc2.g
    public void d() throws JSONException {
        z3 z3Var = z3.f97244a;
        String strB = b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        z3Var.b(strB, fx1.b.c(), "person_page_private_letter", "");
        bv4.m mVarC = n0.c(pa.class);
        o.f(mVarC, "getService(...)");
        Context context = this.f297456d.getContext();
        o.f(context, "getContext(...)");
        ((j0) n0.c(j0.class)).Re(context, null);
    }
}
