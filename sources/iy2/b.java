package iy2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import hj1.p;
import hj1.q;
import hj1.r;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.mr4;
import wq4.or4;
import wq4.pr4;
import wq4.rf5;
import wq4.rr4;

/* loaded from: classes9.dex */
public class b extends a {

    /* renamed from: p, reason: collision with root package name */
    public final p f275095p;

    /* renamed from: q, reason: collision with root package name */
    public final String f275096q;

    public b(r rVar, p pVar) {
        this.f275096q = rVar.f262110a;
        this.f275095p = pVar;
        this.f275091i = "liteappconfig_" + rVar.f262110a;
        this.f275088f = rVar.f262111b;
        this.f275089g = rVar.f262112c;
        this.f275094o = rVar.f262113d;
        this.f275090h.addAll(f.c());
        LinkedList linkedList = this.f275090h;
        mr4 mr4Var = new mr4();
        mr4Var.f405113d = "package_id";
        mr4Var.f405114e = "wechat-android";
        linkedList.add(mr4Var);
        g0 g0Var = g0.INSTANCE;
        g0Var.c(24470, this.f275091i, rVar.f262110a, Integer.valueOf(this.f275094o), Boolean.FALSE);
        g0Var.y(1821, 2);
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        q qVar;
        m2.j("MicroMsg.Tinker.NetSceneCheckLiteAppUpdate", "errType:%d errCode:%d errMsg:%s ", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            or4 or4Var = (or4) ((o) v0Var).f66621b.f66604a;
            rr4 rr4Var = or4Var.f406751d;
            m2.j("MicroMsg.Tinker.NetSceneCheckLiteAppUpdate", "node is no empty. try to process", null);
            qVar = new q();
            if (rr4Var != null) {
                rf5 rf5Var = rr4Var.f409240i;
                if (rf5Var != null) {
                    qVar.f262092e = rf5Var.f409024d;
                    qVar.f262091d = rf5Var.f409026f;
                    qVar.f262095h = rf5Var.f409031n;
                }
                qVar.f262089b = Integer.valueOf(rr4Var.f409236e);
                qVar.f262090c = Integer.valueOf(rr4Var.f409238g);
                qVar.f262093f = rr4Var.f409235d;
                qVar.f262088a = this.f275096q;
                LinkedList linkedList = rr4Var.f409242n;
                if (linkedList != null) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        pr4 pr4Var = (pr4) it.next();
                        if ("signature_key".equals(pr4Var.f407586d)) {
                            qVar.f262094g = pr4Var.f407587e;
                        }
                    }
                }
            }
            int i19 = or4Var.f406756i;
            qVar.f262096i = i19;
            m2.j("MicroMsg.Tinker.NetSceneCheckLiteAppUpdate", "process end, TinkerNode: {appId: %s, errorCode: %d, fileMd5: %s, fileSize: %d, cdnUrl: %s, patchId: %s}", qVar.f262088a, Integer.valueOf(i19), qVar.f262092e, Integer.valueOf(qVar.f262095h), qVar.f262091d, qVar.f262093f);
        } else {
            m2.j("MicroMsg.Tinker.NetSceneCheckLiteAppUpdate", "check tinker update failed.", null);
            qVar = new q();
            qVar.f262096i = -1;
        }
        this.f275095p.a(qVar);
        this.f275087e.onSceneEnd(i17, i18, str, this);
    }
}
