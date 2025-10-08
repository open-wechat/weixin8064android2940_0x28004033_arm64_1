package w14;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import wq4.b20;
import wq4.h26;
import wq4.i26;
import wq4.nh5;

/* loaded from: classes4.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f388435d;

    /* renamed from: e */
    public final /* synthetic */ b20 f388436e;

    /* renamed from: f */
    public final /* synthetic */ k f388437f;

    public h(m mVar, b20 b20Var, k kVar) {
        this.f388435d = mVar;
        this.f388436e = b20Var;
        this.f388437f = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        Iterator it;
        com.tencent.mm.protobuf.g gVar;
        b20 item = this.f388436e;
        kotlin.jvm.internal.o.f(item, "$item");
        this.f388435d.getClass();
        k h16 = this.f388437f;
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
            m2.j("MicroMsg.StoryCgi.NetSceneStorySync", "processStoryComment username:" + str + " createTime:" + i16 + " id:" + j16 + " ulonglong " + v.t(j16), null);
            x14.l.f419421d.b(h26Var2);
            it = m.f388448h.iterator();
        } catch (Exception e16) {
            m2.s("MicroMsg.StoryCgi.NetSceneStorySync", "StorySyncMsg parse error: " + e16.getMessage(), null);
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
