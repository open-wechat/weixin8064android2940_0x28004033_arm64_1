package b93;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.multitask.j2;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.n1;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z9;
import wq4.cg4;
import wq4.dg4;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f13396d;

    public a(b bVar) {
        this.f13396d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l0 l0Var = (l0) n0.c(l0.class);
        dg4 dg4Var = this.f13396d.f13399c;
        p1 p1Var = (p1) l0Var;
        p1Var.getClass();
        if (dg4Var != null) {
            dg4Var.getString(2);
        }
        if (dg4Var != null) {
            dg4Var.getInteger(3);
        }
        if (!a3.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt("reporttype", 2);
            bundle.putByteArray("reportdata", dg4Var != null ? dg4Var.toByteArray() : null);
            d0.d(z9.f182649a, bundle, j2.class, new n1(p1Var));
            return;
        }
        if (dg4Var != null) {
            f93.d dVar = f93.d.f227531a;
            dVar.f(dg4Var);
            dVar.g(dg4Var.getInteger(3), (cg4) dg4Var.getCustom(8));
        }
    }
}
