package wx4;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.n0;
import vt.i0;
import wt.e0;
import zh1.b0;

/* loaded from: classes3.dex */
public final class r implements b0 {

    /* renamed from: d */
    public static final r f418064d = new r();

    /* renamed from: e */
    public static final LinkedList f418065e = new LinkedList();

    /* renamed from: f */
    public static boolean f418066f;

    @Override // zh1.b0
    public void D(List ballInfoList, BallInfo ballInfo) {
        kotlin.jvm.internal.o.g(ballInfoList, "ballInfoList");
        HashSet hashSetO0 = n0.O0(ballInfoList);
        Iterator it = f418065e.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            q qVar = (q) next;
            if (!hashSetO0.contains(qVar.f418062b)) {
                m2.j("MicroMsg.ImageFloatBallMgr", "remove msgId=" + qVar.f418061a + ", talker=" + qVar.f418063c, null);
                it.remove();
            }
        }
        a();
    }

    public final void a() {
        if (f418065e.isEmpty()) {
            ((i0) ((e0) bv4.n0.c(e0.class))).da().A0(this);
            f418066f = false;
        }
    }

    public final void b(long j16, String str) {
        Iterator it = f418065e.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            q qVar = (q) next;
            if (qVar.f418061a == j16 && kotlin.jvm.internal.o.b(qVar.f418063c, str)) {
                m2.j("MicroMsg.ImageFloatBallMgr", "deleteImageFloatBall msgId: " + j16 + ", talker: " + str, null);
                ((i0) ((e0) bv4.n0.c(e0.class))).da().P(qVar.f418062b);
                it.remove();
                a();
                return;
            }
        }
        a();
    }
}
