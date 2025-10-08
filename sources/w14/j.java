package w14;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import wq4.b20;
import wq4.h26;
import wq4.i26;
import wq4.nh5;

/* loaded from: classes4.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f388441d;

    /* renamed from: e */
    public final /* synthetic */ b20 f388442e;

    /* renamed from: f */
    public final /* synthetic */ k f388443f;

    public j(m mVar, b20 b20Var, k kVar) {
        this.f388441d = mVar;
        this.f388442e = b20Var;
        this.f388443f = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        Iterator it;
        com.tencent.mm.protobuf.g gVar;
        b20 item = this.f388442e;
        kotlin.jvm.internal.o.f(item, "$item");
        this.f388441d.getClass();
        k h16 = this.f388443f;
        kotlin.jvm.internal.o.g(h16, "h");
        try {
            h26 h26Var = new h26();
            nh5 nh5Var = item.f395257e;
            com.tencent.mm.protobuf.f from = h26Var.parseFrom((nh5Var == null || (gVar = nh5Var.f405660f) == null) ? null : gVar.g());
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StorySyncMsg");
            h26 h26Var2 = (h26) from;
            i26 i26Var = h26Var2.f400489f;
            m2.j("MicroMsg.StoryCgi.NetSceneStorySync", "processStoryCommentDel username:" + i26Var.f401289e + " createTime:" + i26Var.f401295n + " id:" + h26Var2.f400487d, null);
            x14.l.f419421d.d(h26Var2);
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
