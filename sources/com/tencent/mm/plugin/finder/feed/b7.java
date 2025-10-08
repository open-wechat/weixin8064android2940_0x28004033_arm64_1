package com.tencent.mm.plugin.finder.feed;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderCommentChangeEvent;
import com.tencent.mm.autogen.events.FinderCommentErrorEvent;
import com.tencent.mm.autogen.events.FinderCommentImageResetAlphaEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderAdCommentMediaReportStruct;
import com.tencent.mm.plugin.finder.feed.ui.commentimage.FinderCommentImageFlowUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.FinderCommentAdVideoView;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;
import wq4.al2;
import wq4.c30;
import wq4.e30;
import wq4.et0;
import wq4.f30;
import wq4.ft0;
import wq4.h47;
import wq4.jt0;
import wq4.mt0;
import wq4.n92;
import wq4.nt0;
import wq4.ot0;
import wq4.pt0;
import wq4.ri2;
import wq4.yt2;
import wq4.z20;

/* loaded from: classes2.dex */
public class b7 implements CommentDrawerContract.NPresenter, c65.b, com.tencent.mm.plugin.finder.view.z4, c75.x, c75.y, c75.z {
    public long A;
    public final pp2.xa A1;
    public boolean B;
    public final f3 B1;
    public long C;
    public boolean D;
    public volatile boolean E;
    public pj0.t F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public boolean f100472J;
    public boolean K;
    public FinderCommentDrawer L;
    public boolean M;
    public boolean N;
    public ri2.s P;
    public w2 Q;
    public final HashMap R;
    public boolean S;
    public ld0 T;
    public final oh5.g U;
    public final HashSet V;
    public final oh5.g W;
    public final HashSet X;
    public g7 Y;
    public long Z;

    /* renamed from: d */
    public final Context f100473d;

    /* renamed from: e */
    public int f100474e;

    /* renamed from: f */
    public final int f100475f;

    /* renamed from: g */
    public final com.tencent.mm.plugin.finder.feed.model.y f100476g;

    /* renamed from: h */
    public final CopyOnWriteArraySet f100477h;

    /* renamed from: i */
    public FinderItem f100478i;

    /* renamed from: l1 */
    public boolean f100479l1;

    /* renamed from: m */
    public BaseFinderFeed f100480m;

    /* renamed from: n */
    public int f100481n;

    /* renamed from: o */
    public tn2.n f100482o;

    /* renamed from: p */
    public y2 f100483p;

    /* renamed from: p0 */
    public ot0 f100484p0;

    /* renamed from: p1 */
    public long f100485p1;

    /* renamed from: q */
    public CommentDrawerContract.CloseDrawerCallback f100486q;

    /* renamed from: q1 */
    public final FinderCommentDrawerPresenter$commentErrorListener$1 f100487q1;

    /* renamed from: r */
    public long f100488r;

    /* renamed from: r1 */
    public final FinderCommentDrawerPresenter$commentImageResetAlphaListener$1 f100489r1;

    /* renamed from: s */
    public volatile com.tencent.mm.protobuf.g f100490s;

    /* renamed from: s1 */
    public final w3 f100491s1;

    /* renamed from: t */
    public boolean f100492t;

    /* renamed from: t1 */
    public com.tencent.mm.plugin.finder.view.z1 f100493t1;

    /* renamed from: u */
    public boolean f100494u;

    /* renamed from: u1 */
    public com.tencent.mm.plugin.finder.view.vg f100495u1;

    /* renamed from: v */
    public nt0 f100496v;

    /* renamed from: v1 */
    public FinderCommentAdVideoView f100497v1;

    /* renamed from: w */
    public z2 f100498w;

    /* renamed from: w1 */
    public final Map f100499w1;

    /* renamed from: x */
    public ri2 f100500x;

    /* renamed from: x0 */
    public h47 f100501x0;

    /* renamed from: x1 */
    public final FinderCommentDrawerPresenter$commentChangeEventListener$1 f100502x1;

    /* renamed from: y */
    public boolean f100503y;

    /* renamed from: y0 */
    public qp2.f f100504y0;

    /* renamed from: y1 */
    public Dialog f100505y1;

    /* renamed from: z */
    public boolean f100506z;

