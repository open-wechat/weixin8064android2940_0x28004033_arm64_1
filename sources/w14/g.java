package w14;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.n0;
import v14.a0;
import v14.d0;
import v14.e0;
import wq4.b20;
import wq4.h26;
import wq4.i26;
import wq4.l26;
import wq4.nh5;
import wq4.o16;
import wq4.x16;

/* loaded from: classes4.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f388432d;

    /* renamed from: e */
    public final /* synthetic */ b20 f388433e;

    /* renamed from: f */
    public final /* synthetic */ k f388434f;

    public g(m mVar, b20 b20Var, k kVar) {
        this.f388432d = mVar;
        this.f388433e = b20Var;
        this.f388434f = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        Iterator it;
        LinkedList linkedList;
        x16 x16Var;
        LinkedList linkedList2;
        x16 x16Var2;
        LinkedList linkedList3;
        x16 x16Var3;
        com.tencent.mm.protobuf.g gVar;
        b20 item = this.f388433e;
        kotlin.jvm.internal.o.f(item, "$item");
        this.f388432d.getClass();
        k h16 = this.f388434f;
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
            d0Var.e(str, j16, i16, null, true);
            e24.j jVarB = d0Var.b(str);
            l26 l26VarG0 = jVarB.G0();
            o16 o16Var = l26VarG0.f403696h;
            String str2 = (o16Var == null || (linkedList3 = o16Var.f406187e) == null || (x16Var3 = (x16) n0.Y(linkedList3, 0)) == null) ? null : x16Var3.f413921h;
            o16 o16Var2 = l26VarG0.f403696h;
            String str3 = (o16Var2 == null || (linkedList2 = o16Var2.f406187e) == null || (x16Var2 = (x16) n0.Y(linkedList2, 0)) == null) ? null : x16Var2.f413919f;
            o16 o16Var3 = l26VarG0.f403696h;
            a0.f377843a.a(str, jVarB.field_storyID, jVarB.field_createTime, str2, str3, (long) (((o16Var3 == null || (linkedList = o16Var3.f406187e) == null || (x16Var = (x16) n0.Y(linkedList, 0)) == null) ? 0.0f : x16Var.f413936z) * 1000));
            m2.j("MicroMsg.StoryCgi.NetSceneStorySync", "processStoryPostDel username:" + str + " createTime:" + i16 + " id:" + j16 + " lastCreateTime:" + jVarB.field_createTime + " lastId:" + jVarB.field_storyID + "   ulonglong " + v.t(j16), null);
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
