package jq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class m implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ o f281966a;

    public m(o oVar) {
        this.f281966a = oVar;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) {
        f task = (f) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        m2.j("MicroMsg.EmojiPackSyncManager", "onLoaderFin: " + task.f281923f + ", " + status, null);
        o oVar = this.f281966a;
        int i16 = oVar.f281973c + 1;
        oVar.f281973c = i16;
        if (i16 >= oVar.f281972b) {
            m2.j("MicroMsg.EmojiPackSyncManager", "onDesignerEnd: ", null);
            int iI1 = (int) x8.i1();
            bq.v vVar = bq.v.f17352a;
            vVar.a(false);
            vVar.c().putInt("designer_sync_time", iI1);
            o oVar2 = o.f281970e;
            if (oVar2 != null) {
                pj0.o oVar3 = oVar2.f281971a;
                oVar3.getClass();
                ah0.v.V(new pj0.i(oVar3));
                m callback = oVar2.f281974d;
                kotlin.jvm.internal.o.g(callback, "callback");
                ah0.v.V(new pj0.n(oVar3, callback));
            }
            o.f281970e = null;
        }
    }
}
