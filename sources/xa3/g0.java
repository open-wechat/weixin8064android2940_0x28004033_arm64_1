package xa3;

import com.tencent.mm.autogen.events.FinderPostStatusEvent;
import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.uc;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import wq4.um2;
import xa3.g0;

/* loaded from: classes10.dex */
public final class g0 {

    /* renamed from: c */
    public static int f421915c;

    /* renamed from: d */
    public static int f421916d;

    /* renamed from: a */
    public static final g0 f421913a = new g0();

    /* renamed from: b */
    public static MvCreateActionStruct f421914b = new MvCreateActionStruct();

    /* renamed from: e */
    public static final Map f421917e = new LinkedHashMap();

    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<FinderPostStatusEvent>(b0Var) { // from class: com.tencent.mm.plugin.mv.model.MvCreateReportHelper$finderPostFinishListener$1
            {
                this.__eventId = 1254966226;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MvCreateActionStruct mvCreateActionStruct;
                String string;
                FinderPostStatusEvent event = (FinderPostStatusEvent) iEvent;
                o.g(event, "event");
                uc ucVar = event.f51661g;
                if (ucVar != null && ucVar.f214235b && (mvCreateActionStruct = (MvCreateActionStruct) g0.f421917e.remove(Long.valueOf(ucVar.f214234a))) != null) {
                    um2 um2Var = ucVar.f214236c;
                    if (um2Var == null || (string = um2Var.getString(0)) == null) {
                        string = "";
                    }
                    mvCreateActionStruct.f56578n = mvCreateActionStruct.b("MvObjectId", string, true);
                    mvCreateActionStruct.k();
                    mvCreateActionStruct.o();
                }
                return false;
            }
        }.alive();
    }

    public final void a(int i16, int i17) {
        MvCreateActionStruct mvCreateActionStructC = c();
        mvCreateActionStructC.f56575k = 6L;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('#');
        sb6.append(i17);
        mvCreateActionStructC.E = mvCreateActionStructC.b("MaterialCount", sb6.toString(), true);
        mvCreateActionStructC.k();
        mvCreateActionStructC.o();
    }

    public final void b(int i16, q data) {
        kotlin.jvm.internal.o.g(data, "data");
        MvCreateActionStruct mvCreateActionStructC = c();
        mvCreateActionStructC.f56582r = mvCreateActionStructC.b("FeedId", data.a(), true);
        mvCreateActionStructC.f56583s = mvCreateActionStructC.b("FinderUin", data.b(), true);
        int i17 = f421915c;
        if (i17 != 1 && i17 != 2) {
            mvCreateActionStructC.f56586v = f421916d;
        }
        mvCreateActionStructC.f56588x = i16;
        mvCreateActionStructC.f56589y = i17;
        mvCreateActionStructC.A = data.d();
        mvCreateActionStructC.f56575k = 2L;
        mvCreateActionStructC.H = 1;
        mvCreateActionStructC.k();
        mvCreateActionStructC.o();
    }

    public final MvCreateActionStruct c() {
        return new MvCreateActionStruct(f421914b.m());
    }
}
