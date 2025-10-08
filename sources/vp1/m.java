package vp1;

import aw0.b3;
import bv4.n0;
import com.tencent.mm.plugin.component.editor.m1;
import com.tencent.mm.pluginsdk.model.p2;
import com.tencent.mm.sdk.platformtools.m2;
import gb0.i1;
import hb0.v0;

/* loaded from: classes10.dex */
public final class m extends p2 {

    /* renamed from: y, reason: collision with root package name */
    public qp1.i f385329y;

    /* renamed from: z, reason: collision with root package name */
    public o f385330z;

    public m(l lVar) {
    }

    @Override // com.tencent.mm.pluginsdk.model.p2, com.tencent.mm.sdk.platformtools.k6
    public boolean a() throws Throwable {
        boolean z16;
        synchronized (n.f385332s) {
            z16 = !n.f385331r.containsKey(this.f179100d);
        }
        if (!z16) {
            v0 v0Var = (v0) n0.c(v0.class);
            String str = this.f179100d;
            ((i1) v0Var).getClass();
            z16 = b3.g(str) == null;
        }
        if (z16) {
            m2.s("MicroMsg.EditorVideoCompress", "remuxing job has been removed, filename %s", this.f179100d);
            return true;
        }
        c();
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.model.p2, com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        synchronized (n.f385332s) {
            n.f385331r.remove(this.f179100d);
        }
        o oVar = this.f385330z;
        if (oVar == null) {
            return false;
        }
        ((m1) oVar).a(this.f179102f, this.f385329y);
        return false;
    }
}
