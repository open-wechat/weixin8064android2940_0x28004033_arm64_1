package gc5;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import v80.l2;

/* loaded from: classes13.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f237393d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(v vVar) {
        super(0);
        this.f237393d = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("doInitQBar inited: ");
        v vVar = this.f237393d;
        sb6.append(vVar.f237442c);
        m2.j("MicroMsg.AffScanDecodeQueue", sb6.toString(), null);
        if (!vVar.f237442c) {
            lc5.e eVar = vVar.f237449j;
            if (eVar != null) {
                eVar.a(com.tencent.wechat.aff.iam_scan.q.InitFromNative);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            l2 l2Var = (l2) ((w80.m2) bv4.n0.c(w80.m2.class));
            l2Var.getClass();
            xm3.r rVar = new xm3.r(0);
            rVar.f425371b = l2Var.aa(0, false);
            rVar.f425373d = 6;
            List list = c0.f237296b;
            rVar.f425375f = list;
            List list2 = c0.f237297c;
            rVar.f425376g = list2;
            b0 b0Var = vVar.f237441b;
            rVar.f425372c = b0Var.f237284a;
            rVar.f425373d = b0Var.f237285b;
            rVar.f425375f = list;
            rVar.f425376g = list2;
            int[] readers = b0Var.f237286c;
            kotlin.jvm.internal.o.f(readers, "readers");
            if (!(readers.length == 0)) {
                rVar.f425374e = vVar.f237441b.f237286c;
            } else {
                rVar.f425374e = new int[]{0};
            }
            com.tencent.wechat.aff.iam_scan.w.f202924b.b(lc5.f.a(rVar), new j(jCurrentTimeMillis, vVar));
        }
        return oh5.f0.f319900a;
    }
}
