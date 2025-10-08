package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFloatContainer;
import com.tencent.mm.plugin.finder.live.view.FinderLiveInterceptRelativeLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class s50 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w50 f108219d;

    /* renamed from: e */
    public final /* synthetic */ wl0 f108220e;

    /* renamed from: f */
    public final /* synthetic */ List f108221f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s50(w50 w50Var, wl0 wl0Var, List list) {
        super(0);
        this.f108219d = w50Var;
        this.f108220e = wl0Var;
        this.f108221f = list;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        w50 w50Var = this.f108219d;
        wl0 wl0Var = w50Var.f108804q;
        wl0 wl0Var2 = this.f108220e;
        if (wl0Var == wl0Var2) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "curState targetState same", null);
        } else {
            wl0 wl0Var3 = wl0.f108900d;
            if (wl0Var2 == wl0Var3) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "showStatePanel: targetState:" + wl0Var2, null);
            } else if (((zd2.d4) w50Var.P0(zd2.d4.class)).f443700p0 || wl0Var2 != wl0.f108902f) {
                StringBuilder sb6 = new StringBuilder("showStatePanel: curState:");
                sb6.append(w50Var.f108804q);
                sb6.append(" ,targetState:");
                sb6.append(wl0Var2);
                sb6.append(", contactList size:");
                List list = this.f108221f;
                sb6.append(list != null ? Integer.valueOf(list.size()) : null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", sb6.toString(), null);
                if (w50Var.f108804q == wl0Var3) {
                    w50Var.K0(0);
                    FinderLiveFloatContainer finderLiveFloatContainer = w50Var.f108805r;
                    kotlin.jvm.internal.o.f(finderLiveFloatContainer, "access$getRootView$p(...)");
                    int i16 = FinderLiveFloatContainer.f109511J;
                    finderLiveFloatContainer.g(null);
                }
                w50Var.f108804q = wl0Var2;
                wl0 wl0Var4 = wl0.f108901e;
                ViewGroup viewGroup = w50Var.f108807t;
                FinderLiveInterceptRelativeLayout finderLiveInterceptRelativeLayout = w50Var.f108809v;
                if (wl0Var2 == wl0Var4) {
                    yc2.m2 m2Var = yc2.m2.f434114q1;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "report21054 op: 58 ", null);
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(m2Var, "", -1, -1);
                    ((zd2.d4) w50Var.P0(zd2.d4.class)).f443700p0 = true;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "startMatch", null);
                    w50Var.K = list;
                    RecyclerView recyclerView = w50Var.f108810w;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin", "startMatch", "(Ljava/util/List;)V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin", "startMatch", "(Ljava/util/List;)V", "Undefined", "scrollToPosition", "(I)V");
                    w50Var.f108811x.setVisibility(0);
                    View view = w50Var.f108812y;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin", "startMatch", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin", "startMatch", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    w50Var.s1();
                    kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
                    if (w50Var.C == null) {
                        w50Var.C = new com.tencent.mm.sdk.platformtools.e4(new t50(w50Var, f0Var), true);
                    }
                    com.tencent.mm.sdk.platformtools.e4 e4Var = w50Var.C;
                    if (e4Var != null) {
                        e4Var.c(400L, 400L);
                    }
                    finderLiveInterceptRelativeLayout.setVisibility(0);
                    viewGroup.setVisibility(8);
                } else if (wl0Var2 == wl0.f108902f) {
                    yc2.m2 m2Var2 = yc2.m2.f434123x0;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "report21054 op: 54 ", null);
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(m2Var2, "", -1, -1);
                    finderLiveInterceptRelativeLayout.setVisibility(8);
                    viewGroup.setVisibility(0);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "skip showStatePanel: isInChattingMode:" + ((zd2.d4) w50Var.P0(zd2.d4.class)).f443700p0, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
