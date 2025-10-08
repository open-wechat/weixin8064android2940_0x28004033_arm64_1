package ub0;

import androidx.lifecycle.j0;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import dz0.x7;
import oh5.f0;
import pp2.f5;
import pp2.w8;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q f371785d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar) {
        super(0);
        this.f371785d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        f0 f0Var2;
        q qVar = this.f371785d;
        qVar.getClass();
        ((w6) ((f5) n0.c(f5.class))).ke().L0().add(new m(qVar));
        n nVar = new n(qVar);
        x7 x7Var = (x7) ((w8) n0.c(w8.class));
        j0 j0VarAa = x7Var.aa("Search.Entrance");
        f0 f0Var3 = f0.f319900a;
        if (j0VarAa != null) {
            j0VarAa.observeForever(nVar);
            f0Var = f0Var3;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.WebSearchCommonSyncRedDotFSC", "onObserveRedDotPathDB, failed: path(WebSearch_Entrance) not found", null);
        }
        j0 j0VarAa2 = x7Var.aa("Search.MentionEntrance");
        if (j0VarAa2 != null) {
            j0VarAa2.observeForever(nVar);
            f0Var2 = f0Var3;
        } else {
            f0Var2 = null;
        }
        if (f0Var2 == null) {
            m2.e("MicroMsg.WebSearchCommonSyncRedDotFSC", "onObserveRedDotPathDB, failed: path(WebSearch_Mention_Entrance) not found", null);
        }
        return f0Var3;
    }
}
