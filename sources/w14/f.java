package w14;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import v14.a0;
import v14.d0;
import v14.e0;
import wq4.b20;
import wq4.h26;
import wq4.i26;
import wq4.nh5;

/* loaded from: classes4.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f388429d;

    /* renamed from: e */
    public final /* synthetic */ b20 f388430e;

    /* renamed from: f */
    public final /* synthetic */ k f388431f;

    public f(m mVar, b20 b20Var, k kVar) {
        this.f388429d = mVar;
        this.f388430e = b20Var;
        this.f388431f = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        Iterator it;
        com.tencent.mm.protobuf.g gVar;
        b20 item = this.f388430e;
        kotlin.jvm.internal.o.f(item, "$item");
        this.f388429d.getClass();
        k h16 = this.f388431f;
        kotlin.jvm.internal.o.g(h16, "h");
        try {
            h26 h26Var = new h26();
            nh5 nh5Var = item.f395257e;
            com.tencent.mm.protobuf.f from = h26Var.parseFrom((nh5Var == null || (gVar = nh5Var.f405660f) == null) ? null : gVar.g());
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StorySyncMsg");
            h26 h26Var2 = (h26) from;
            i26 i26Var = h26Var2.f400489f;
            String str = i26Var.f401289e;
            int i16 = i26Var.f401295n;
            long j16 = h26Var2.f400487d;
            d0 d0Var = e0.f377849a;
            kotlin.jvm.internal.o.d(str);
            e24.j jVarE = d0Var.e(str, j16, i16, h26Var2.f400489f.f401300s, false);
            a0.f377843a.b(str, jVarE);
            StringBuilder sb6 = new StringBuilder("processStoryPost username:");
            sb6.append(h26Var2.f400489f.f401289e);
            sb6.append(" createTime:");
            sb6.append(h26Var2.f400489f.f401295n);
            sb6.append(" id:");
            sb6.append(h26Var2.f400487d);
            sb6.append(" scope:");
            sb6.append(jVarE != null ? Integer.valueOf(jVarE.G0().f403699n) : null);
            m2.j("MicroMsg.StoryCgi.NetSceneStorySync", sb6.toString(), null);
            it = m.f388448h.iterator();
        } catch (Exception unused) {
            m2.s("MicroMsg.StoryCgi.NetSceneStorySync", "StorySyncMsg parse error!", null);
            z16 = false;
        }
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        h16.sendEmptyMessage(0);
        z16 = true;
        if (z16) {
            return;
        }
        h16.sendEmptyMessage(0);
    }
}
