package gn2;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.view.FinderVideoBanner;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import j42.a1;
import java.util.ArrayList;
import java.util.Collections;
import lq1.v;
import org.json.JSONException;
import ph5.c1;
import wq4.al2;
import yh0.a0;

/* loaded from: classes2.dex */
public final class h implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f254680d;

    public h(m mVar) {
        this.f254680d = mVar;
    }

    @Override // yh0.a0
    public void H(boolean z16, float f16, float f17, float f18, String str) {
        String sessionBuffer;
        if (z16) {
            String str2 = "";
            if (str == null) {
                str = "";
            }
            m mVar = this.f254680d;
            mVar.getClass();
            v vVar = (v) n0.c(v.class);
            oh5.l[] lVarArr = new oh5.l[9];
            FeedData feedData = mVar.f254690f;
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(feedData != null ? feedData.getFeedId() : 0L));
            al2 al2VarD = mVar.d();
            lVarArr[1] = new oh5.l("finder_context_id", al2VarD != null ? al2VarD.getString(1) : null);
            al2 al2VarD2 = mVar.d();
            lVarArr[2] = new oh5.l("finder_tab_context_id", al2VarD2 != null ? al2VarD2.getString(2) : null);
            al2 al2VarD3 = mVar.d();
            lVarArr[3] = new oh5.l("comment_scene", al2VarD3 != null ? Integer.valueOf(al2VarD3.getInteger(5)) : null);
            FeedData feedData2 = mVar.f254690f;
            if (feedData2 != null && (sessionBuffer = feedData2.getSessionBuffer()) != null) {
                str2 = sessionBuffer;
            }
            lVarArr[4] = new oh5.l("session_buffer", str2);
            lVarArr[5] = new oh5.l("before_multiple", Float.valueOf(f16));
            lVarArr[6] = new oh5.l("after_multiple", Float.valueOf(f17));
            lVarArr[7] = new oh5.l("after_auto_multiple", Float.valueOf(f18));
            lVarArr[8] = new oh5.l("finder_2finger_sid", str);
            ((kq1.a) vVar).Qb("finder_2finger_operation", null, c1.j(lVarArr), 1, true);
        }
    }

    @Override // yh0.a0
    public void P() throws JSONException {
        SwipeBackLayout swipeBackLayout;
        m mVar = this.f254680d;
        o oVar = mVar.f254686b;
        if (!(oVar != null ? oVar.f254705f : false) || mVar.f254687c) {
            return;
        }
        mVar.f254687c = true;
        View view = (View) ((oh5.n) mVar.f254693i).getValue();
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "onZoomIn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/scaleclean/FinderVideoScaleCleanHelper", "onZoomIn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setOnClickListener(new i(mVar));
        }
        mVar.a(true, false);
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE = mVar.e();
        if (finderFeedBubbleTipsLayoutE != null) {
            a1.v(finderFeedBubbleTipsLayoutE);
        }
        Context context = mVar.f254685a.getContext();
        MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
        if (mMFinderUI == null || (swipeBackLayout = mMFinderUI.getSwipeBackLayout()) == null) {
            return;
        }
        swipeBackLayout.setEnableGesture(false);
    }

    @Override // yh0.a0
    public void d0(MotionEvent motionEvent, int i16, boolean z16) {
        m mVar = this.f254680d;
        mVar.i();
        mVar.h(i16, z16);
    }

    @Override // yh0.a0
    public void e0(boolean z16) {
        FinderMediaLayout finderMediaLayout;
        FinderVideoBanner videoBanner = null;
        m2.j("FinderVideoScaleCleanUIC", "notifyClipChildren clip: " + z16, null);
        m mVar = this.f254680d;
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE = mVar.e();
        ViewGroup viewGroup = finderFeedBubbleTipsLayoutE != null ? (ViewGroup) finderFeedBubbleTipsLayoutE.findViewById(R.id.jdk) : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(z16);
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE2 = mVar.e();
        FinderMediaLayout finderMediaLayout2 = finderFeedBubbleTipsLayoutE2 != null ? (FinderMediaLayout) finderFeedBubbleTipsLayoutE2.findViewById(R.id.fs6) : null;
        if (finderMediaLayout2 != null) {
            finderMediaLayout2.setClipChildren(z16);
        }
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE3 = mVar.e();
        if (finderFeedBubbleTipsLayoutE3 != null && (finderMediaLayout = (FinderMediaLayout) finderFeedBubbleTipsLayoutE3.findViewById(R.id.fs6)) != null) {
            videoBanner = finderMediaLayout.getVideoBanner();
        }
        if (videoBanner == null) {
            return;
        }
        videoBanner.setClipChildren(z16);
    }
}
