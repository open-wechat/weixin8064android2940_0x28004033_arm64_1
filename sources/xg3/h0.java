package xg3;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug3.l f423450d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f423451e;

    public h0(k0 k0Var, ug3.l lVar) {
        this.f423451e = k0Var;
        this.f423450d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k0 k0Var = this.f423451e;
        j0 j0Var = new j0(k0Var, null);
        Map map = k0Var.f423477e;
        ug3.l lVar = this.f423450d;
        ((HashMap) map).put(Long.valueOf(lVar.f372894a), lVar);
        ((HashMap) k0Var.f423478f).put(Long.valueOf(lVar.f372894a), j0Var);
        if (lVar.f372900g.c()) {
            j0Var.f423468e = lVar;
            j0Var.execute(lVar);
        }
    }
}
