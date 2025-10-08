package ps2;

import android.app.Activity;
import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.plugin.fts.ui.n2;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import java.util.LinkedList;
import java.util.List;
import wq4.nt4;
import wq4.ot4;
import wq4.t20;

/* loaded from: classes9.dex */
public final class c0 implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f330522d;

    public c0(e0 e0Var) {
        this.f330522d = e0Var;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        tc0.k kVar;
        ft4.e eVar;
        os2.a state = (os2.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        e0 e0Var = this.f330522d;
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof tc0.k) && (eVar = (kVar = (tc0.k) dVar).f233568a) != null && (eVar instanceof tc0.l)) {
            String str = kVar.f363476b;
            long j16 = kVar.f363477c;
            boolean z16 = kVar.f363478d;
            boolean z17 = ((tc0.l) eVar).f363480a;
            e0Var.getClass();
            int iA = o1.a(5);
            nt4 nt4Var = new nt4();
            e0Var.f330531e = 0L;
            e0Var.f330533g = false;
            nt4Var.f405993d = str;
            nt4Var.f405996g = String.valueOf(j16);
            nt4Var.f405995f = String.valueOf(es2.p.f223687c);
            nt4Var.f405998i = 1;
            nt4Var.f405999m = iA;
            nt4Var.f406004r = o1.a(0);
            nt4Var.f406005s = z17 ? 5 : 6;
            if (((o10.w) ((q10.r) n0.c(q10.r.class))).Ca()) {
                List list = n2.f129815a;
                if (x8.L0(list)) {
                    m2.j("MicroMsg.FTS.FTSSearchPrefixUserInfo", "SearchClickHistory isNullOrNil, haveInitClickHistory=" + n2.f129816b, null);
                }
                nt4Var.f406008v = (LinkedList) list;
                nt4Var.f406009w = n2.f129817c;
                nt4Var.f406010x = (LinkedList) n2.f129818d;
            }
            e0Var.getContext().getSharedPreferences(a3.e(), 0);
            float fB = js4.b.b(e0Var.getContext());
            LinkedList linkedList = nt4Var.f406007u;
            t20 t20Var = new t20();
            t20Var.f410410d = "fontSize";
            t20Var.f410412f = String.valueOf(fB);
            linkedList.add(t20Var);
            LinkedList linkedList2 = nt4Var.f406007u;
            t20 t20Var2 = new t20();
            t20Var2.f410410d = "screenHeight";
            t20Var2.f410411e = lk.b(e0Var.getContext(), nk.b(e0Var.getContext()).y);
            linkedList2.add(t20Var2);
            LinkedList linkedList3 = nt4Var.f406007u;
            t20 t20Var3 = new t20();
            t20Var3.f410410d = "extInfo";
            Activity context = e0Var.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            c1 c1VarA = zVar.a((AppCompatActivity) context).a(ns2.g.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            t20Var3.f410412f = ((ns2.g) c1VarA).P3();
            linkedList3.add(t20Var3);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 1076;
            lVar.f66576c = "/cgi-bin/mmsearch-bin/pardussearch";
            lVar.f66574a = nt4Var;
            lVar.f66575b = new ot4();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            iVar.k(oVarA);
            e0Var.f330534h = iVar;
            ma5.g gVarJ = iVar.j();
            if (gVarJ != null) {
                LayoutInflater.Factory activity = e0Var.getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.vending.lifecycle.ILifeCycleKeeper<*>");
                gVarJ.m((c65.b) activity);
                gVarJ.i(new d0(e0Var, j16, str, z17, z16));
            }
        }
        e0 e0Var2 = this.f330522d;
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof tc0.m)) {
            tc0.m mVar = (tc0.m) dVar2;
            com.tencent.mm.modelbase.i iVar2 = e0Var2.f330534h;
            if (iVar2 != null) {
                com.tencent.mm.protobuf.f fVar = iVar2.f66557f.f66620a.f66594a;
                if (!(fVar instanceof nt4)) {
                    fVar = null;
                }
                if (fVar != null) {
                    nt4 nt4Var2 = (nt4) fVar;
                    if (nt4Var2.f405996g.equals(String.valueOf(mVar.f363481b))) {
                        iVar2.e();
                        m2.j(e0Var2.f330530d, "[fts][sug] cancel cgi " + nt4Var2.f405993d + ' ' + nt4Var2.f405996g + ' ' + nt4Var2.f405995f, null);
                    }
                }
            }
        }
        e0 e0Var3 = this.f330522d;
        ft4.d dVar3 = state.f233567d;
        if (dVar3 == null || !(dVar3 instanceof tc0.j)) {
            return;
        }
        tc0.j jVar = (tc0.j) dVar3;
        e0Var3.f330531e = jVar.f363473b;
        e0Var3.f330532f = jVar.f363474c;
        e0Var3.f330533g = jVar.f363475d;
    }
}
