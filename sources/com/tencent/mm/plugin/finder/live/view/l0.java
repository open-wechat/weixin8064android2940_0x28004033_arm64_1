package com.tencent.mm.plugin.finder.live.view;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import wq4.o22;
import wq4.w74;

/* loaded from: classes9.dex */
public final class l0 extends c75.i {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f110080a;

    public l0(FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView) {
        this.f110080a = finderLiveAfterPluginRecommendLiveView;
    }

    @Override // c75.i
    public void a(Set recordsSet) {
        String sessionBuffer;
        int iIntValue;
        Object tag;
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAfterPluginRecommendLiveView", "onExposeTimeRecorded: size = " + recordsSet.size(), null);
        FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.f110080a;
        finderLiveAfterPluginRecommendLiveView.getClass();
        LinkedList linkedList = new LinkedList();
        Iterator it = recordsSet.iterator();
        while (it.hasNext()) {
            c75.e eVar = (c75.e) it.next();
            w74 w74Var = new w74();
            o22 o22Var = (o22) eVar.f20333a;
            FinderObject finderObject = (FinderObject) o22Var.getCustom(2);
            w74Var.set(0, Long.valueOf(finderObject != null ? finderObject.getId() : 0L));
            w74Var.set(5, Integer.valueOf((int) eVar.f20336d));
            w74Var.set(6, Integer.valueOf(eVar.f20337e));
            FinderObject finderObject2 = (FinderObject) o22Var.getCustom(2);
            if (finderObject2 == null || (sessionBuffer = finderObject2.getSessionBuffer()) == null) {
                sessionBuffer = "";
            }
            w74Var.set(4, sessionBuffer);
            if (finderLiveAfterPluginRecommendLiveView.f109395t != null) {
                View view = eVar.f20338f;
                if (view == null || (tag = view.getTag(R.id.k62)) == null) {
                    Integer num = 0;
                    iIntValue = num.intValue();
                } else {
                    long jLongValue = tag instanceof Long ? ((Number) tag).longValue() : 0L;
                    iIntValue = Integer.valueOf(jLongValue != 0 ? (int) (SystemClock.elapsedRealtime() - jLongValue) : 0).intValue();
                }
                w74Var.set(7, Integer.valueOf(iIntValue));
                View view2 = eVar.f20338f;
                if (view2 != null) {
                    view2.setTag(R.id.k62, 0L);
                }
            }
            w74Var.set(8, Boolean.FALSE);
            linkedList.add(w74Var);
            w74Var.set(9, Long.valueOf(eVar.f20334b));
            w74Var.set(13, Long.valueOf(eVar.f20334b));
            w74Var.set(12, Integer.valueOf(w74Var.getInteger(5)));
            StringBuilder sb6 = new StringBuilder("onExposeTimeRecorded pos:");
            sb6.append(eVar.f20337e);
            sb6.append(" start_effective_expose_time_ms: ");
            sb6.append(eVar.f20334b);
            sb6.append(" feedId: ");
            FinderObject finderObject3 = (FinderObject) o22Var.getCustom(2);
            sb6.append(ah0.v.t(finderObject3 != null ? finderObject3.getId() : 0L));
            sb6.append(" auto_play_time_ms:");
            sb6.append(w74Var.getInteger(7));
            sb6.append("expose_time_ms:");
            sb6.append(eVar.f20336d);
            sb6.append(" nick:");
            FinderObject finderObject4 = (FinderObject) o22Var.getCustom(2);
            sb6.append(finderObject4 != null ? finderObject4.getNickname() : null);
            sb6.append(" effective_expose_time_ms:");
            sb6.append(w74Var.getInteger(12));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAfterPluginRecommendLiveView", sb6.toString(), null);
        }
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        sf2.c3.f355288d.d(linkedList);
    }
}
