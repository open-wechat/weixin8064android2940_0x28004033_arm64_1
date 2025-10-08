package bd2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import c75.x;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.view.FinderLiveRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import ph5.n0;
import pp2.qa;
import v52.f4;
import v52.g4;
import yc2.h0;
import yc2.q1;

/* loaded from: classes3.dex */
public final class c implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f14463d;

    public c(q qVar) {
        this.f14463d = qVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        xd2.m mVar;
        LiveConfig liveConfig;
        xd2.m mVar2;
        LiveConfig liveConfig2;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        q qVar = this.f14463d;
        String str = qVar.f14488b;
        StringBuilder sb6 = new StringBuilder("itemclick position:");
        sb6.append(i16);
        sb6.append(", sideBarDataList.size:");
        ArrayList arrayList = qVar.f14495i;
        sb6.append(arrayList.size());
        sb6.append(", curPosition:");
        sb6.append(qVar.f14496j);
        m2.j(str, sb6.toString(), null);
        if (i16 < 0 || i16 > arrayList.size() || qVar.f14496j == i16) {
            return;
        }
        Context contextB = qVar.b();
        z zVar = z.f207384a;
        if (!(contextB instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((v) zVar.a((AppCompatActivity) contextB).a(v.class)).f14525i.f14513d = i16;
        Context contextB2 = qVar.b();
        if (!(contextB2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        u uVar = ((v) zVar.a((AppCompatActivity) contextB2).a(v.class)).f14525i;
        a aVar = (a) n0.Y(arrayList, i16);
        uVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("banner_type", "common_recmd");
        int i17 = uVar.f14510a;
        linkedHashMap.put("active_id", String.valueOf(i17));
        linkedHashMap.put("active_index", String.valueOf(i16));
        if (aVar != null) {
            xd2.m mVar3 = aVar.f14460d;
            linkedHashMap.put("liveId", ah0.v.t(mVar3.f422690d.f64540e));
            linkedHashMap.put("feedId", ah0.v.t(mVar3.f422690d.f64551s));
        }
        bv4.m mVarC = bv4.n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, q1.f434320t1, linkedHashMap, null, null, null, null, false, 124, null);
        String str2 = uVar.f14519j.f14520d;
        StringBuilder sb7 = new StringBuilder("report reportSideBarItemClick ");
        sb7.append(i17);
        sb7.append(", ");
        sb7.append(i16);
        sb7.append(", ");
        long j16 = 0;
        sb7.append(ah0.v.t((aVar == null || (mVar2 = aVar.f14460d) == null || (liveConfig2 = mVar2.f422690d) == null) ? 0L : liveConfig2.f64540e));
        sb7.append(", ");
        if (aVar != null && (mVar = aVar.f14460d) != null && (liveConfig = mVar.f422690d) != null) {
            j16 = liveConfig.f64551s;
        }
        sb7.append(ah0.v.t(j16));
        sb7.append(' ');
        m2.j(str2, sb7.toString(), null);
        int i18 = qVar.f14496j;
        qVar.f(i16);
        k kVar = qVar.f14492f;
        if (kVar != null) {
            g4 g4Var = (g4) kVar;
            m2.j("Finder.FinderLiveViewCallback", "lxltest onSelectLive fromPos:" + i18 + ", to:" + i16, null);
            xd2.n nVar = g4Var.f378488e;
            if (i16 >= 0 && i16 < nVar.f422709e.size()) {
                boolean z16 = i18 >= 0 && i18 < nVar.f422709e.size();
                FinderLiveViewCallback finderLiveViewCallback = g4Var.f378486c;
                if (!z16 || Math.abs(i18 - i16) <= 1) {
                    m2.j("Finder.FinderLiveViewCallback", "lxltest onSelectLive step3 pos:" + i16, null);
                    finderLiveViewCallback.u(i16, -1);
                } else {
                    StringBuilder sb8 = new StringBuilder("lxltest onSelectLive step1 pos:");
                    sb8.append(i16 > i18 ? i16 - 1 : i16 + 1);
                    m2.j("Finder.FinderLiveViewCallback", sb8.toString(), null);
                    finderLiveViewCallback.L = true;
                    FinderLiveRecyclerView finderLiveRecyclerView = finderLiveViewCallback.f105652q;
                    int i19 = i16 > i18 ? i16 - 1 : i16 + 1;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(i19));
                    Collections.reverse(arrayList2);
                    ie0.a.d(finderLiveRecyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$initView$3", "onSelectLive", "(II)V", "Undefined", "scrollToPosition", "(I)V");
                    finderLiveRecyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(finderLiveRecyclerView, "com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$initView$3", "onSelectLive", "(II)V", "Undefined", "scrollToPosition", "(I)V");
                    finderLiveViewCallback.f105652q.post(new f4(i16, finderLiveViewCallback));
                }
                Context context = finderLiveViewCallback.f105643e.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                q qVar2 = ((v) zVar.a((AppCompatActivity) context).a(v.class)).f14522f;
                if (qVar2 != null) {
                    qVar2.g(8);
                }
            }
        }
    }
}
