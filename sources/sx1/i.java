package sx1;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.o;
import ux1.c0;
import ux1.s;
import wx1.n;

/* loaded from: classes14.dex */
public final class i implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f359486a;

    public i(j jVar) {
        this.f359486a = jVar;
    }

    @Override // ux1.s
    public void a(String str, c0 c0Var) {
        n nVar = this.f359486a.f359487a;
    }

    @Override // ux1.s
    public void b(String str, c0 c0Var) {
        n nVar = this.f359486a.f359487a;
        if (nVar != null) {
            m2.j("HABBYGE-MALI.WaterfallsFlowStatistics", "computeOnRefreshEnd...", null);
            List list = c0Var != null ? c0Var.f376703a : null;
            HashMap map = nVar.f417949q;
            if (list != null) {
                List list2 = c0Var.f376703a;
                o.d(list2);
                if (!list2.isEmpty()) {
                    nVar.e(map);
                    nVar.f(map, System.currentTimeMillis());
                    return;
                }
            }
            m2.j("HABBYGE-MALI.WaterfallsFlowStatistics", "computeOnRefreshEnd, no refresh feed !!!", null);
            nVar.f417933a.putAll(map);
            map.clear();
            List list3 = ux1.o.f376782y;
            List list4 = ux1.o.B;
            ((ArrayList) list3).addAll(list4);
            List list5 = ux1.o.f376783z;
            List list6 = ux1.o.C;
            ((ArrayList) list5).addAll(list6);
            List list7 = ux1.o.A;
            List list8 = ux1.o.D;
            ((ArrayList) list7).addAll(list8);
            ((ArrayList) list4).clear();
            ((ArrayList) list6).clear();
            ((ArrayList) list8).clear();
            nVar.f417938f = nVar.f417951s;
            nVar.f417936d = nVar.f417950r;
        }
    }

    @Override // ux1.s
    public void c() {
        n nVar = this.f359486a.f359487a;
        if (nVar != null) {
            m2.j("HABBYGE-MALI.WaterfallsFlowStatistics", "computeOnRefreshBegin...", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            nVar.f417951s = nVar.f417938f;
            nVar.f417950r = nVar.f417936d;
            nVar.f417936d = jCurrentTimeMillis;
            nVar.f417938f = 3;
            HashMap map = nVar.f417949q;
            HashMap map2 = nVar.f417933a;
            map.putAll(map2);
            map2.clear();
            ux1.i iVar = ux1.o.f376758a;
            ArrayList arrayList = (ArrayList) ux1.o.B;
            arrayList.clear();
            List list = ux1.o.f376782y;
            arrayList.addAll(list);
            ArrayList arrayList2 = (ArrayList) ux1.o.C;
            arrayList2.clear();
            List list2 = ux1.o.f376783z;
            arrayList2.addAll(list2);
            ArrayList arrayList3 = (ArrayList) ux1.o.D;
            arrayList3.clear();
            List list3 = ux1.o.A;
            arrayList3.addAll(list3);
            m2.j("HABBYGE-MALI.HellFinderConfig", "resetFeedIdCache...", null);
            ((ArrayList) list).clear();
            ((ArrayList) list2).clear();
            ((ArrayList) list3).clear();
        }
    }

    @Override // ux1.s
    public void d() {
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    @Override // ux1.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(androidx.recyclerview.widget.RecyclerView r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sx1.i.e(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    @Override // ux1.s
    public void f(RecyclerView recyclerView, int i16) {
        o.g(recyclerView, "recyclerView");
    }
}
