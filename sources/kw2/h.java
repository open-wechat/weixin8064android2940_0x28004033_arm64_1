package kw2;

import bv4.n0;
import com.tencent.mm.pluginsdk.ui.t1;
import dw2.y;
import hw2.x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class h implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f294373a;

    public h(i iVar) {
        this.f294373a = iVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        synchronized (this.f294373a.f294375b.f294378d) {
            Iterator it = ((ArrayList) this.f294373a.f294375b.f294378d).iterator();
            while (it.hasNext()) {
                t1 t1Var = (t1) ((WeakReference) it.next()).get();
                if (t1Var != null) {
                    if (((x) ((y) n0.c(y.class))).ga((String) this.f294373a.f294375b.b(t1Var.f180886m).first).field_avatarURL.equals(((e) aVar.f356742a).f294370d)) {
                        t1Var.U(t1Var.f180886m);
                    }
                } else {
                    it.remove();
                }
            }
        }
    }
}
