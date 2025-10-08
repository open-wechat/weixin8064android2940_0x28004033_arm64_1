package ks2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.fts.t;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import ks2.e;
import nt0.kc;
import rg0.j1;
import ug0.g;
import ug0.o;
import us4.b;
import wq4.b24;
import wq4.c24;

/* loaded from: classes6.dex */
public final class e extends g {

    /* renamed from: f */
    public long f293964f;

    /* renamed from: g */
    public long f293965g;

    /* renamed from: h */
    public i f293966h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        t tVar = ((d0) n0.c(d0.class)).f129183d;
        if (tVar != null) {
            tVar.b(-86016, new a(this));
        }
        final o oVar = this.f372752d;
        new IListener<UpdateSearchIndexAtOnceEvent>(oVar) { // from class: com.tencent.mm.plugin.fts.plc.FTSQueryClickRecallFSC$onAccountInit$1
            {
                this.__eventId = -981145195;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                UpdateSearchIndexAtOnceEvent event = (UpdateSearchIndexAtOnceEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("checkRecallRequest timeInterval:");
                e eVar = this.f129547d;
                sb6.append(eVar.f293965g);
                m2.j("MicroMsg.FTSQueryClickRecallPLC", sb6.toString(), null);
                String str = j1.b().j() + "_recall_last_request_time";
                long jC = kc.c();
                long j16 = eVar.f293965g;
                if (!new b("MicroMsg.FTSQueryClickRecallPLC", jC, r4.G().p(str, 0L), j16 < 600000 ? 600000L : j16).b()) {
                    return false;
                }
                r4.G().y(str, jC);
                i iVar = eVar.f293966h;
                if (iVar != null) {
                    iVar.e();
                }
                b24 b24Var = new b24();
                l lVar = new l();
                lVar.f66577d = 4534;
                lVar.f66576c = "/cgi-bin/mmsearch-bin/localsearchdict";
                lVar.f66574a = b24Var;
                lVar.f66575b = new c24();
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                i iVar2 = new i();
                iVar2.k(oVarA);
                eVar.f293966h = iVar2;
                ma5.g gVarJ = iVar2.j();
                if (gVarJ == null) {
                    return false;
                }
                gVarJ.i(new ks2.b(eVar));
                return false;
            }
        }.alive();
    }

    @Override // ug0.g
    public void G3() {
        i iVar = this.f293966h;
        if (iVar != null) {
            iVar.e();
        }
    }
}
