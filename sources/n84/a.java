package n84;

import android.content.Context;
import b94.t2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import f74.k8;
import f74.n3;
import gf5.bc0;
import vj.i9;

/* loaded from: classes9.dex */
public final class a implements g84.c {

    /* renamed from: a, reason: collision with root package name */
    public static final a f309404a = new a();

    @Override // g84.c
    public void k() {
        n3 n3Var;
        i9 i9Var = (i9) n0.c(i9.class);
        if (i9Var == null || (n3Var = ((k8) i9Var).f226806o) == null) {
            return;
        }
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        n3Var.a(context);
    }

    @Override // g84.c
    public int l() {
        return 67;
    }

    @Override // g84.c
    public g74.a m() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // g84.c
    public String n() {
        return "TingBasicPlayApp";
    }

    @Override // g84.c
    public boolean o() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // g84.c
    public t2 p() {
        return t2.f13508m;
    }

    @Override // g84.c
    public bc0 q() {
        return bc0.Basic;
    }

    @Override // g84.c
    public void r() {
        k();
    }
}
