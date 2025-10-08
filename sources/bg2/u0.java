package bg2;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.HashSet;
import nt0.kc;
import s65.q3;

/* loaded from: classes9.dex */
public final class u0 implements s65.q1 {

    /* renamed from: d */
    public final /* synthetic */ v0 f15633d;

    public u0(v0 v0Var) {
        this.f15633d = v0Var;
    }

    public final WxRecyclerAdapter a() {
        WxRecyclerView wxRecyclerViewE = ((q1) this.f15633d.x()).e();
        c2 adapter = wxRecyclerViewE != null ? wxRecyclerViewE.getAdapter() : null;
        if (adapter instanceof WxRecyclerAdapter) {
            return (WxRecyclerAdapter) adapter;
        }
        return null;
    }

    @Override // s65.m1
    public void onChanged() {
        v0 v0Var = this.f15633d;
        ((q1) v0Var.x()).f15612w.onChanged();
        mh2.d.f304978a.f(v0Var.f15642e, v0Var.f15648n);
        sh2.c.f356463i.a(v0Var.t()).f356471g = System.currentTimeMillis();
        sh2.d.f356473a.c("recyclerOnChange");
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        q1 q1Var = (q1) this.f15633d.x();
        WxRecyclerAdapter wxRecyclerAdapterA = a();
        q1Var.f15612w.onItemRangeChanged(i16 + (wxRecyclerAdapterA != null ? wxRecyclerAdapterA.X() : 0), i17);
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        int i18;
        p1 p1Var = ((q1) this.f15633d.x()).f15612w;
        WxRecyclerAdapter wxRecyclerAdapterA = a();
        p1Var.onItemRangeInserted(i16 + (wxRecyclerAdapterA != null ? wxRecyclerAdapterA.X() : 0), i17);
        mh2.d dVar = mh2.d.f304978a;
        v0 v0Var = this.f15633d;
        dVar.f(v0Var.f15642e, v0Var.f15648n);
        sh2.c.f356463i.a(this.f15633d.t()).f356471g = System.currentTimeMillis();
        qh2.s sVar = qh2.s.f337091a;
        int iV = this.f15633d.v();
        qh2.q qVarB = sVar.b(iV);
        if (qVarB != null) {
            qVarB.f337078g = kc.c();
            m2.j("FinderNearbyLiveLoadingReporter", "onUIShowEnd tabType: " + iV, null);
            qh2.q qVarB2 = sVar.b(iV);
            if (qVarB2 != null) {
                long j16 = qVarB2.f337073b;
                long j17 = qVarB2.f337072a;
                long j18 = j16 - j17;
                qVarB2.f337083l = j18;
                long j19 = qVarB2.f337074c - j16;
                qVarB2.f337084m = j19;
                long j26 = qVarB2.f337076e - qVarB2.f337075d;
                qVarB2.f337086o = j26;
                long j27 = qVarB2.f337078g - qVarB2.f337077f;
                qVarB2.f337085n = j27;
                if (qh2.s.f337094d) {
                    long j28 = qh2.s.f337093c;
                    qVarB2.f337087p = j28 - j17;
                    qVarB2.f337088q = j16 - j28;
                }
                qVarB2.f337083l = j18;
                qVarB2.f337084m = j19;
                qVarB2.f337086o = j26;
                qVarB2.f337085n = j27;
                StringBuilder sb6 = new StringBuilder("add to report list: pullType = ");
                sb6.append(qVarB2.f337080i);
                sb6.append(", tabType = ");
                i18 = iV;
                sb6.append(i18);
                sb6.append(", enterCost = ");
                sb6.append(qVarB2.f337083l);
                sb6.append(", cgiCost = ");
                sb6.append(qVarB2.f337084m);
                sb6.append(",dbCost = ");
                sb6.append(qVarB2.f337086o);
                sb6.append(",uiCost = ");
                sb6.append(qVarB2.f337085n);
                m2.j("FinderNearbyLiveLoadingReporter", sb6.toString(), null);
                HashSet hashSet = qh2.s.f337098h;
                synchronized (hashSet) {
                    long j29 = qVarB2.f337083l;
                    if (j29 >= 0 && j29 <= 60000 && qVarB2.f337084m >= 0 && qVarB2.f337085n >= 0 && qVarB2.f337086o >= 0) {
                        hashSet.add(qVarB2);
                    }
                }
            } else {
                i18 = iV;
            }
            if (qh2.s.f337095e) {
                qh2.s.f337098h.clear();
            }
            if (!qh2.s.f337098h.isEmpty()) {
                if (i18 == 10000) {
                    new qh2.y().j();
                } else {
                    new qh2.t().j();
                }
            }
        }
        sh2.d.f356473a.c("recyclerOnInsert");
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        q1 q1Var = (q1) this.f15633d.x();
        WxRecyclerAdapter wxRecyclerAdapterA = a();
        int iX = i16 + (wxRecyclerAdapterA != null ? wxRecyclerAdapterA.X() : 0);
        WxRecyclerAdapter wxRecyclerAdapterA2 = a();
        q1Var.f15612w.onItemRangeMoved(iX, i17 + (wxRecyclerAdapterA2 != null ? wxRecyclerAdapterA2.X() : 0), i18);
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        q1 q1Var = (q1) this.f15633d.x();
        WxRecyclerAdapter wxRecyclerAdapterA = a();
        q1Var.f15612w.onItemRangeRemoved(i16 + (wxRecyclerAdapterA != null ? wxRecyclerAdapterA.X() : 0), i17);
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        ((q1) this.f15633d.x()).f15612w.onPreFinishLoadMore(reason);
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        v0 v0Var = this.f15633d;
        ((q1) v0Var.x()).f15612w.onPreFinishLoadMoreSmooth(reason);
        ph2.b bVar = v0Var.f15652r;
        if (bVar != null) {
            bVar.a(reason.f352593f);
        }
    }

    @Override // s65.p1
    public void onPreFinishRefresh(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        ((q1) this.f15633d.x()).f15612w.onPreFinishRefresh(reason);
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        q1 q1Var = (q1) this.f15633d.x();
        WxRecyclerAdapter wxRecyclerAdapterA = a();
        q1Var.f15612w.onItemRangeChanged(i16 + (wxRecyclerAdapterA != null ? wxRecyclerAdapterA.X() : 0), i17, obj);
    }
}