    /* renamed from: z1 */
    public sf2.y0 f100507z1;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.finder.feed.FinderCommentDrawerPresenter$commentErrorListener$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.finder.feed.FinderCommentDrawerPresenter$commentImageResetAlphaListener$1] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.tencent.mm.plugin.finder.feed.FinderCommentDrawerPresenter$commentChangeEventListener$1] */
    public b7(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f100473d = context;
        this.f100474e = 58;
        a20 a20Var = a20.f118939a;
        this.f100475f = ((Number) ((o32.g) ((oh5.n) a20.f118964b9).getValue()).p()).intValue();
        this.f100476g = new com.tencent.mm.plugin.finder.feed.model.y();
        this.f100477h = new CopyOnWriteArraySet();
        this.f100481n = 2;
        this.f100494u = true;
        this.f100506z = true;
        this.C = 1000L;
        this.E = true;
        this.R = new HashMap();
        this.U = oh5.h.a(new y3(this));
        this.V = new HashSet();
        this.W = oh5.h.a(new j3(this));
        this.X = new HashSet();
        this.f100501x0 = h47.emFinderGetCommentListSortType_Default;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f100487q1 = new IListener<FinderCommentErrorEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderCommentDrawerPresenter$commentErrorListener$1
            {
                this.__eventId = -1228617349;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderCommentErrorEvent event = (FinderCommentErrorEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.wa waVar = event.f51612g;
                int i16 = waVar.f214459a;
                b7 b7Var = this.f100279d;
                if (i16 != -4013) {
                    ah0.v.V(new i3(b7Var));
                    return false;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(waVar.f214460b)) {
                    return false;
                }
                ah0.v.V(new h3(b7Var, event));
                return false;
            }
        };
        final androidx.lifecycle.y yVarA = lb3.a.a(context);
        yVarA = yVarA == null ? b0Var : yVarA;
        this.f100489r1 = new IListener<FinderCommentImageResetAlphaEvent>(yVarA) { // from class: com.tencent.mm.plugin.finder.feed.FinderCommentDrawerPresenter$commentImageResetAlphaListener$1
            {
                this.__eventId = 1111165049;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderCommentImageResetAlphaEvent event = (FinderCommentImageResetAlphaEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                tn2.n nVar = this.f100280d.f100482o;
                View view = nVar != null ? nVar.B : null;
                if (view != null) {
                    float fE = ji5.p.e(event.f51613g.f214567a, 0.0f, 1.0f);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(fE));
                    Collections.reverse(arrayList);
                    View view2 = view;
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$commentImageResetAlphaListener$1", "callback", "(Lcom/tencent/mm/autogen/events/FinderCommentImageResetAlphaEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$commentImageResetAlphaListener$1", "callback", "(Lcom/tencent/mm/autogen/events/FinderCommentImageResetAlphaEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
                return false;
            }
        };
        this.f100491s1 = new w3(this);
        this.f100499w1 = new LinkedHashMap();
        this.f100502x1 = new IListener<FinderCommentChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderCommentDrawerPresenter$commentChangeEventListener$1
            {
                this.__eventId = 449554913;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r8) {
                /*
                    r7 = this;
                    com.tencent.mm.autogen.events.FinderCommentChangeEvent r8 = (com.tencent.mm.autogen.events.FinderCommentChangeEvent) r8
                    java.lang.String r0 = "event"
                    kotlin.jvm.internal.o.g(r8, r0)
                    r0 = 1
                    com.tencent.mm.plugin.finder.feed.b7 r1 = r7.f100278d
                    r2 = 0
                    dl.va r3 = r8.f51611g
                    if (r3 == 0) goto L26
                    long r3 = r3.f214343a
                    com.tencent.mm.plugin.finder.storage.FinderItem r5 = r1.f100478i
                    if (r5 == 0) goto L1f
                    long r5 = r5.getId()
                    int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r3 != 0) goto L26
                    r3 = r0
                    goto L27
                L1f:
                    java.lang.String r8 = "feedObj"
                    kotlin.jvm.internal.o.o(r8)
                    r8 = 0
                    throw r8
                L26:
                    r3 = r2
                L27:
                    if (r3 != 0) goto L2b
                    r0 = r2
                    goto L56
                L2b:
                    com.tencent.mm.plugin.finder.feed.e3 r2 = new com.tencent.mm.plugin.finder.feed.e3
                    r2.<init>(r8, r1)
                    java.lang.Thread r8 = java.lang.Thread.currentThread()
                    android.os.Looper r3 = android.os.Looper.getMainLooper()
                    java.lang.Thread r3 = r3.getThread()
                    boolean r8 = kotlin.jvm.internal.o.b(r8, r3)
                    if (r8 == 0) goto L46
                    r2.invoke()
                    goto L56
                L46:
                    tn2.n r8 = r1.f100482o
                    if (r8 == 0) goto L56
                    com.tencent.mm.plugin.finder.view.FinderCommentDrawer r8 = r8.k()
                    com.tencent.mm.plugin.finder.feed.c3 r1 = new com.tencent.mm.plugin.finder.feed.c3
                    r1.<init>(r2)
                    r8.post(r1)
                L56:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.FinderCommentDrawerPresenter$commentChangeEventListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.A1 = new c5(this);
        this.B1 = new f3(this);
    }

    public static final void i(b7 b7Var, h47 h47Var) {
        if (b7Var.o0() != h47Var) {
            b7Var.f100501x0 = h47Var;
            tn2.n nVar = b7Var.f100482o;
            if (nVar != null) {
                nVar.B();
            }
            t0(b7Var, false, 0, 0, 7, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(b7 b7Var, sf2.y0 y0Var, boolean z16) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        b7Var.getClass();
        long jY0 = y0Var.f355659d.y0();
        com.tencent.mm.plugin.finder.feed.model.y yVar = b7Var.f100476g;
        int iE = yVar.e(jY0) + (!z16 ? 1 : 0);
        if (y0Var.h() != 1 || iE == -1) {
            return;
        }
        FinderItem finderItem = b7Var.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        if (finderItem.isSelfFeed()) {
            long jC = nt0.kc.c();
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_COMMENT_HINT_TIME_LIST_STRING_SYNC, null);
            String str = objM instanceof String ? (String) objM : null;
            LinkedList linkedList = new LinkedList();
            if (str != null) {
                Iterator it = wk5.n0.b0(str, new String[]{"#"}, false, 0, 6, null).iterator();
                while (it.hasNext()) {
                    linkedList.add(Long.valueOf(ah0.v.Y((String) it.next())));
                }
            }
            ah0.v.c0(linkedList, b3.f100464d);
            linkedList.add(Long.valueOf(jC));
            int size = linkedList.size();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_COMMENT_HINT_LAST_TIME_LONG_SYNC;
            boolean z17 = false;
            byte b16 = jC - r2VarD.t(y2Var, 0L) >= TimeUnit.DAYS.toMillis(30L);
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_COMMENT_HINT_SHOW_TIME_INT_SYNC;
            int iR = r2VarD2.r(y2Var2, 0);
            if (iR < 2 && iR != -1) {
                z17 = true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "currentOptCount: " + size + ", showCount: " + iR + ", noLimited: " + z17, null);
            if (size >= ((Number) ((o32.g) ((oh5.n) a20.P8).getValue()).p()).intValue() && b16 != false && z17) {
                yVar.f102602d.add(iE, new sf2.a1());
                tn2.n nVar = b7Var.f100482o;
                if (nVar != null && (recyclerView = nVar.s().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
                rg0.j1.u().d().x(y2Var, Long.valueOf(jC));
                rg0.j1.u().d().x(y2Var2, Integer.valueOf(iR + 1));
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_COMMENT_HINT_TIME_LIST_STRING_SYNC, ph5.n0.e0(linkedList, "#", null, null, 0, null, null, 62, null));
        }
    }

    public static final void n(b7 b7Var) {
        b7Var.getClass();
        boolean zIsTeenMode = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
        if (!b7Var.f100492t || zIsTeenMode || b7Var.M) {
            tn2.n nVar = b7Var.f100482o;
            if (nVar != null) {
                nVar.h(false);
            }
            tn2.n nVar2 = b7Var.f100482o;
            if (nVar2 != null) {
                nVar2.k().l(true);
                return;
            }
            return;
        }
        tn2.n nVar3 = b7Var.f100482o;
        RefreshLoadMoreLayout refreshLoadMoreLayoutS = nVar3 != null ? nVar3.s() : null;
        if (refreshLoadMoreLayoutS != null) {
            refreshLoadMoreLayoutS.setLimitTopRequest(-1);
        }
        tn2.n nVar4 = b7Var.f100482o;
        if (nVar4 != null) {
            nVar4.h(true);
        }
        tn2.n nVar5 = b7Var.f100482o;
        if (nVar5 != null) {
            float a16 = nVar5.s().getA();
            tn2.n nVar6 = b7Var.f100482o;
            RefreshLoadMoreLayout refreshLoadMoreLayoutS2 = nVar6 != null ? nVar6.s() : null;
            if (refreshLoadMoreLayoutS2 == null) {
                return;
            }
            refreshLoadMoreLayoutS2.setTranslationY(-a16);
        }
    }

    public static final void o(b7 b7Var, sf2.y0 y0Var, boolean z16) {
        oh5.f0 f0Var;
        g42.d dVarR;
        Context context = b7Var.f100473d;
        boolean z17 = true;
        if (z16) {
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
            if (jzVar != null && (dVarR = pp2.k9.R(jzVar, 0, 1, null)) != null) {
                FinderItem finderItem = b7Var.f100478i;
                if (finderItem == null) {
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                dVarR.a(new g42.a(29, finderItem.getId()));
            }
        }
        Dialog dialog = b7Var.f100505y1;
        if (dialog != null) {
            dialog.show();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            Context context2 = b7Var.f100473d;
            b7Var.f100505y1 = tw4.e1.P(context2, context2.getString(R.string.yv), context.getString(R.string.zq), true, false, k3.f101305d);
        }
        o3 o3Var = new o3(b7Var, z16, y0Var);
        m3 m3Var = new m3(b7Var, y0Var, o3Var, new n3(b7Var));
        if (!y0Var.f355659d.h1()) {
            ld0 ld0Var = y0Var.f355659d;
            if (ld0Var.field_localCommentId != 0) {
                im2.l lVar = im2.l.f270995d;
                lVar.getClass();
                im2.b bVar = new im2.b(ld0Var, null, 0, 6, null);
                pj0.o oVar = lVar.f270996a;
                oVar.getClass();
                ah0.v.V(new pj0.l(oVar, bVar));
                if (oVar.e(new im2.b(ld0Var, null, 0, 6, null))) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionManager", "removeWhenNotDoingNetScene " + ld0Var + " is running", null);
                    z17 = false;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderActionManager", "removeWhenNotDoingNetScene " + ld0Var, null);
                    ((dz0.w6) bv4.n0.c(dz0.w6.class)).qc().R0(ld0Var.field_localCommentId);
                }
                if (z17) {
                    o3Var.invoke();
                    return;
                }
                Dialog dialog2 = b7Var.f100505y1;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                tw4.u7.makeText(context, R.string.eyg, 0).show();
                return;
            }
        }
        m3Var.invoke();
    }

    public static final void r(b7 b7Var, List itemList, sf2.y0 rootComment, boolean z16) {
        int i16;
        tn2.n nVar;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        int i17;
        com.tencent.mm.plugin.finder.feed.model.y yVar = b7Var.f100476g;
        yVar.getClass();
        kotlin.jvm.internal.o.g(itemList, "itemList");
        kotlin.jvm.internal.o.g(rootComment, "rootComment");
        List listD = yVar.d(itemList);
        int iG = yVar.g(rootComment.f355659d.y0(), z16);
        yVar.f102602d.addAll(iG, listD);
        Integer numValueOf = Integer.valueOf(iG);
        Integer numValueOf2 = Integer.valueOf(((ArrayList) listD).size());
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "insertLevel2CommentsAndNotify, positionInsert:" + iIntValue + ", itemCount:" + iIntValue2 + ", level2Comments size:" + itemList.size() + ", down:" + z16 + ", rootCommentId:" + rootComment.getItemId(), null);
        if (iIntValue2 < 0 || iIntValue < 0 || iIntValue >= yVar.h() || (i16 = iIntValue + iIntValue2) > yVar.h() || (nVar = b7Var.f100482o) == null || (recyclerView = nVar.s().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        if (iIntValue2 > 0) {
            adapter.notifyItemRangeInserted(iIntValue, iIntValue2);
        }
        if (!z16 || (i17 = iIntValue - 1) < 0) {
            if (z16 || i16 >= yVar.h()) {
                return;
            }
            adapter.notifyItemChanged(i16, 1);
            return;
        }
        adapter.notifyItemChanged(i17, 1);
        tn2.n nVar2 = b7Var.f100482o;
        if (nVar2 != null) {
            RefreshLoadMoreLayout.r(nVar2.s(), false, null, x3.f105186d, 3, null);
        }
    }

    public static final void s(b7 b7Var, mt0 mt0Var) {
        if (mt0Var == null) {
            b7Var.getClass();
            return;
        }
        Context context = b7Var.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        if (jzVar != null) {
            g42.d dVarR = pp2.k9.R(jzVar, 0, 1, null);
            if (dVarR != null) {
                FinderItem finderItem = b7Var.f100478i;
                if (finderItem == null) {
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                long id6 = finderItem.getId();
                FinderCommentDrawer finderCommentDrawer = b7Var.L;
                int i16 = finderCommentDrawer != null ? finderCommentDrawer.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String() : 0;
                long j16 = mt0Var.getLong(1);
                g42.a aVar = new g42.a(30, id6);
                aVar.f236007g = new g42.c(0, false, false, i16, j16, 0, 36, null);
                dVarR.a(aVar);
            }
        }
    }

    public static final void t(b7 b7Var, int i16, pj0.r rVar) {
        b7Var.getClass();
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        Context context = b7Var.f100473d;
        FinderItem finderItem = b7Var.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        f3Var.fa(context, finderItem);
        FinderItem finderItem2 = b7Var.f100478i;
        if (finderItem2 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        long id6 = finderItem2.getId();
        FinderItem finderItem3 = b7Var.f100478i;
        if (finderItem3 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        String objectNonceId = finderItem3.getObjectNonceId();
        int i17 = b7Var.f100481n;
        FinderItem finderItem4 = b7Var.f100478i;
        if (finderItem4 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        String userName = finderItem4.getUserName();
        com.tencent.mm.protobuf.g gVar = b7Var.f100490s;
        Context context2 = b7Var.f100473d;
        kotlin.jvm.internal.o.g(context2, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context2 instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        ma5.g gVarJ = new g32.z3(id6, objectNonceId, i16, i17, userName, gVar, null, 0L, false, jzVar != null ? jzVar.J3() : null, 1, b7Var.k0(), b7Var.o0(), 0, 8384, null).j();
        ma5.g gVarS = gVarJ.i(new g5(b7Var, gVarJ, rVar)).s(new h5(b7Var, rVar));
        Context context3 = b7Var.f100473d;
        kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarS.m((MMActivity) context3);
    }

    public static void t0(b7 b7Var, boolean z16, int i16, int i17, int i18, Object obj) {
        Object next;
        y2 y2Var;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshData");
        }
        boolean z17 = (i18 & 1) != 0 ? true : z16;
        int i19 = (i18 & 2) != 0 ? 0 : i16;
        int i26 = (i18 & 4) == 0 ? i17 : 0;
        b7Var.getClass();
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "refreshData " + z17 + " return for teen mode", null);
            return;
        }
        Iterator it = b7Var.f100476g.f102602d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((sf2.y0) next).f355659d.r1()) {
                    break;
                }
            }
        }
        sf2.y0 y0Var = (sf2.y0) next;
        if (y0Var != null && (y2Var = b7Var.f100483p) != null) {
            y2Var.a(y0Var.f355659d.y0(), y0Var.f355659d.field_localCommentId, false);
        }
        b7Var.f100490s = null;
        b7Var.y0(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        pj0.t tVar = b7Var.F;
        if (tVar != null) {
            tVar.b(new pj0.r(new o5(z17, b7Var, i19, i26, jCurrentTimeMillis), null, 2, null));
        }
    }

    public static final void v(b7 b7Var, List list) {
        if (!b7Var.S || list.isEmpty()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "translateCommentLoadMore " + list.size(), null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            sf2.y0 y0Var = (sf2.y0) obj;
            boolean zP = y0Var.p(b7Var.q0());
            if (zP) {
                y0Var.f355665m = 1;
                y0Var.f355666n = 2;
            }
            if (zP) {
                arrayList.add(obj);
            }
        }
        Context context = b7Var.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.viewmodel.component.y7) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.y7.class)).E3(arrayList);
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void A(sf2.y0 commentItem) {
        com.tencent.mm.plugin.lite.s sVar;
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        a20 a20Var = a20.f118939a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.f119055hb).getValue()).p()).intValue() == 1;
        FinderItem finderItem = this.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        boolean zIsQAFeed = finderItem.isQAFeed();
        c52.b bVar = c52.b.f19625a;
        if (zIsQAFeed || z16) {
            int i16 = z16 ? 58 : 92;
            if (((Number) ((o32.g) ((oh5.n) a20.f119234ta).getValue()).p()).intValue() == 1) {
                com.tencent.mm.plugin.lite.s sVar2 = new com.tencent.mm.plugin.lite.s();
                sVar2.f135536d = new u3(this, commentItem);
                sVar = sVar2;
            } else {
                sVar = null;
            }
            Context context = this.f100473d;
            ld0 ld0Var = commentItem.f355659d;
            c52.b.d(bVar, context, ld0Var.field_feedId, ld0Var.y0(), i16, 0L, z16, sVar, 16, null);
            return;
        }
        if (!commentItem.f355659d.f1()) {
            Context context2 = this.f100473d;
            ld0 ld0Var2 = commentItem.f355659d;
            bVar.a(context2, ld0Var2.field_feedId, ld0Var2.y0(), this.f100474e);
            return;
        }
        et0 advertisement_info = commentItem.f355659d.D0().getAdvertisement_info();
        long j16 = advertisement_info != null ? advertisement_info.getLong(1) : 0L;
        Context context3 = this.f100473d;
        kotlin.jvm.internal.o.g(context3, "context");
        String str = String.format("https://mp.weixin.qq.com/promotion/res/htmledition/mobile/html/feedback.html?aid=%s&source=1022", Arrays.copyOf(new Object[]{ah0.v.t(j16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(context3, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void A0(boolean z16) {
        this.f100492t = z16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "set upContinue " + z16, null);
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void B(sf2.y0 comment, boolean z16) {
        LinkedList list;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        LinkedList list2;
        Object next;
        kotlin.jvm.internal.o.g(comment, "comment");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "[onRecommendComment] isRecommend=" + z16 + " commentObj=" + comment.f355659d, null);
        if (z16) {
            if (comment.f355659d.D0().getFriend_recommend_list() == null) {
                comment.f355659d.D0().setFriend_recommend_list(new f30());
            }
            f30 friend_recommend_list = comment.f355659d.D0().getFriend_recommend_list();
            if (friend_recommend_list != null && (list2 = friend_recommend_list.getList(0)) != null) {
                String strS = nt0.w1.s();
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (kotlin.jvm.internal.o.b(((c30) next).getString(0), strS)) {
                            break;
                        }
                    }
                }
                if (next == null) {
                    c30 c30Var = new c30();
                    c30Var.set(0, strS);
                    list2.add(c30Var);
                }
            }
        } else {
            String strS2 = nt0.w1.s();
            f30 friend_recommend_list2 = comment.f355659d.D0().getFriend_recommend_list();
            if (friend_recommend_list2 != null && (list = friend_recommend_list2.getList(0)) != null) {
                ph5.h0.A(list, new j5(strS2));
            }
        }
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        int i16 = z16 ? 34 : 35;
        dl.ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213390b = i16;
        ld0 ld0Var = comment.f355659d;
        kaVar.f213389a = ld0Var.field_feedId;
        kaVar.f213402n = ld0Var.y0();
        feedUpdateEvent.e();
        cl2.o oVar = cl2.o.f24718a;
        long j16 = comment.f355659d.field_feedId;
        long itemId = comment.getItemId();
        synchronized (oVar) {
            cl2.o.f24719b.e(new cl2.l(j16, itemId));
            cl2.o.f24720c.e(new cl2.l(j16, itemId));
        }
        Context context = this.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        tn2.n nVar = this.f100482o;
        FinderCommentFooter finderCommentFooterN = nVar != null ? nVar.n() : null;
        FinderCommentDrawer finderCommentDrawer = this.L;
        String strD = finderMsgContract.d(finderCommentFooterN, finderCommentDrawer != null ? finderCommentDrawer.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String() : 0, comment.D, comment.f355659d.F0(), comment.f355670r, comment.f355659d.Q0());
        FinderItem finderItem = this.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        ld0 comment2 = comment.f355659d;
        kotlin.jvm.internal.o.g(comment2, "comment");
        jm2.m1.f281151h.e(finderItem.getId(), finderItem.getObjectNonceId(), comment2, z16 ? jm2.w1.f281227g : jm2.w1.f281228h, 2, null, al2VarJ3, j42.i0.C(finderItem.getFeedObject()), null, 0, strD);
        int iE = this.f100476g.e(comment.f355659d.y0());
        tn2.n nVar2 = this.f100482o;
        if (nVar2 == null || (recyclerView = nVar2.s().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyItemChanged(iE, 3);
    }

    public final void B0(BaseFinderFeed feed, long j16, sf2.y0 y0Var) {
        kotlin.jvm.internal.o.g(feed, "feed");
        qp2.f fVar = this.f100504y0;
        if (fVar != null) {
            fVar.a();
        }
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ap.i iVar = (ap.i) mVarC;
        b32.s1 contact = feed.getContact();
        String strO0 = contact != null ? contact.O0() : "";
        long id6 = feed.getFeedObject().getId();
        al2 al2Var = new al2();
        al2Var.set(5, Integer.valueOf(al2Var.getInteger(5)));
        ap.m0.f(iVar, strO0, 2, id6, j16, al2Var, new d6(this, y0Var, j16, feed), new f6(this));
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public boolean C(int i16) {
        sf2.y0 y0Var = (sf2.y0) ph5.n0.Y(this.f100476g.f102602d, i16);
        return y0Var != null && y0Var.getItemId() == this.f100485p1;
    }

    public final Runnable C0() {
        oh5.f0 f0Var;
        Dialog dialog = this.f100505y1;
        if (dialog != null) {
            dialog.show();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            Context context = this.f100473d;
            this.f100505y1 = tw4.e1.P(context, context.getString(R.string.yv), this.f100473d.getString(R.string.zq), true, false, s6.f103119d);
        }
        t6 t6Var = new t6(this);
        tn2.n nVar = this.f100482o;
        if (nVar != null) {
            nVar.s().postDelayed(t6Var, 5000L);
        }
        return t6Var;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void D(Context context, sf2.y0 item, int i16, pp2.xa xaVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        Runnable runnableC0 = C0();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        ld0 ld0Var = item.f355659d;
        long j16 = ld0Var.field_feedId;
        long jY0 = ld0Var.y0();
        g4 g4Var = new g4(xaVar, this, runnableC0);
        k32.x xVar = k32.x.f286070e;
        xVar.getClass();
        n92 n92Var = new n92();
        n92Var.set(1, Long.valueOf(j16));
        n92Var.set(0, Integer.valueOf(i16));
        n92Var.set(2, Long.valueOf(jY0));
        k32.u0.r(xVar, n92Var, g4Var, false, false, null, null, 60, null);
    }

    public final void D0(View view) {
        if (this.N) {
            return;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        int i16 = rect.bottom;
        tn2.n nVar = this.f100482o;
        FinderCommentDrawer finderCommentDrawerK = nVar != null ? nVar.k() : null;
        kotlin.jvm.internal.o.d(finderCommentDrawerK);
        finderCommentDrawerK.getGlobalVisibleRect(rect);
        int i17 = rect.bottom - i16;
        tn2.n nVar2 = this.f100482o;
        FinderCommentFooter finderCommentFooterN = nVar2 != null ? nVar2.n() : null;
        kotlin.jvm.internal.o.d(finderCommentFooterN);
        if (i17 < finderCommentFooterN.getHeight()) {
            int height = i17 - finderCommentFooterN.getHeight();
            tn2.n nVar3 = this.f100482o;
            RecyclerView recyclerView = nVar3 != null ? nVar3.k().getRecyclerView() : null;
            kotlin.jvm.internal.o.d(recyclerView);
            recyclerView.animate().translationY(height).setDuration(90L).start();
        }
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void E(ImageView view, int i16) {
        char c16;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        kotlin.jvm.internal.o.g(view, "view");
        if (i16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "onLikeComment position:" + i16, null);
            return;
        }
        sf2.y0 y0VarF = this.f100476g.f(i16);
        jm2.g1 g1Var = jm2.m1.f281150g;
        jm2.m1 m1Var = jm2.m1.f281151h;
        FinderItem finderItem = this.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        boolean zI = m1Var.i(finderItem.getId(), y0VarF.f355659d, this.f100481n);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "[onLikeComment] position=" + i16 + " isLike=" + zI + " commentObj=" + y0VarF.f355659d, null);
        boolean z16 = !zI;
        Context context = this.f100473d;
        if (context instanceof MMFragmentActivity) {
            AppCompatActivity activity = (AppCompatActivity) context;
            kotlin.jvm.internal.o.g(activity, "activity");
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
            FinderItem finderItem2 = this.f100478i;
            if (finderItem2 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            boolean zC = j42.i0.C(finderItem2.getFeedObject());
            if (zC) {
                if (z16) {
                    ld0 ld0Var = y0VarF.f355659d;
                    ld0Var.u1(ld0Var.I0() | 1);
                    FinderCommentInfo finderCommentInfoD0 = y0VarF.f355659d.D0();
                    wq4.gb gbVar = new wq4.gb();
                    gbVar.set(0, Long.valueOf(nt0.kc.a() / 1000));
                    finderCommentInfoD0.setAuthor_reaction_info(gbVar);
                } else {
                    ld0 ld0Var2 = y0VarF.f355659d;
                    ld0Var2.u1(ld0Var2.I0() & (-2));
                }
            }
            FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
            tn2.n nVar = this.f100482o;
            FinderCommentFooter finderCommentFooterN = nVar != null ? nVar.n() : null;
            FinderCommentDrawer finderCommentDrawer = this.L;
            String strD = finderMsgContract.d(finderCommentFooterN, finderCommentDrawer != null ? finderCommentDrawer.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String() : 0, y0VarF.D, y0VarF.f355659d.F0(), y0VarF.f355670r, y0VarF.f355659d.Q0());
            sf2.c2 c2Var = sf2.c2.f355287a;
            FinderItem finderItem3 = this.f100478i;
            if (finderItem3 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            long id6 = finderItem3.getId();
            FinderItem finderItem4 = this.f100478i;
            if (finderItem4 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            sf2.c2.a(c2Var, al2VarJ3, id6, finderItem4.getObjectNonceId(), y0VarF.f355659d, z16, this.f100481n, zC, null, 0, strD, null, 1408, null);
            AppCompatActivity activity2 = (AppCompatActivity) context;
            kotlin.jvm.internal.o.g(activity2, "activity");
            Object objA = d05.z.f207384a.a(activity2).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            g42.d dVarR = pp2.k9.R((pp2.k9) objA, 0, 1, null);
            c16 = 0;
            if (dVarR != null) {
                FinderItem finderItem5 = this.f100478i;
                if (finderItem5 == null) {
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                long id7 = finderItem5.getId();
                dVarR.a(new g42.a(15, id7));
                if (z16) {
                    dVarR.a(new g42.a(27, id7));
                    c16 = 0;
                } else {
                    dVarR.a(new g42.a(28, id7));
                    c16 = 0;
                }
            }
        } else {
            c16 = 0;
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[c16] = new oh5.l("comment_id", ah0.v.t(y0VarF.f355659d.y0()));
        lVarArr[1] = new oh5.l("comment_username", y0VarF.f355659d.e1());
        lVarArr[2] = new oh5.l("display_flag", Integer.valueOf(y0VarF.f355659d.I0()));
        lVarArr[3] = new oh5.l("is_action_like", Integer.valueOf(z16 ? 1 : 0));
        ((kq1.a) vVar).hc("comment_like_clk", view, ph5.c1.j(lVarArr), 24617);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).ke(z16, y0VarF.f355659d.y0());
        tn2.n nVar2 = this.f100482o;
        if (nVar2 == null || (recyclerView = nVar2.s().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyItemChanged(i16, 2);
    }

    public final void E0(sf2.y0 item, boolean z16) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        int iE;
        kotlin.jvm.internal.o.g(item, "item");
        this.S = !z16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "translateAllComment cancel:" + this.S, null);
        boolean z17 = this.S;
        com.tencent.mm.plugin.finder.feed.model.y yVar = this.f100476g;
        if (!z17) {
            Iterator it = yVar.f102602d.iterator();
            while (it.hasNext()) {
                ((sf2.y0) it.next()).f355666n = 0;
            }
            tn2.n nVar = this.f100482o;
            if (nVar == null || (recyclerView = nVar.s().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
                return;
            }
            adapter.notifyDataSetChanged();
            return;
        }
        HashMap map = new HashMap(this.R);
        int size = 20 - map.size();
        if (size > 0 && (iE = yVar.e(item.getItemId())) != -1) {
            int iMin = Math.min(size + iE, yVar.f102602d.size());
            while (iE < iMin) {
                Object obj = yVar.f102602d.get(iE);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                sf2.y0 y0Var = (sf2.y0) obj;
                map.put(Long.valueOf(y0Var.getItemId()), y0Var);
                iE++;
            }
        }
        Collection collectionValues = map.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : collectionValues) {
            sf2.y0 y0Var2 = (sf2.y0) obj2;
            boolean zP = y0Var2.p(q0());
            if (zP) {
                y0Var2.f355665m = 1;
                y0Var2.f355666n = 2;
            }
            if (zP) {
                arrayList.add(obj2);
            }
        }
        List listQ0 = ph5.n0.Q0(arrayList);
        Context context = this.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.viewmodel.component.y7) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.y7.class)).E3(listQ0);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int F() {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.feed.model.y r0 = r3.f100476g
            java.util.ArrayList r0 = r0.f102602d
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.L0(r0)
            if (r1 != 0) goto L2d
            java.lang.Object r0 = ph5.n0.X(r0)
            sf2.y0 r0 = (sf2.y0) r0
            r1 = 0
            if (r0 == 0) goto L29
            com.tencent.mm.plugin.finder.storage.ld0 r0 = r0.f355659d
            if (r0 == 0) goto L29
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r0 = r0.D0()
            int r0 = r0.getExtFlag()
            r2 = 1
            r0 = r0 & r2
            if (r0 <= 0) goto L25
            r0 = r2
            goto L26
        L25:
            r0 = r1
        L26:
            if (r0 != r2) goto L29
            goto L2a
        L29:
            r2 = r1
        L2a:
            if (r2 == 0) goto L2d
            goto L2e
        L2d:
            r1 = -1
        L2e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.b7.F():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0246  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object F0(com.tencent.mm.plugin.finder.storage.FinderItem r22, kotlin.coroutines.Continuation r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.b7.F0(com.tencent.mm.plugin.finder.storage.FinderItem, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void G() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        ah0.v.a0(this.f100476g.f102602d, com.tencent.mm.plugin.finder.feed.model.x.f102564d);
        tn2.n nVar = this.f100482o;
        if (nVar == null || (recyclerView = nVar.s().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void H(sf2.y0 item, int i16, pp2.xa xaVar) {
        kotlin.jvm.internal.o.g(item, "item");
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        ld0 ld0Var = item.f355659d;
        long j16 = ld0Var.field_feedId;
        long jY0 = ld0Var.y0();
        h4 h4Var = new h4(xaVar);
        k32.x xVar = k32.x.f286070e;
        xVar.getClass();
        n92 n92Var = new n92();
        n92Var.set(1, Long.valueOf(j16));
        n92Var.set(0, Integer.valueOf(i16));
        n92Var.set(2, Long.valueOf(jY0));
        k32.u0.r(xVar, n92Var, h4Var, false, false, null, null, 60, null);
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public int I() {
        return this.f100481n;
    }

    public final int J() {
        FinderItem finderItemH;
        int i16;
        if (((Number) a20.f118939a.K().p()).intValue() == 1) {
            cl2.k kVar = cl2.k.f24702a;
            FinderItem finderItem = this.f100478i;
            if (finderItem == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            finderItemH = kVar.h(finderItem.getId());
            if (finderItemH == null && (finderItemH = this.f100478i) == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
        } else {
            finderItemH = this.f100478i;
            if (finderItemH == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
        }
        int commentCount = finderItemH.getCommentCount();
        StringBuilder sb6 = new StringBuilder("calculateCommentCount ");
        com.tencent.mm.plugin.finder.feed.model.y yVar = this.f100476g;
        sb6.append(yVar.h());
        sb6.append(", commentCount=");
        sb6.append(commentCount);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb6.toString(), null);
        ArrayList arrayList = yVar.f102602d;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            i16 = 0;
        } else {
            Iterator it = arrayList.iterator();
            i16 = 0;
            while (it.hasNext()) {
                if ((!((sf2.y0) it.next()).f355659d.f1()) && (i16 = i16 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
        }
        return Math.max(i16 - (yVar.f102601c != null ? 1 : 0), commentCount);
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void K(sf2.y0 rootComment, boolean z16) {
        kotlin.jvm.internal.o.g(rootComment, "rootComment");
        this.f100472J = true;
        Context context = this.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        boolean z17 = false;
        int i16 = jzVar != null ? jzVar.f126830m : 0;
        if (z16) {
            LinkedList linkedListS0 = rootComment.f355659d.S0();
            if (!com.tencent.mm.sdk.platformtools.x8.L0(linkedListS0)) {
                Iterator it = this.f100476g.f102602d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        pj0.t tVar = this.F;
                        if (tVar != null) {
                            tVar.b(new pj0.r(new s3(linkedListS0, this, rootComment), null, 2, null));
                        }
                        z17 = true;
                    } else if (((sf2.y0) it.next()).f355659d.y0() == ((FinderCommentInfo) linkedListS0.getFirst()).getCommentId()) {
                        break;
                    }
                }
            }
            if (z17) {
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ed(rootComment, 1, i16);
                return;
            }
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ed(rootComment, 2, i16);
        } else {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ed(rootComment, 3, i16);
        }
        pj0.t tVar2 = this.F;
        if (tVar2 != null) {
            tVar2.b(new pj0.r(new c4(rootComment, this, z16, i16), null, 2, null));
        }
    }

    public final boolean L() {
        LinkedList list;
        ot0 ot0Var = this.f100484p0;
        if (((ot0Var == null || (list = ot0Var.getList(0)) == null) ? 0 : list.size()) <= 0) {
            return false;
        }
        a20 a20Var = a20.f118939a;
        return ((Boolean) ((o32.g) ((oh5.n) a20.M9).getValue()).p()).booleanValue();
    }

    public final void M(boolean z16) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        sf2.z0 z0Var = this.f100476g.f102601c;
        if (z0Var != null) {
            z0Var.H = z16;
            tn2.n nVar = this.f100482o;
            if (nVar == null || (recyclerView = nVar.s().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
                return;
            }
            adapter.notifyItemChanged(0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public String N() {
        FinderCommentDrawer finderCommentDrawer = this.L;
        if (finderCommentDrawer != null) {
            return finderCommentDrawer.getMemberProviderUsername();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void O(View anchor, sf2.y0 item) {
        jt0 promotion_info;
        kotlin.jvm.internal.o.g(anchor, "anchor");
        kotlin.jvm.internal.o.g(item, "item");
        boolean zF1 = item.f355659d.f1();
        Context context = this.f100473d;
        if (zF1) {
            et0 advertisement_info = item.f355659d.D0().getAdvertisement_info();
            if (advertisement_info != null) {
                long j16 = item.f355659d.field_feedId;
                kotlin.jvm.internal.o.g(context, "context");
                com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
                com.tencent.mm.plugin.finder.view.z1 z1Var = new com.tencent.mm.plugin.finder.view.z1(this.f100473d, j16, item.f355659d.y0(), jzVar != null ? jzVar.f126830m : 0, advertisement_info, new g6(this));
                this.f100493t1 = z1Var;
                if (!z1Var.f125411n) {
                    z1Var.getContentView().measure(0, 0);
                    z1Var.f125411n = true;
                }
                int measuredWidth = z1Var.getContentView().getMeasuredWidth();
                int measuredHeight = z1Var.getContentView().getMeasuredHeight();
                z1Var.setWidth(measuredWidth);
                z1Var.setHeight(measuredHeight);
                anchor.getLocationInWindow(new int[2]);
                View viewFindViewById = z1Var.getContentView().findViewById(R.id.a4x);
                View viewFindViewById2 = z1Var.getContentView().findViewById(R.id.a4q);
                View contentView = z1Var.getContentView();
                kotlin.jvm.internal.o.f(contentView, "getContentView(...)");
                contentView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight2 = contentView.getMeasuredHeight();
                int[] iArr = new int[2];
                anchor.getLocationOnScreen(iArr);
                Rect rect = new Rect();
                int i16 = iArr[0];
                rect.left = i16;
                rect.top = iArr[1];
                rect.right = i16 + anchor.getMeasuredWidth();
                rect.bottom = rect.top + anchor.getMeasuredHeight();
                Rect rect2 = new Rect();
                anchor.getWindowVisibleDisplayFrame(rect2);
                int i17 = rect.bottom + measuredHeight2 > rect2.height() ? -(measuredHeight2 + rect.height()) : 0;
                int measuredWidth2 = (anchor.getMeasuredWidth() - viewFindViewById.getMeasuredWidth()) / 2;
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.rightMargin = measuredWidth2;
                } else {
                    marginLayoutParams = null;
                }
                viewFindViewById.setLayoutParams(marginLayoutParams);
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.rightMargin = measuredWidth2;
                } else {
                    marginLayoutParams2 = null;
                }
                viewFindViewById2.setLayoutParams(marginLayoutParams2);
                if (i17 < 0) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                z1Var.setAnimationStyle(i17 < 0 ? R.style.np : R.style.nq);
                z1Var.showAsDropDown(anchor, 0, i17, 8388613);
                float f16 = com.tencent.mm.ui.oj.C() ? 0.1f : 0.5f;
                try {
                    View rootView = z1Var.getContentView().getRootView();
                    Object systemService = z1Var.f125400c.getSystemService("window");
                    kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    WindowManager windowManager = (WindowManager) systemService;
                    ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
                    WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
                    if (layoutParams4 != null) {
                        layoutParams4.flags |= 2;
                        layoutParams4.dimAmount = f16;
                        windowManager.updateViewLayout(rootView, layoutParams4);
                    }
                } catch (Throwable unused) {
                }
                kotlin.jvm.internal.o.f(String.format("pw:%s, ph:%s", Arrays.copyOf(new Object[]{Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight)}, 2)), "format(...)");
                return;
            }
            return;
        }
        if (!item.f355659d.p1() || (promotion_info = item.f355659d.D0().getPromotion_info()) == null) {
            return;
        }
        long j17 = item.f355659d.field_feedId;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        com.tencent.mm.plugin.finder.view.vg vgVar = new com.tencent.mm.plugin.finder.view.vg(this.f100473d, j17, item.f355659d.y0(), jzVar2 != null ? jzVar2.f126830m : 0, promotion_info, new h6(this));
        this.f100495u1 = vgVar;
        if (!vgVar.f125188l) {
            vgVar.getContentView().measure(0, 0);
            vgVar.f125188l = true;
        }
        int measuredWidth3 = vgVar.getContentView().getMeasuredWidth();
        int measuredHeight3 = vgVar.getContentView().getMeasuredHeight();
        vgVar.setWidth(measuredWidth3);
        vgVar.setHeight(measuredHeight3);
        anchor.getLocationInWindow(new int[2]);
        View viewFindViewById3 = vgVar.getContentView().findViewById(R.id.a4x);
        View viewFindViewById4 = vgVar.getContentView().findViewById(R.id.a4q);
        View contentView2 = vgVar.getContentView();
        kotlin.jvm.internal.o.f(contentView2, "getContentView(...)");
        contentView2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight4 = contentView2.getMeasuredHeight();
        int[] iArr2 = new int[2];
        anchor.getLocationOnScreen(iArr2);
        Rect rect3 = new Rect();
        int i18 = iArr2[0];
        rect3.left = i18;
        rect3.top = iArr2[1];
        rect3.right = i18 + anchor.getMeasuredWidth();
        rect3.bottom = rect3.top + anchor.getMeasuredHeight();
        Rect rect4 = new Rect();
        anchor.getWindowVisibleDisplayFrame(rect4);
        int i19 = rect3.bottom + measuredHeight4 > rect4.height() ? -(measuredHeight4 + rect3.height()) : 0;
        int measuredWidth4 = (anchor.getMeasuredWidth() - viewFindViewById3.getMeasuredWidth()) / 2;
        ViewGroup.LayoutParams layoutParams5 = viewFindViewById3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.rightMargin = measuredWidth4;
        } else {
            marginLayoutParams3 = null;
        }
        viewFindViewById3.setLayoutParams(marginLayoutParams3);
        ViewGroup.LayoutParams layoutParams6 = viewFindViewById3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.rightMargin = measuredWidth4;
        } else {
            marginLayoutParams4 = null;
        }
        viewFindViewById4.setLayoutParams(marginLayoutParams4);
        if (i19 < 0) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById4, arrayList6.toArray(), "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById3, arrayList7.toArray(), "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(viewFindViewById4, arrayList8.toArray(), "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "showWith", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        vgVar.setAnimationStyle(i19 < 0 ? R.style.np : R.style.nq);
        vgVar.showAsDropDown(anchor, 0, i19, 8388613);
        float f17 = com.tencent.mm.ui.oj.C() ? 0.1f : 0.5f;
        try {
            View rootView2 = vgVar.getContentView().getRootView();
            Object systemService2 = vgVar.f125179c.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager2 = (WindowManager) systemService2;
            ViewGroup.LayoutParams layoutParams7 = rootView2.getLayoutParams();
            WindowManager.LayoutParams layoutParams8 = layoutParams7 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams7 : null;
            if (layoutParams8 != null) {
                layoutParams8.flags |= 2;
                layoutParams8.dimAmount = f17;
                windowManager2.updateViewLayout(rootView2, layoutParams8);
            }
        } catch (Throwable unused2) {
        }
        kotlin.jvm.internal.o.f(String.format("pw:%s, ph:%s", Arrays.copyOf(new Object[]{Integer.valueOf(measuredWidth3), Integer.valueOf(measuredHeight3)}, 2)), "format(...)");
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public boolean P() {
        return this.G && this.f100492t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:373:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x02ab  */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.Object] */
    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Q(com.tencent.mm.plugin.finder.view.FinderCommentDrawer r27, tn2.n r28, com.tencent.mm.plugin.finder.storage.FinderItem r29, com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.CloseDrawerCallback r30, int r31, boolean r32, long r33, com.tencent.mm.plugin.finder.storage.ld0 r35, boolean r36, boolean r37, long r38, boolean r40, boolean r41, boolean r42, int r43) throws org.xmlpull.v1.XmlPullParserException, org.json.JSONException, android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 2415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.b7.Q(com.tencent.mm.plugin.finder.view.FinderCommentDrawer, tn2.n, com.tencent.mm.plugin.finder.storage.FinderItem, com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract$CloseDrawerCallback, int, boolean, long, com.tencent.mm.plugin.finder.storage.ld0, boolean, boolean, long, boolean, boolean, boolean, int):void");
    }

    public final void R() {
        View f200111x;
        TextView textView;
        if (!this.f100494u) {
            tn2.n nVar = this.f100482o;
            if (nVar != null) {
                RefreshLoadMoreLayout.I(nVar.s(), null, 1, null);
                return;
            }
            return;
        }
        tn2.n nVar2 = this.f100482o;
        if (!(nVar2 != null && nVar2.s().isHasBottomMore)) {
            tn2.n nVar3 = this.f100482o;
            RefreshLoadMoreLayout refreshLoadMoreLayoutS = nVar3 != null ? nVar3.s() : null;
            if (refreshLoadMoreLayoutS != null) {
                refreshLoadMoreLayoutS.setHasBottomMore(true);
            }
        }
        tn2.n nVar4 = this.f100482o;
        if (nVar4 == null || (f200111x = nVar4.s().getF200111x()) == null || (textView = (TextView) f200111x.findViewById(R.id.ili)) == null) {
            return;
        }
        textView.setText(this.f100473d.getText(R.string.vx));
        textView.setVisibility(0);
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public BaseFinderFeed S() {
        BaseFinderFeed baseFinderFeed = this.f100480m;
        if (baseFinderFeed != null) {
            return baseFinderFeed;
        }
        kotlin.jvm.internal.o.o("finderFeed");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void T(long j16) {
        tn2.n nVar;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        int iB0 = b0(j16);
        if (iB0 < 0 || (nVar = this.f100482o) == null || (recyclerView = nVar.s().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyItemChanged(iB0);
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public boolean U() {
        return this.I;
    }

    public final void V(sf2.y0 item, boolean z16) {
        FinderItem finderItemH;
        boolean z17;
        FinderItem finderItemH2;
        kotlin.jvm.internal.o.g(item, "item");
        if (item.f355659d.d1() != 0) {
            Iterator it = this.f100476g.f102602d.iterator();
            while (it.hasNext()) {
                sf2.y0 y0Var = (sf2.y0) it.next();
                if (y0Var.f355659d.y0() == item.f355659d.d1()) {
                    y0Var.f355659d.D0().setExpandCommentCount(r8.J0() - 1);
                    if (y0Var.f355659d.J0() < 0) {
                        y0Var.f355659d.D0().setExpandCommentCount(0);
                    }
                    LinkedList linkedListS0 = y0Var.f355659d.S0();
                    if (linkedListS0 != null) {
                        ah0.v.c0(linkedListS0, new q3(item));
                    }
                    if (z16 && (finderItemH2 = cl2.k.f24702a.h(item.f355659d.field_feedId)) != null) {
                        finderItemH2.setCommentCount(finderItemH2.getCommentCount() - 1);
                        j42.v.d(finderItemH2);
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "update commentCount for delete " + finderItemH2.getCommentCount(), null);
                    }
                }
            }
        }
        if (item.f355659d.d1() == 0 && (finderItemH = cl2.k.f24702a.h(item.f355659d.field_feedId)) != null) {
            boolean z18 = true;
            if (z16) {
                finderItemH.setCommentCount(finderItemH.getCommentCount() - 1);
                z17 = true;
            } else {
                z17 = false;
            }
            if (item.f355659d.J0() <= 0 || item.f355659d.J0() > finderItemH.getCommentCount()) {
                z18 = z17;
            } else {
                finderItemH.setCommentCount(finderItemH.getCommentCount() - item.f355659d.J0());
            }
            if (z18) {
                j42.v.d(finderItemH);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "update commentCount for delete " + finderItemH.getCommentCount(), null);
            }
        }
        if (item.f355659d.y0() == 0) {
            FinderItem finderItem = this.f100478i;
            if (finderItem == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            LinkedList<FinderCommentInfo> commentList = finderItem.getCommentList();
            FinderItem finderItem2 = this.f100478i;
            if (finderItem2 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            j42.v.e(commentList, finderItem2.getId(), 0L, item.f355659d.getClientId());
            FinderItem finderItem3 = this.f100478i;
            if (finderItem3 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            if (finderItem3.getCommentCount() > 0) {
                FinderItem finderItem4 = this.f100478i;
                if (finderItem4 == null) {
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                finderItem4.setCommentCount(finderItem4.getCommentCount() - 1);
            }
        }
        y2 y2Var = this.f100483p;
        if (y2Var != null) {
            y2Var.a(item.f355659d.y0(), item.f355659d.field_localCommentId, false);
        }
        if (item.f355659d.t1()) {
            FinderItem finderItem5 = this.f100478i;
            if (finderItem5 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            finderItem5.setCommentProductPosted(false);
        }
        im2.d dVar = (im2.d) im2.l.f270995d.f270997b.remove(Long.valueOf(item.f355659d.field_localCommentId));
        if (dVar != null) {
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(com.tencent.mm.sdk.platformtools.z2.a(dVar.f270947a));
        }
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public int W() {
        FinderCommentDrawer finderCommentDrawer = this.L;
        if (finderCommentDrawer != null) {
            return finderCommentDrawer.getContactPreviewScene();
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public boolean X() {
        tn2.n nVar = this.f100482o;
        if (nVar != null) {
            return nVar.n().isShowKeyboard;
        }
        return false;
    }

    public final List Y(List list, boolean z16) {
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.y0 y0Var = (sf2.y0) obj;
            arrayList.add(y0Var);
            if (y0Var.f355659d.d1() == 0 && y0Var.f355659d.S0().size() > 0) {
                Iterator it = this.f100476g.f102602d.iterator();
                int i18 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i18 = -1;
                        break;
                    }
                    if (((sf2.y0) it.next()).getItemId() == y0Var.getItemId()) {
                        break;
                    }
                    i18++;
                }
                if (i16 >= list.size() - 1 || ((sf2.y0) list.get(i17)).f355659d.d1() == 0) {
                    if (i18 <= 0 || !z16) {
                        a20 a20Var = a20.f118939a;
                        if (((Number) ((o32.g) ((oh5.n) a20.U).getValue()).p()).intValue() == 1) {
                            int size = y0Var.f355659d.S0().size();
                            for (int i19 = 0; i19 < size; i19++) {
                                FinderCommentInfo finderCommentInfo = (FinderCommentInfo) y0Var.f355659d.S0().remove();
                                kotlin.jvm.internal.o.d(finderCommentInfo);
                                FinderItem finderItem = this.f100478i;
                                if (finderItem == null) {
                                    kotlin.jvm.internal.o.o("feedObj");
                                    throw null;
                                }
                                long id6 = finderItem.getId();
                                long itemId = y0Var.getItemId();
                                ld0 ld0Var = new ld0();
                                ld0Var.field_feedId = id6;
                                ld0Var.field_state = 2;
                                ld0Var.field_actionInfo.set(1, finderCommentInfo);
                                ld0Var.v1(itemId);
                                sf2.y0 y0Var2 = new sf2.y0(ld0Var);
                                y0Var2.f355659d.f119979l1 = true;
                                arrayList.add(y0Var2);
                            }
                            int i26 = y0Var.f355678z - size;
                            y0Var.f355678z = i26;
                            if (i26 < 0) {
                                y0Var.f355678z = 0;
                            }
                        }
                    }
                }
                i16 = i17;
            }
            i16 = i17;
        }
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void Z(View view, sf2.y0 item) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        tn2.n nVar = this.f100482o;
        if (nVar != null) {
            nVar.t();
        }
        if (this.f100478i == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.DrawerPresenter", "onClickCommentImageToImageFlow: feedObj is not initialized", null);
            w(view, item);
            return;
        }
        Intent intent = new Intent(this.f100473d, (Class<?>) FinderCommentImageFlowUI.class);
        FinderItem finderItem = this.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        m45.d.b(intent, "feedObjKey", finderItem, new m45.h());
        intent.putExtra("initCommentIdKey", item.getItemId());
        com.tencent.mm.protobuf.g gVar = this.f100490s;
        intent.putExtra("initLastBufferKey", gVar != null ? gVar.g() : null);
        FinderCommentDrawer finderCommentDrawer = this.L;
        intent.putExtra("reasonKey", finderCommentDrawer != null ? Integer.valueOf(finderCommentDrawer.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_REASON java.lang.String()) : null);
        intent.putExtra("openContextHashKey", this.f100473d.hashCode());
        intent.putExtra("FinderScene", 1);
        ArrayList arrayList = this.f100476g.f102602d;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((sf2.y0) next).f355659d.F0() == 2) {
                arrayList2.add(next);
            }
        }
        m45.d.b(intent, "initCommentsKey", arrayList2, new m45.h());
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        intent.putExtra("commentImageRectKey", rect);
        tn2.n nVar2 = this.f100482o;
        if (nVar2 != null) {
            FinderCommentDrawer finderCommentDrawerK = nVar2.k();
            Rect rect2 = new Rect();
            finderCommentDrawerK.getSquares().getGlobalVisibleRect(rect2);
            intent.putExtra("commentDrawerRectKey", rect2);
        }
        bv4.m mVarC = bv4.n0.c(pp2.f5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((dz0.w6) ((pp2.f5) mVarC)).tg(pp2.d5.f329420d, true);
        BaseMvvmActivity baseMvvmActivityA = lb3.a.a(this.f100473d);
        if (baseMvvmActivityA != null) {
            baseMvvmActivityA.mmStartActivityForResult((com.tencent.mm.ui.v9) new s4(this), intent, 0);
        } else {
            Context context = this.f100473d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent);
            Collections.reverse(arrayList3);
            ie0.a.d(context, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter", "onClickCommentImageToImageFlow", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter", "onClickCommentImageToImageFlow", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedComment;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        tn2.n nVar3 = this.f100482o;
        if (nVar3 == null) {
            return;
        }
        nVar3.B = view;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public WxRecyclerAdapter a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderCommentDrawerPresenter$getAdapter$adapter$1
            private final boolean useNewConvert;

            {
                a20 a20Var = a20.f118939a;
                this.useNewConvert = ((Boolean) ((o32.g) ((oh5.n) a20.Ma).getValue()).p()).booleanValue();
            }

            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 5) {
                    b7 b7Var = this.this$0;
                    FinderItem finderItem = b7Var.f100478i;
                    if (finderItem != null) {
                        return new u32.v(b7Var, finderItem.getId());
                    }
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                if (type == 1) {
                    if (this.useNewConvert) {
                        b7 b7Var2 = this.this$0;
                        FinderItem finderItem2 = b7Var2.f100478i;
                        if (finderItem2 != null) {
                            return new u32.w2(b7Var2, finderItem2.getId());
                        }
                        kotlin.jvm.internal.o.o("feedObj");
                        throw null;
                    }
                    b7 b7Var3 = this.this$0;
                    dl2.s sVar = dl2.t.f214868a;
                    FinderItem finderItem3 = b7Var3.f100478i;
                    if (finderItem3 != null) {
                        return new com.tencent.mm.plugin.finder.convert.f4(b7Var3, false, sVar.p(finderItem3));
                    }
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                if (type != 2) {
                    if (type == 3) {
                        b7 b7Var4 = this.this$0;
                        return b7Var4.N ? new com.tencent.mm.plugin.finder.convert.y5(this.this$0, false, 2, null) : b7Var4.M ? new v3(this.this$0) : new com.tencent.mm.plugin.finder.convert.w5(this.this$0, false);
                    }
                    if (type == 4) {
                        return new com.tencent.mm.plugin.finder.convert.d6(this.this$0);
                    }
                    j42.k.a("Finder.DrawerPresenter", type);
                    return new com.tencent.mm.plugin.finder.convert.l2();
                }
                if (this.useNewConvert) {
                    b7 b7Var5 = this.this$0;
                    FinderItem finderItem4 = b7Var5.f100478i;
                    if (finderItem4 != null) {
                        return new u32.w2(b7Var5, finderItem4.getId());
                    }
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                b7 b7Var6 = this.this$0;
                dl2.s sVar2 = dl2.t.f214868a;
                FinderItem finderItem5 = b7Var6.f100478i;
                if (finderItem5 != null) {
                    return new com.tencent.mm.plugin.finder.convert.a7(b7Var6, sVar2.p(finderItem5));
                }
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }

            public final boolean getUseNewConvert() {
                return this.useNewConvert;
            }
        }, this.f100476g.f102602d, false);
        wxRecyclerAdapter.setHasStableIds(false);
        wxRecyclerAdapter.f20416o = this;
        wxRecyclerAdapter.f20415n = this;
        wxRecyclerAdapter.f20417p = this;
        return wxRecyclerAdapter;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public androidx.recyclerview.widget.m2 b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        int[] iArr = new int[4];
        iArr[0] = (int) context.getResources().getDimension(R.dimen.dj);
        return new yn2.a(new ColorDrawable(context.getResources().getColor(R.color.BW_90)), (int) context.getResources().getDimension(R.dimen.x9), iArr, (int) context.getResources().getDimension(R.dimen.x_));
    }

    public final int b0(long j16) {
        if (j16 == 0) {
            return -1;
        }
        Iterator it = this.f100476g.f102602d.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (((sf2.y0) it.next()).f355659d.y0() == j16) {
                return i16;
            }
            i16++;
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.finder.view.z4
    public void c(int i16, int i17) {
        tn2.n nVar;
        tn2.n nVar2;
        RecyclerView recyclerView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "[onModeChange] from=" + i16 + " to=" + i17, null);
        Iterator it = this.V.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.view.z4) it.next()).c(i16, i17);
        }
        if (i17 == 0) {
            if (!this.N && (nVar2 = this.f100482o) != null && (recyclerView = nVar2.k().getRecyclerView()) != null && (viewPropertyAnimatorAnimate = recyclerView.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(0.0f)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(180L)) != null) {
                duration.start();
            }
            if (!this.E || (nVar = this.f100482o) == null) {
                return;
            }
            FinderCommentFooter finderCommentFooterN = nVar.n();
            String strL0 = l0(this.f100473d, this.f100481n);
            FinderItem finderItem = this.f100478i;
            if (finderItem != null) {
                finderCommentFooterN.n(strL0, finderItem.getNickName(), null);
            } else {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public boolean c0() {
        return this.H;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void d(int i16) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        sf2.y0 y0Var = (sf2.y0) ph5.n0.Y(this.f100476g.f102602d, i16);
        if (y0Var != null) {
            y0Var.f355674v = true;
            y0Var.f355675w = 2000L;
            y0Var.f355676x = false;
            tn2.n nVar = this.f100482o;
            if (nVar == null || (recyclerView = nVar.s().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
                return;
            }
            adapter.notifyItemChanged(i16, 7);
        }
    }

    public final FinderCommentEditText d0() {
        tn2.n nVar = this.f100482o;
        if (nVar != null) {
            return nVar.n().getEditText();
        }
        return null;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (holder.getItemViewType() == 4 || this.D) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "onItemLongClick position:" + i16, null);
        if (i16 < 0) {
            return false;
        }
        sf2.y0 y0VarF = this.f100476g.f(i16);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(view.getContext(), 1, false);
        FinderItem finderItem = this.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        i1Var.f198461i = new com.tencent.mm.plugin.finder.view.b0(y0VarF, finderItem, this.f100473d, this.S, q0(), N());
        Context context = this.f100473d;
        FinderItem finderItem2 = this.f100478i;
        if (finderItem2 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        i1Var.f198469q = new com.tencent.mm.plugin.finder.view.h0(context, finderItem2, y0VarF, this.f100474e, this.f100481n, new x4(this));
        FinderItem finderItem3 = this.f100478i;
        if (finderItem3 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        i1Var.f198483x = new com.tencent.mm.plugin.finder.view.a0(y0VarF, finderItem3, this.f100473d, this.f100481n);
        i1Var.u();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public FinderCommentAdVideoView e0() {
        if (this.f100497v1 == null) {
            FinderCommentAdVideoView finderCommentAdVideoView = new FinderCommentAdVideoView(this.f100473d);
            finderCommentAdVideoView.setMediaReporter((fn2.c) ((oh5.n) this.W).getValue());
            finderCommentAdVideoView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f100497v1 = finderCommentAdVideoView;
        }
        FinderCommentAdVideoView finderCommentAdVideoView2 = this.f100497v1;
        kotlin.jvm.internal.o.d(finderCommentAdVideoView2);
        return finderCommentAdVideoView2;
    }

    @Override // c75.z
    public boolean f(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var, MotionEvent event) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(event, "event");
        return event.getAction() == 0 && X();
    }

    public final com.tencent.mm.plugin.finder.view.j7 f0() {
        tn2.n nVar = this.f100482o;
        if (nVar != null) {
            return nVar.n().getPostContent();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public fn2.c g() {
        return (fn2.c) ((oh5.n) this.W).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void g0(View view, sf2.y0 item) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(view.getContext(), 1, true);
        FinderItem finderItem = this.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        i1Var.f198461i = new com.tencent.mm.plugin.finder.view.b0(item, finderItem, this.f100473d, this.S, q0(), N());
        Context context = this.f100473d;
        FinderItem finderItem2 = this.f100478i;
        if (finderItem2 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        i1Var.f198469q = new com.tencent.mm.plugin.finder.view.h0(context, finderItem2, item, this.f100474e, this.f100481n, new n6(this));
        FinderItem finderItem3 = this.f100478i;
        if (finderItem3 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        i1Var.f198483x = new com.tencent.mm.plugin.finder.view.a0(item, finderItem3, this.f100473d, this.f100481n);
        i1Var.u();
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public int getCommentScene() {
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar;
        Context context = this.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        if (context instanceof MMFragmentActivity) {
            jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        } else {
            jzVar = null;
        }
        if (jzVar != null) {
            return jzVar.f126830m;
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public int h() {
        ArrayList arrayList = this.f100476g.f102602d;
        if (com.tencent.mm.sdk.platformtools.x8.L0(arrayList)) {
            return -1;
        }
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.y0 y0Var = (sf2.y0) next;
            if (y0Var.f355659d.d1() == 0) {
                if (!((y0Var.f355659d.D0().getExtFlag() & 1) > 0)) {
                    return i16;
                }
            }
            i16 = i17;
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public FinderItem i0() {
        FinderItem finderItem = this.f100478i;
        if (finderItem != null) {
            return finderItem;
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public boolean j() {
        FinderItem finderItem = this.f100478i;
        if (finderItem != null) {
            return finderItem.isSelfFeed();
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void j0(boolean z16) {
        tn2.n nVar = this.f100482o;
        if (nVar != null) {
            nVar.n().G(z16);
        }
    }

    public final int k0() {
        if (!j42.s.e(this.f100473d)) {
            return 0;
        }
        FinderItem finderItem = this.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        if (!finderItem.isChosenComment()) {
            return 0;
        }
        g7 g7Var = this.Y;
        return g7Var != null && g7Var.a() ? 1 : 0;
    }

    @Override // c65.b
    public void keep(c65.a p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f100477h.add(p06);
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x00d3, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x00d4, code lost:
    
        if (r14 != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:?, code lost:
    
        return false;
     */
    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l(sf2.y0 r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.b7.l(sf2.y0, boolean):boolean");
    }

    public final String l0(Context context, int i16) {
        FinderItem finderItem = this.f100478i;
        if (finderItem != null) {
            return j42.i0.t(finderItem.getFeedObject(), i16);
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void m(int i16) {
        ArrayList arrayList = this.f100476g.f102602d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "preloadPrevPage, onScrollIdle, firstVisiblePosition:" + i16 + ", dataList size:" + arrayList.size() + ", canPreloadPrev:" + this.G, null);
        if (this.M) {
            return;
        }
        if (!(i16 >= 0 && i16 < arrayList.size()) || i16 + 1 > a20.f118939a.n()) {
            return;
        }
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "preloadPrevPage return for teen mode.", null);
            return;
        }
        if (this.G) {
            this.G = false;
            M(true);
            pj0.t tVar = this.F;
            if (tVar != null) {
                tVar.b(new pj0.r(new i5(this), null, 2, null));
            }
        }
    }

    public final String m0(Context context, int i16) {
        FinderItem finderItem = this.f100478i;
        if (finderItem != null) {
            return j42.i0.u(finderItem.getFeedObject(), i16);
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }

    public final String n0(int i16) {
        Context context = this.f100473d;
        if (i16 == 0) {
            String string = context.getString(R.string.n90);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (i16 == 1) {
            String string2 = context.getString(R.string.n91);
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        if (i16 == 2) {
            String string3 = context.getString(R.string.n93);
            kotlin.jvm.internal.o.d(string3);
            return string3;
        }
        if (i16 != 3) {
            String string4 = context.getString(R.string.n90);
            kotlin.jvm.internal.o.d(string4);
            return string4;
        }
        String string5 = context.getString(R.string.n92);
        kotlin.jvm.internal.o.d(string5);
        return string5;
    }

    public final h47 o0() {
        return L() ? this.f100501x0 : h47.emFinderGetCommentListSortType_Default;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:406:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x03be  */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.tencent.mm.protobuf.g, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v45 */
    @Override // gj2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDetach() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 993
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.b7.onDetach():void");
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public HashSet p() {
        return this.X;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public boolean q() {
        FinderItem finderItem = this.f100478i;
        if (finderItem != null) {
            return finderItem.isChosenComment();
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }

    public final boolean q0() {
        return ((Boolean) ((oh5.n) this.U).getValue()).booleanValue();
    }

    public final void r0(int i16, List list, String str) {
        Context context = this.f100473d;
        String strM0 = m0(context, i16);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        com.tencent.mm.plugin.finder.viewmodel.component.az.f125793a.c(context, strM0, 1, new y4(this, i16, list, str));
    }

    public final void s0() throws JSONException {
        FinderCommentAdVideoView finderCommentAdVideoView = this.f100497v1;
        if (finderCommentAdVideoView != null) {
            finderCommentAdVideoView.v();
        }
        this.f100497v1 = null;
        fn2.c cVar = (fn2.c) ((oh5.n) this.W).getValue();
        ConcurrentHashMap concurrentHashMap = cVar.f231981a;
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            fn2.b bVar = (fn2.b) ((Map.Entry) it.next()).getValue();
            FinderAdCommentMediaReportStruct finderAdCommentMediaReportStruct = new FinderAdCommentMediaReportStruct();
            finderAdCommentMediaReportStruct.f53602d = finderAdCommentMediaReportStruct.b("FeedId", ah0.v.t(bVar.f231951a), true);
            finderAdCommentMediaReportStruct.f53603e = finderAdCommentMediaReportStruct.b("Aid", ah0.v.t(bVar.f231952b), true);
            finderAdCommentMediaReportStruct.f53604f = bVar.f231953c;
            finderAdCommentMediaReportStruct.f53605g = bVar.f231954d;
            finderAdCommentMediaReportStruct.f53606h = finderAdCommentMediaReportStruct.b("MediaUrl", bVar.f231955e, true);
            finderAdCommentMediaReportStruct.f53607i = 0L;
            finderAdCommentMediaReportStruct.f53608j = bVar.f231956f;
            finderAdCommentMediaReportStruct.f53609k = bVar.f231957g;
            finderAdCommentMediaReportStruct.f53610l = cVar.f231982b;
            finderAdCommentMediaReportStruct.f53611m = finderAdCommentMediaReportStruct.b("TraceId", bVar.f231958h, true);
            finderAdCommentMediaReportStruct.f53612n = bVar.f231959i;
            finderAdCommentMediaReportStruct.f53613o = bVar.f231960j;
            finderAdCommentMediaReportStruct.f53614p = bVar.f231961k;
            finderAdCommentMediaReportStruct.f53615q = bVar.f231962l;
            finderAdCommentMediaReportStruct.f53616r = bVar.f231963m;
            finderAdCommentMediaReportStruct.f53617s = bVar.f231964n;
            JSONArray jSONArray = new JSONArray();
            for (yt2 yt2Var : bVar.f231975y) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("waitMs", yt2Var.getInteger(2));
                    jSONObject.put("percent", yt2Var.getInteger(1));
                    jSONObject.put("type", yt2Var.getInteger(0));
                    jSONArray.put(jSONObject);
                } catch (Exception unused) {
                }
            }
            String string = jSONArray.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            finderAdCommentMediaReportStruct.f53618t = finderAdCommentMediaReportStruct.b("WaitingDetails", wk5.i0.r(string, ",", ";", false), true);
            finderAdCommentMediaReportStruct.f53619u = finderAdCommentMediaReportStruct.b("SvrIp", bVar.f231965o, true);
            finderAdCommentMediaReportStruct.f53620v = bVar.f231966p;
            finderAdCommentMediaReportStruct.f53621w = bVar.f231967q;
            finderAdCommentMediaReportStruct.f53622x = bVar.f231968r;
            finderAdCommentMediaReportStruct.f53623y = 0L;
            finderAdCommentMediaReportStruct.f53624z = bVar.f231969s;
            finderAdCommentMediaReportStruct.A = bVar.f231970t;
            finderAdCommentMediaReportStruct.B = bVar.f231971u;
            finderAdCommentMediaReportStruct.C = bVar.f231972v;
            finderAdCommentMediaReportStruct.D = 0L;
            finderAdCommentMediaReportStruct.k();
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Dg(finderAdCommentMediaReportStruct);
        }
        concurrentHashMap.clear();
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void u(View view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (i16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "onClickResendComment position:" + i16, null);
            return;
        }
        ld0 ld0Var = this.f100476g.f(i16).f355659d;
        if (ld0Var.field_state == -1) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            com.tencent.mm.plugin.finder.viewmodel.component.az.f125793a.c(this.f100473d, ld0Var.e1(), 1, new u4(ld0Var, this));
        }
    }

    public final void u0(long j16) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        RefreshLoadMoreLayout refreshLoadMoreLayout2;
        boolean z16;
        androidx.recyclerview.widget.c2 adapter;
        com.tencent.mm.plugin.finder.view.kk kkVar;
        tn2.n nVar = this.f100482o;
        if (nVar != null) {
            FinderCommentDrawer finderCommentDrawerK = nVar.k();
            com.tencent.mm.plugin.finder.view.v4 v4Var = FinderCommentDrawer.V;
            long j17 = finderCommentDrawerK.blinkDuration;
            finderCommentDrawerK.refCommentId = j16;
            finderCommentDrawerK.blinkRefComment = true;
            finderCommentDrawerK.blinkDuration = j17;
            b7 b7Var = finderCommentDrawerK.presenter;
            if (b7Var != null) {
                tn2.n nVar2 = b7Var.f100482o;
                RefreshLoadMoreLayout refreshLoadMoreLayoutS = nVar2 != null ? nVar2.s() : null;
                RecyclerView recyclerView = refreshLoadMoreLayoutS != null ? refreshLoadMoreLayoutS.getRecyclerView() : null;
                tn2.n nVar3 = b7Var.f100482o;
                FinderCommentFooter finderCommentFooterN = nVar3 != null ? nVar3.n() : null;
                b7Var.R.clear();
                b7Var.S = false;
                if (finderCommentFooterN != null) {
                    FinderItem finderItem = b7Var.f100478i;
                    if (finderItem == null) {
                        kotlin.jvm.internal.o.o("feedObj");
                        throw null;
                    }
                    refreshLoadMoreLayout = refreshLoadMoreLayoutS;
                    finderCommentFooterN.F(finderItem.getFeedObject().getId(), 0L);
                } else {
                    refreshLoadMoreLayout = refreshLoadMoreLayoutS;
                }
                if (finderCommentFooterN != null) {
                    finderCommentFooterN.r(false);
                }
                int iJ = b7Var.J();
                FinderItem finderItem2 = b7Var.f100478i;
                if (finderItem2 == null) {
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                finderItem2.setCommentCount(iJ);
                cl2.k kVar = cl2.k.f24702a;
                FinderItem finderItem3 = b7Var.f100478i;
                if (finderItem3 == null) {
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                kVar.n(finderItem3, cl2.j.f24692d);
                FinderCommentEditText finderCommentEditTextD0 = b7Var.d0();
                if (finderCommentEditTextD0 != null) {
                    finderCommentEditTextD0.setText((CharSequence) null);
                }
                FinderCommentEditText finderCommentEditTextD02 = b7Var.d0();
                if (finderCommentEditTextD02 != null) {
                    ((HashMap) finderCommentEditTextD02.pastedList).clear();
                }
                tn2.n nVar4 = b7Var.f100482o;
                if (nVar4 != null && (kkVar = nVar4.C) != null) {
                    kkVar.dismiss();
                }
                com.tencent.mm.plugin.finder.view.z1 z1Var = b7Var.f100493t1;
                if (z1Var != null) {
                    z1Var.dismiss();
                }
                com.tencent.mm.plugin.finder.view.vg vgVar = b7Var.f100495u1;
                if (vgVar != null) {
                    vgVar.dismiss();
                }
                b7Var.T = null;
                com.tencent.mm.plugin.finder.feed.model.y yVar = b7Var.f100476g;
                yVar.f102600b = j16;
                ArrayList arrayList = yVar.f102602d;
                arrayList.clear();
                sf2.z0 z0Var = yVar.f102601c;
                if (z0Var != null) {
                    yVar.f102601c = z0Var;
                    arrayList.add(z0Var);
                }
                if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
                b7Var.A = j16;
                b7Var.B = true;
                b7Var.C = j17;
                b7Var.f100490s = null;
                b7Var.A0(j16 != 0);
                b7Var.y0(true);
                b7Var.G = j16 != 0;
                b7Var.H = true;
                b7Var.K = false;
                boolean zIsTeenMode = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
                if (b7Var.M || zIsTeenMode) {
                    RefreshLoadMoreLayout refreshLoadMoreLayout3 = refreshLoadMoreLayout;
                    if (refreshLoadMoreLayout3 != null) {
                        refreshLoadMoreLayout3.setEnableLoadMore(false);
                    }
                    tn2.n nVar5 = b7Var.f100482o;
                    if (nVar5 != null) {
                        nVar5.h(false);
                    }
                    tn2.n nVar6 = b7Var.f100482o;
                    if (nVar6 != null) {
                        nVar6.k().l(true);
                    }
                } else {
                    if (refreshLoadMoreLayout == null) {
                        refreshLoadMoreLayout2 = refreshLoadMoreLayout;
                        z16 = true;
                    } else {
                        refreshLoadMoreLayout2 = refreshLoadMoreLayout;
                        z16 = true;
                        refreshLoadMoreLayout2.setEnableLoadMore(true);
                    }
                    if (refreshLoadMoreLayout2 != null) {
                        refreshLoadMoreLayout2.setLimitTopRequest(-1);
                    }
                    tn2.n nVar7 = b7Var.f100482o;
                    if (nVar7 != null) {
                        nVar7.h(z16);
                    }
                }
                tn2.n nVar8 = b7Var.f100482o;
                if (nVar8 != null) {
                    nVar8.u();
                }
                if (!b7Var.f100503y && !b7Var.M) {
                    t0(b7Var, true, 2, 0, 4, null);
                    tn2.n nVar9 = b7Var.f100482o;
                    if (nVar9 != null) {
                        nVar9.B();
                    }
                }
                b7Var.R();
            }
        }
    }

    public final void v0() throws XmlPullParserException, JSONException, IOException {
        LinkedList list;
        String string;
        NativeInfo native_info;
        String necessary_params;
        tn2.n nVar = this.f100482o;
        oh5.f0 f0Var = null;
        ViewGroup viewGroup = nVar != null ? nVar.f366025i : null;
        a20 a20Var = a20.f118939a;
        oh5.g gVar = a20.L9;
        ((o32.g) ((oh5.n) gVar).getValue()).j();
        if (this.f100498w == null || viewGroup == null || !((Boolean) ((o32.g) ((oh5.n) gVar).getValue()).p()).booleanValue() || L()) {
            Object[] objArr = new Object[4];
            int size = 0;
            objArr[0] = Boolean.valueOf(viewGroup != null);
            objArr[1] = ((o32.g) ((oh5.n) gVar).getValue()).p();
            ot0 ot0Var = this.f100484p0;
            if (ot0Var != null && (list = ot0Var.getList(0)) != null) {
                size = list.size();
            }
            objArr[2] = Integer.valueOf(size);
            objArr[3] = ((o32.g) ((oh5.n) a20.M9).getValue()).p();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "title wording hide layout %b recommendSearch %b sortTypeSize %d sort %b", objArr);
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "title wording show", null);
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            viewGroup.setVisibility(8);
            return;
        }
        z2 z2Var = this.f100498w;
        pt0 pt0Var = z2Var != null ? z2Var.f105357c : null;
        if (pt0Var != null && (string = pt0Var.getString(0)) != null) {
            viewGroup.setVisibility(0);
            TextView textView = (TextView) viewGroup.findViewById(R.id.sad);
            Context context = this.f100473d;
            textView.setHighlightColor(context.getResources().getColor(R.color.a9e));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            tn2.n nVar2 = this.f100482o;
            if (nVar2 != null) {
                nVar2.k().k(textView);
            }
            LinkedList list2 = pt0Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getSearch_keyword_info(...)");
            x5 x5Var = new x5(this);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "createSearchContentSpan, strXml: " + string + ", keyWord: " + list2.size(), null);
            ArrayList arrayList = new ArrayList();
            String strRb = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Rb(string, list2, arrayList);
            if (strRb == null) {
                strRb = "";
            }
            String str = strRb;
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            textView.setText(((dz0.d2) ((dz0.pa) mVarC)).Ta("", str, arrayList, null, x5Var));
            LinkedList<ft0> list3 = pt0Var.getList(1);
            if (list3 != null) {
                for (ft0 ft0Var : list3) {
                    fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
                    FinderItem finderItem = this.f100478i;
                    if (finderItem == null) {
                        kotlin.jvm.internal.o.o("feedObj");
                        throw null;
                    }
                    FinderObject feedObject = finderItem.getFeedObject();
                    z2 z2Var2 = this.f100498w;
                    f3Var.xf(al2VarJ3, false, ft0Var, feedObject, z2Var2 != null ? z2Var2.f105355a : null, z2Var2 != null ? Long.valueOf(z2Var2.f105356b) : null);
                    String string2 = ft0Var.getString(1);
                    if (!(string2 == null || string2.length() == 0)) {
                        String string3 = ft0Var.getString(4);
                        if (!(string3 == null || string3.length() == 0)) {
                            y42.t2 t2Var = y42.t2.f429717a;
                            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) ft0Var.getCustom(2);
                            if (((sb0.w1) ((mh4.v0) bv4.n0.c(mh4.v0.class))).ma() && finderJumpInfo != null && (native_info = finderJumpInfo.getNative_info()) != null && (necessary_params = native_info.getNecessary_params()) != null) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("necessaryParams", necessary_params);
                                    ((sb0.w1) ((mh4.v0) bv4.n0.c(mh4.v0.class))).Ma(1014, 14, jSONObject);
                                } catch (JSONException e16) {
                                    com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", e16.getMessage(), null);
                                }
                            }
                        }
                    }
                }
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void w(View view, sf2.y0 item) {
        e30 e30Var;
        LinkedList list;
        e30 e30Var2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        LinkedList linkedListV0 = item.f355659d.V0();
        String string = (linkedListV0 == null || (e30Var2 = (e30) ph5.n0.X(linkedListV0)) == null) ? null : e30Var2.getString(0);
        if (string == null || string.length() == 0) {
            z20 z20VarE0 = item.f355659d.E0();
            e30Var = (z20VarE0 == null || (list = z20VarE0.getList(1)) == null) ? null : (e30) ph5.n0.X(list);
        } else {
            LinkedList linkedListV02 = item.f355659d.V0();
            e30Var = linkedListV02 != null ? (e30) ph5.n0.X(linkedListV02) : null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "click localImage", null);
        }
        if (e30Var == null) {
            return;
        }
        Intent intent = new Intent();
        String string2 = e30Var.getString(0);
        String string3 = e30Var.getString(1);
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((q32.a) ((oh5.n) a20.Ea).getValue()).p()).booleanValue()) {
            string2 = Uri.parse(e30Var.getString(0)).buildUpon().clearQuery().toString() + "-failedTest";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(e30Var.getString(7));
        String string4 = e30Var.getString(8);
        if (string4 == null) {
            string4 = "";
        }
        sb6.append(string4);
        String string5 = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(string2);
        sb7.append(string3 == null ? "" : string3);
        intent.putExtra("nowUrl", sb7.toString());
        intent.putExtra("thumbUrl", string5);
        String[] strArr = new String[1];
        StringBuilder sb8 = new StringBuilder();
        sb8.append(string2);
        sb8.append(string3 != null ? string3 : "");
        strArr[0] = sb8.toString();
        intent.putExtra("urlList", strArr);
        intent.putExtra("isFromWebView", false);
        intent.putExtra("ShowIndicator", false);
        intent.putExtra("BottomSheetStyle", 0);
        intent.putExtra("FinderScene", 1);
        intent.putExtra("FinderCommentId", item.f355659d.y0());
        intent.putExtra("FinderFeedId", item.f355659d.field_feedId);
        intent.putExtra("FinderRawUrl", string2);
        intent.putExtra("FinderUrlToken", string3);
        Context context = this.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        intent.putExtra("key_ref_comment_scene", al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
        intent.putExtra("key_click_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        intent.putExtra("key_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        intent.putExtra("KEY_FINDER_OPEN_CONTEXT_HASH", context.hashCode());
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).tg(pp2.d5.f329420d, true);
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i16 = rect.left;
        int i17 = rect.top;
        int iK = is4.a.k(context);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "doPreviewImg left %d, top %d, w %d, h %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(iWidth), Integer.valueOf(iHeight));
        intent.putExtra("img_gallery_width", iWidth).putExtra("img_gallery_height", iHeight).putExtra("img_gallery_left", i16).putExtra("img_gallery_top", i17);
        if (iWidth > 0 && iHeight > 0 && iHeight < iK) {
            intent.putExtra("shouldRunDragAnimation", true);
        }
        intent.putExtra("img_gallery_width", iWidth);
        view.postDelayed(new r4(view), 400L);
        oq4.l.j(context, "subapp", ".ui.gallery.GestureGalleryUI", intent, null);
        tn2.n nVar = this.f100482o;
        if (nVar == null) {
            return;
        }
        nVar.B = view;
    }

    public final void w0(int i16) {
        RecyclerView recyclerView;
        tn2.n nVar = this.f100482o;
        if (nVar == null || (recyclerView = nVar.k().getRecyclerView()) == null) {
            return;
        }
        if (i16 >= 0 && i16 < this.f100476g.f102602d.size()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter", "scrollToAndBlink", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter", "scrollToAndBlink", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            d(i16);
        }
    }

    public void x(sf2.y0 item, boolean z16) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f100507z1 = z16 ? item : null;
        Runnable runnableC0 = C0();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        k32.w wVar = k32.w.f286066e;
        long itemId = item.getItemId();
        ld0 ld0Var = item.f355659d;
        long j16 = ld0Var.field_feedId;
        String str = ld0Var.field_objectNonceId;
        if (str == null) {
            str = "";
        }
        wVar.t(itemId, j16, str, true, new a3(this, runnableC0, item, z16));
    }

    /* JADX WARN: Removed duplicated region for block: B:268:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x0() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.b7.x0():void");
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public void y(int i16) {
        ArrayList arrayList = this.f100476g.f102602d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "preloadNextPage, onScrollIdle, lastVisiblePosition:" + i16 + ", dataList size:" + arrayList.size() + ", canPreload:" + this.H, null);
        if (i16 < 0 || i16 >= arrayList.size() || arrayList.size() - i16 > a20.f118939a.n() || this.M) {
            return;
        }
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "preloadNextPage return for teen mode.", null);
            return;
        }
        if (this.H) {
            this.H = false;
            pj0.t tVar = this.F;
            if (tVar != null) {
                tVar.b(new pj0.r(new f5(this), null, 2, null));
            }
        }
    }

    public final void y0(boolean z16) {
        this.f100494u = z16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "set downContinue " + z16, null);
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (holder.getItemViewType() == 3 || holder.getItemViewType() == 4 || this.D) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "onItemClick position:" + i16, null);
        if (i16 < 0) {
            return;
        }
        sf2.y0 y0VarF = this.f100476g.f(i16);
        if ((y0VarF.f355672t && ((FinderCollapsibleTextView) holder.n(R.id.c6d)).h()) || !y0VarF.f355659d.h1() || y0VarF.f355659d.r1()) {
            return;
        }
        FinderContact author_contact = y0VarF.f355659d.D0().getAuthor_contact();
        if ((author_contact == null || (author_contact.getUser_flag() & 4) == 0) ? false : true) {
            String strA = com.tencent.mm.ui.n2.a("wxid_wi_1d142z0zdj03");
            if (strA == null) {
                strA = "";
            }
            ((bw.d0) ((bw.m1) bv4.n0.c(bw.m1.class))).Fa(this.f100473d, "wxid_wi_1d142z0zdj03", 5, strA, new w4(this, b32.d.j("wxid_wi_1d142z0zdj03"), y0VarF, view));
            return;
        }
        tn2.n nVar = this.f100482o;
        if (nVar != null) {
            FinderCommentFooter finderCommentFooterN = nVar.n();
            int i17 = this.f100481n;
            finderCommentFooterN.l(i17, y0VarF.f355659d, i17 == 2);
        }
        D0(view);
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.NPresenter
    public sf2.y0 z(long j16) {
        com.tencent.mm.plugin.finder.feed.model.y yVar = this.f100476g;
        Object obj = null;
        if (j16 == 0) {
            yVar.getClass();
            return null;
        }
        Iterator it = yVar.f102602d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((sf2.y0) next).f355659d.y0() == j16) {
                obj = next;
                break;
            }
        }
        return (sf2.y0) obj;
    }

    public void z0(sf2.y0 item, boolean z16) {
        kotlin.jvm.internal.o.g(item, "item");
        if (z16) {
            CommentDrawerContract.NPresenter.a0(this, this.f100473d, item, 2, null, 8, null);
            return;
        }
        Iterator it = this.f100476g.f102602d.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (j42.x.c(((sf2.y0) it.next()).f355659d.I0())) {
                break;
            } else {
                i16++;
            }
        }
        if (!(i16 != -1)) {
            CommentDrawerContract.NPresenter.a0(this, this.f100473d, item, 1, null, 8, null);
            return;
        }
        Context context = this.f100473d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        i1Var.f198461i = a6.f100377d;
        i1Var.f198469q = new b6(this, item);
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.ag3, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.ob5)).setText(viewInflate.getContext().getResources().getString(R.string.m9w));
        i1Var.r(viewInflate, false);
        i1Var.u();
    }
}
