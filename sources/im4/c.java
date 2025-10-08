package im4;

import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.EcsWeShopIndexEvent;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import es2.y;
import es2.z;
import fs2.t;
import im4.a;
import im4.c;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c extends es2.b {

    /* renamed from: e */
    public y f271070e;

    /* renamed from: f */
    public i f271071f;

    /* renamed from: g */
    public IListener f271072g;

    @Override // es2.w
    public fs2.c b(t tVar) {
        b bVar = new b(this, tVar);
        y yVar = this.f271070e;
        if (yVar == null) {
            return null;
        }
        ((com.tencent.mm.plugin.fts.t) yVar).b(-65536, bVar);
        return bVar;
    }

    @Override // es2.w
    public String getName() {
        return "FTSSearchWeShopLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((d0) ((z) n0.c(z.class))).Ra()) {
            m2.j("FTS.FTSSearchWeShopLogic", "Create Fail!", null);
            return false;
        }
        m2.j("FTS.FTSSearchWeShopLogic", "Create Success!", null);
        this.f271071f = (i) ((d0) ((z) n0.c(z.class))).Ka(2048);
        com.tencent.mm.plugin.fts.t tVar = ((d0) ((z) n0.c(z.class))).f129183d;
        this.f271070e = tVar;
        if (tVar != null) {
            tVar.b(65656, new a(this));
        }
        final b0 b0Var = b0.f50648d;
        IListener<EcsWeShopIndexEvent> iListener = new IListener<EcsWeShopIndexEvent>(b0Var) { // from class: com.tencent.mm.plugin.weshop.fts.FTSSearchWeShopLogic$onCreate$1
            {
                this.__eventId = 1789290609;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                EcsWeShopIndexEvent event = (EcsWeShopIndexEvent) iEvent;
                o.g(event, "event");
                c cVar = this.f178298d;
                y yVar = cVar.f271070e;
                if (yVar == null) {
                    return true;
                }
                ((com.tencent.mm.plugin.fts.t) yVar).b(65656, new a(cVar));
                return true;
            }
        };
        this.f271072g = iListener;
        iListener.alive();
        return true;
    }

    @Override // es2.b
    public boolean i() {
        IListener iListener = this.f271072g;
        if (iListener != null) {
            iListener.dead();
        }
        this.f271070e = null;
        this.f271071f = null;
        return true;
    }
}
