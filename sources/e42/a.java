package e42;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.n0;
import s65.q3;
import sf2.j5;
import wq4.tb2;
import wq4.xe2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class a extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderNativeDramaTimelineFeedLoader f218447d;

    /* renamed from: e */
    public final /* synthetic */ i f218448e;

    /* renamed from: f */
    public final /* synthetic */ e f218449f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FinderNativeDramaTimelineFeedLoader finderNativeDramaTimelineFeedLoader, i iVar, e eVar) {
        super(1);
        this.f218447d = finderNativeDramaTimelineFeedLoader;
        this.f218448e = iVar;
        this.f218449f = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderItem feedObject;
        tb2 nativeDramaInfo;
        zd2 object_extend;
        xe2 xe2Var;
        tb2 tb2Var;
        j response = (j) obj;
        o.g(response, "response");
        int pullType = response.getPullType();
        FinderNativeDramaTimelineFeedLoader finderNativeDramaTimelineFeedLoader = this.f218447d;
        i iVar = this.f218448e;
        if (pullType == 1 || response.getPullType() == 0) {
            if (response.getErrCode() != 0 || finderNativeDramaTimelineFeedLoader.isEmpty()) {
                response.getErrCode();
                response.getErrMsg();
                iVar.getClass();
                View view = iVar.f218469r;
                if (view == null) {
                    o.o("loadingView");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "onRefreshError", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "onRefreshError", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = iVar.f218470s;
                if (view2 == null) {
                    o.o("retryView");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "onRefreshError", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "onRefreshError", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = iVar.f218470s;
                if (view3 == null) {
                    o.o("retryView");
                    throw null;
                }
                view3.setOnClickListener(new h(iVar));
            } else {
                View view4 = iVar.f218469r;
                if (view4 == null) {
                    o.o("loadingView");
                    throw null;
                }
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "hideLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$ViewCallback", "hideLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            List incrementList = response.getIncrementList();
            int size = incrementList != null ? incrementList.size() : 0;
            iVar.getClass();
            q3 q3Var = new q3(0);
            q3Var.f352593f = true;
            q3Var.f352595h = size;
            if (size > 0) {
                q3Var.f352594g = false;
            }
            iVar.l().Q(q3Var);
        }
        if (response.getPullType() == 0) {
            Object objX = n0.X(finderNativeDramaTimelineFeedLoader.getDataList());
            BaseFinderFeed baseFinderFeed = objX instanceof BaseFinderFeed ? (BaseFinderFeed) objX : null;
            e eVar = this.f218449f;
            if (baseFinderFeed != null) {
                long j16 = response.f218477e;
                if (j16 != 0) {
                    eVar.f218458u = j16;
                }
                if (eVar.f218457t == 0 && (object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend()) != null && (xe2Var = (xe2) object_extend.getCustom(51)) != null && (tb2Var = (tb2) xe2Var.getCustom(0)) != null) {
                    eVar.f218457t = tb2Var.getLong(0);
                    eVar.f218460w = tb2Var.getInteger(8);
                    finderNativeDramaTimelineFeedLoader.f99524h = tb2Var.getInteger(8);
                }
            }
            Iterator it = finderNativeDramaTimelineFeedLoader.getDataList().iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (((j5) it.next()).getItemId() == eVar.f218458u) {
                    break;
                }
                i16++;
            }
            Object objX2 = n0.X(finderNativeDramaTimelineFeedLoader.getDataList());
            BaseFinderFeed baseFinderFeed2 = objX2 instanceof BaseFinderFeed ? (BaseFinderFeed) objX2 : null;
            iVar.x((baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || (nativeDramaInfo = feedObject.getNativeDramaInfo()) == null) ? null : nativeDramaInfo.getString(1));
            if (i16 != -1) {
                RecyclerView recyclerView = iVar.l().getRecyclerView();
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList4.add(Integer.valueOf(i16));
                Collections.reverse(arrayList4);
                ie0.a.d(recyclerView, arrayList4.toArray(), "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$Presenter$onAttach$1", "invoke", "(Lcom/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineFeedLoader$NativeDramaTimelineStreamResponse;)V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView.Z0(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$Presenter$onAttach$1", "invoke", "(Lcom/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineFeedLoader$NativeDramaTimelineStreamResponse;)V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        if (!response.f218476d) {
            iVar.z(true);
        }
        if (!response.f218475c) {
            iVar.z(false);
        }
        return f0.f319900a;
    }
}
