package dl2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.w2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.Collections;
import pp2.f5;
import pp2.xa;
import rg0.j1;
import wq4.u92;

/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a */
    public static final l f214847a = new l();

    public static final void e(BaseFinderFeed baseFinderFeed, xa xaVar) {
        ((f5) n0.c(f5.class)).getClass();
        k32.z.f286074e.u(baseFinderFeed.getFeedObject().getId(), baseFinderFeed.getFeedObject().getFeedObject(), baseFinderFeed.getFeedObject().getObjectNonceId(), true, xaVar);
    }

    public final void a(Context context, BaseFinderFeed feed, xa xaVar) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        w2 w2Var = new w2(context);
        m2.j("Finder.FinderCommentLogic", "anchorModifyFeedComment feed:" + System.identityHashCode(feed) + " FinderItem:" + System.identityHashCode(feed.getFeedObject()) + " FinderObject:" + System.identityHashCode(feed.getFeedObject().getFeedObject()) + ",id:" + ah0.v.t(feed.getItemId()) + ",commentClose=" + feed.getFeedObject().getFeedObject().getCommentClose() + ",isClose=" + feed.getFeedObject().isCommentClose() + ",funcFlag:" + feed.getFeedObject().getFeedObject().getFunc_flag() + ",isChoose:" + feed.getFeedObject().isChosenComment(), null);
        w2Var.a();
        w2Var.f(R.layout.e30);
        TextView textView = (TextView) w2Var.f125216f.findViewById(R.id.obc);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        View viewFindViewById = w2Var.f125216f.findViewById(R.id.lcp);
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.tq4);
        View viewFindViewById3 = w2Var.f125216f.findViewById(R.id.tu9);
        View viewFindViewById4 = viewFindViewById3.findViewById(R.id.ttw);
        View viewFindViewById5 = w2Var.f125216f.findViewById(R.id.q3w);
        View viewFindViewById6 = viewFindViewById5.findViewById(R.id.sle);
        viewFindViewById.setOnClickListener(new b(feed, viewFindViewById2, viewFindViewById4, viewFindViewById6, w2Var, context));
        viewFindViewById3.setOnClickListener(new d(feed, viewFindViewById2, viewFindViewById4, viewFindViewById6, w2Var, context));
        viewFindViewById5.setOnClickListener(new f(feed, viewFindViewById2, viewFindViewById4, viewFindViewById6, w2Var, context));
        if (feed.getFeedObject().isCommentClose()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById6, arrayList.toArray(), "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic", "anchorModifyFeedComment", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/plugin/findersdk/api/IModifyUserResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic", "anchorModifyFeedComment", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/plugin/findersdk/api/IModifyUserResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (feed.getFeedObject().isChosenComment()) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic", "anchorModifyFeedComment", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/plugin/findersdk/api/IModifyUserResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic", "anchorModifyFeedComment", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/plugin/findersdk/api/IModifyUserResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic", "anchorModifyFeedComment", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/plugin/findersdk/api/IModifyUserResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic", "anchorModifyFeedComment", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/plugin/findersdk/api/IModifyUserResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        w2Var.i();
    }

    public final void b(Context context, BaseFinderFeed feed, boolean z16, xa xaVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        if (z16) {
            ((f5) n0.c(f5.class)).getClass();
            k32.z.f286074e.t(feed.getFeedObject().getId(), feed.getFeedObject().getFeedObject(), feed.getFeedObject().getObjectNonceId(), u92.OpenComment, xaVar);
            return;
        }
        i1 i1Var = new i1(context, 1, true);
        i1Var.Q1 = true;
        View viewInflate = ad.b(context).inflate(R.layout.ag3, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.ob5)).setText(context.getResources().getString(R.string.cnw));
        i1Var.r(viewInflate, false);
        i1Var.f198461i = new g(context);
        i1Var.f198469q = new h(feed, xaVar);
        i1Var.u();
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.storage.ld0 c(long r19, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.Long r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, int r30, long r31, boolean r33, com.tencent.mm.protocal.protobuf.FinderCommentInfo r34, wq4.al2 r35, int r36, java.util.List r37, java.util.LinkedList r38, int r39, wq4.z20 r40) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.l.c(long, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, long, boolean, com.tencent.mm.protocal.protobuf.FinderCommentInfo, wq4.al2, int, java.util.List, java.util.LinkedList, int, wq4.z20):com.tencent.mm.plugin.finder.storage.ld0");
    }

    public final void d(Context context, BaseFinderFeed feed, boolean z16, xa xaVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        if (!z16) {
            ((f5) n0.c(f5.class)).getClass();
            k32.z.f286074e.u(feed.getFeedObject().getId(), feed.getFeedObject().getFeedObject(), feed.getFeedObject().getObjectNonceId(), false, xaVar);
            return;
        }
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_ACCOUNT_FINDER_ANCHOR_HIDE_NOTICE_GUIDE_SHOWN_BOOLEAN_SYNC;
        Object objM = r2VarD.m(y2Var, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) objM).booleanValue()) {
            e(feed, xaVar);
            return;
        }
        j1.u().d().x(y2Var, Boolean.TRUE);
        com.tencent.mm.plugin.finder.view.c cVar = new com.tencent.mm.plugin.finder.view.c(context);
        cVar.f123898h = new i(feed, xaVar);
        cVar.u();
    }
}
