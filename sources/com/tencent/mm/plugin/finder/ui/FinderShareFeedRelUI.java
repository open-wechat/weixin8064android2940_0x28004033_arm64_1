package com.tencent.mm.plugin.finder.ui;

import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedContactChangeEvent;
import com.tencent.mm.autogen.events.FinderIpcResultEvent;
import com.tencent.mm.autogen.events.OnEnterFinderFullscreenEvent;
import com.tencent.mm.autogen.events.OnExitFinderFullscreenEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.bu;
import com.tencent.mm.plugin.finder.viewmodel.component.cz;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.mw;
import com.tencent.mm.plugin.finder.viewmodel.component.qy;
import com.tencent.mm.plugin.finder.viewmodel.component.sr;
import com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.shadow.core.common.HostConstants;
import dl.om;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONArray;
import wq4.dl2;
import wq4.el2;
import wq4.hh0;
import wq4.lk2;
import wq4.lu2;
import wq4.st2;
import wq4.ws3;
import wq4.xm2;
import x52.nl;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedSupportSlideUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderFeedShareRelativeListLoader;", "Lcom/tencent/mm/plugin/finder/feed/v8;", "Lcom/tencent/mm/plugin/finder/ui/zk;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public class FinderShareFeedRelUI extends FinderLoaderFeedSupportSlideUI<FinderFeedShareRelativeListLoader, com.tencent.mm.plugin.finder.feed.v8, zk> {

    /* renamed from: a2 */
    public static pp2.m4 f121121a2;
    public zk A;
    public com.tencent.mm.plugin.finder.feed.v8 B;
    public FinderFeedShareRelativeListLoader C;
    public boolean C1;
    public String D1;
    public int E1;
    public FeedContactChangeEvent F1;
    public FinderContact G1;
    public FinderObject H1;
    public int I;
    public IListener I1;
    public com.tencent.mm.plugin.finder.feed.s9 J1;
    public boolean K1;
    public boolean M1;
    public pp2.m4 Q1;
    public boolean R1;
    public BaseFinderFeed S;
    public boolean S1;
    public View T;
    public boolean T1;
    public long U;
    public int U1;
    public BaseFinderFeed V1;
    public long W;
    public FinderItem W1;

    /* renamed from: p0 */
    public long f121124p0;

    /* renamed from: q1 */
    public String f121126q1;

    /* renamed from: r1 */
    public ws3 f121127r1;

    /* renamed from: s1 */
    public String f121128s1;

    /* renamed from: t1 */
    public xm2 f121129t1;

    /* renamed from: u1 */
    public String f121130u1;

    /* renamed from: v1 */
    public String f121131v1;

    /* renamed from: w1 */
    public long f121132w1;

    /* renamed from: x0 */
    public boolean f121133x0;

    /* renamed from: x1 */
    public String f121134x1;

    /* renamed from: y0 */
    public String f121135y0;

    /* renamed from: z */
    public final String f121137z = "Finder.FinderShareFeedRelUI";
    public final oh5.g D = oh5.h.a(new oi(this));
    public final oh5.g E = oh5.h.a(new ni(this));
    public final oh5.g F = oh5.h.a(new nh(this));
    public final oh5.g G = oh5.h.a(new xi(this));
    public final oh5.g H = oh5.h.a(new qi(this));

    /* renamed from: J */
    public int f121122J = 2;
    public final int K = 2;
    public String L = "";
    public final oh5.g M = oh5.h.a(new kh(this));
    public final oh5.g N = oh5.h.a(new sh(this));
    public final oh5.g P = oh5.h.a(new lh(this));
    public final oh5.g Q = oh5.h.a(new mh(this));
    public final boolean R = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
    public String V = "";
    public String X = "";
    public boolean Y = true;
    public String Z = "";

    /* renamed from: l1 */
    public String f121123l1 = "";

    /* renamed from: p1 */
    public String f121125p1 = "";

    /* renamed from: y1 */
    public String f121136y1 = "";

    /* renamed from: z1 */
    public final ConcurrentHashMap f121138z1 = new ConcurrentHashMap();
    public final oh5.g A1 = oh5.h.a(new si(this));
    public final oh5.g B1 = oh5.h.a(new yi(this));
    public String L1 = "";
    public final oh5.g N1 = oh5.h.a(ri.f122052d);
    public final oh5.g O1 = oh5.h.a(new fh(this));
    public final oh5.g P1 = oh5.h.a(new ti(this));
    public int X1 = -1;
    public final h42.d Y1 = new rh(this);
    public String Z1 = "";

    public static final void l7(FinderShareFeedRelUI finderShareFeedRelUI, int i16) {
        AppCompatActivity context = finderShareFeedRelUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        finderShareFeedRelUI.Z1 = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a.k(i16, jzVar != null ? jzVar.J3() : null, finderShareFeedRelUI.Z1);
    }

    public static final void m7(FinderShareFeedRelUI finderShareFeedRelUI) {
        com.tencent.mm.plugin.finder.feed.v8 v8Var = finderShareFeedRelUI.B;
        if (v8Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView = v8Var.getRecyclerView();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager == null) {
            return;
        }
        recyclerView.post(new jh(finderShareFeedRelUI, finderLinearLayoutManager, recyclerView));
    }

    public static final BaseFinderFeed n7(FinderShareFeedRelUI finderShareFeedRelUI, int i16) {
        if (i16 < 0) {
            finderShareFeedRelUI.getClass();
        } else if (i16 < finderShareFeedRelUI.u7().getSize()) {
            sf2.j5 j5Var = (sf2.j5) finderShareFeedRelUI.u7().get(i16);
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                if (baseFinderFeed.getFeedObject().getMediaType() != 10001) {
                    return baseFinderFeed;
                }
            }
        }
        return null;
    }

    public final boolean A7(FinderContact finderContact) {
        String username;
        b32.g gVar = b32.h.f11556a;
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        return b32.g.h(gVar, username, null, false, false, 14, null);
    }

    public final void B7(long j16, boolean z16) {
        di5.l lVar;
        to2.e2 e2VarF3 = ((to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class)).F3(j16, false);
        if (e2VarF3 != null) {
            pp2.g4 g4Var = new pp2.g4(ah0.v.t(j16), e2VarF3.f366204d, z16, e2VarF3.f366205e);
            ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.finder.assist.a5.f96518a;
            String token = this.f121136y1;
            kotlin.jvm.internal.o.g(token, "token");
            com.tencent.mm.sdk.platformtools.m2.j("FinderOpenFinderViewCallbackMgr", "token " + token + " feedId: " + g4Var.f329458a + " playbackTime: " + g4Var.f329459b + " isPause: " + g4Var.f329460c + " playbackRate: " + g4Var.f329461d, null);
            WeakReference weakReference = (WeakReference) com.tencent.mm.plugin.finder.assist.a5.f96518a.get(token);
            if (weakReference == null || (lVar = (di5.l) weakReference.get()) == null) {
                return;
            }
            lVar.invoke(g4Var);
        }
    }

    public final void C7() {
        if (this.I == 13) {
            r7().f429266d.setVisibility(8);
            if (getMMTitle() != null) {
                ((TextView) ((oh5.n) this.f103672x).getValue()).setText(getMMTitle());
            }
        }
    }

    public final void D7(FinderContact finderContact) {
        if (!this.C1 || finderContact == null) {
            return;
        }
        String username = finderContact.getUsername();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (com.tencent.mm.sdk.platformtools.x8.D0(username, np2.c.e(context)) || !((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg()) {
            return;
        }
        boolean zA7 = A7(finderContact);
        addTextOptionMenu(1, v7(zA7), new ui(this), null, zA7 ? com.tencent.mm.ui.xa.FEED_UNFOLLOW : com.tencent.mm.ui.xa.FEED_FOLLOW);
        this.E1 = zA7 ? 2 : 1;
    }

    public final void E7(boolean z16) {
        View viewFindViewById = findViewById(R.id.mst);
        if (viewFindViewById != null) {
            if (z16) {
                View viewFindViewById2 = findViewById(R.id.mst);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            View viewFindViewById3 = findViewById(R.id.mst);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (((Number) nl.f420402a.e().p()).intValue() != 1 || this.T1) {
                return;
            }
            viewFindViewById.post(new gh(this));
            this.T1 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F7(boolean r11) {
        /*
            r10 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "showRetryTips ifShow:"
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = r10.f121137z
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            r0 = 2131317571(0x7f095343, float:1.8253655E38)
            android.view.View r0 = r10.findViewById(r0)
            if (r0 == 0) goto Ldc
            r9 = 0
            if (r11 == 0) goto L98
            java.lang.String r11 = r10.D1
            r1 = 1
            if (r11 == 0) goto L2e
            int r11 = r11.length()
            if (r11 != 0) goto L2c
            goto L2e
        L2c:
            r11 = r9
            goto L2f
        L2e:
            r11 = r1
        L2f:
            if (r11 == 0) goto L45
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r11 = r10.S
            if (r11 == 0) goto L42
            com.tencent.mm.plugin.finder.storage.FinderItem r11 = r11.getFeedObject()
            if (r11 == 0) goto L42
            boolean r11 = r11.isMemberFeed()
            if (r11 != r1) goto L42
            goto L43
        L42:
            r1 = r9
        L43:
            if (r1 == 0) goto L4d
        L45:
            com.tencent.mm.plugin.finder.ui.vi r11 = new com.tencent.mm.plugin.finder.ui.vi
            r11.<init>(r10)
            ah0.v.V(r11)
        L4d:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            r11.add(r1)
            java.util.Collections.reverse(r11)
            java.lang.Object[] r2 = r11.toArray()
            java.lang.String r3 = "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI"
            java.lang.String r4 = "showRetryTips"
            java.lang.String r5 = "(Z)V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            r1 = r0
            ie0.a.d(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r11 = r11.get(r9)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            r0.setVisibility(r11)
            java.lang.String r2 = "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI"
            java.lang.String r3 = "showRetryTips"
            java.lang.String r4 = "(Z)V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setVisibility"
            java.lang.String r7 = "(I)V"
            r1 = r0
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)
            com.tencent.mm.plugin.finder.ui.wi r11 = new com.tencent.mm.plugin.finder.ui.wi
            r11.<init>(r10, r0)
            r0.setOnClickListener(r11)
            goto Ldc
        L98:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            r1 = 8
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r11.add(r1)
            java.util.Collections.reverse(r11)
            java.lang.Object[] r2 = r11.toArray()
            java.lang.String r3 = "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI"
            java.lang.String r4 = "showRetryTips"
            java.lang.String r5 = "(Z)V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            r1 = r0
            ie0.a.d(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r11 = r11.get(r9)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            r0.setVisibility(r11)
            java.lang.String r2 = "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI"
            java.lang.String r3 = "showRetryTips"
            java.lang.String r4 = "(Z)V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setVisibility"
            java.lang.String r7 = "(I)V"
            r1 = r0
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI.F7(boolean):void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        oh5.g gVar = this.Q;
        return ((Number) ((oh5.n) gVar).getValue()).intValue() != 0 ? ((Number) ((oh5.n) gVar).getValue()).intValue() : t7();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI
    public BaseFinderFeedLoader d7() {
        return u7();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent event) {
        sk2.h0 h0Var;
        kotlin.jvm.internal.o.g(event, "event");
        d05.z zVar = d05.z.f207384a;
        sk2.m mVar = (sk2.m) zVar.a(this).e(sk2.m.class);
        boolean z16 = false;
        if (mVar != null) {
            View view = mVar.f356979e;
            if (view != null && view.getVisibility() == 0) {
                int action = event.getAction();
                if (action == 0) {
                    mVar.f356993t = event.getY();
                } else if (action == 1) {
                    float y16 = event.getY() - mVar.f356993t;
                    View view2 = mVar.f356979e;
                    if (view2 != null && view2.getVisibility() == 0 && y16 > 0.0f && y16 > mVar.f356994u) {
                        sk2.j.C3(mVar, is4.a.b(mVar.getContext(), 80), 300L, 0.0f, 4, null);
                    }
                }
            }
        }
        sk2.f0 f0Var = (sk2.f0) zVar.a(this).e(sk2.f0.class);
        if (f0Var != null) {
            f0Var.Q3(event);
        }
        if (((Boolean) a20.f118939a.p0().p()).booleanValue() && (h0Var = (sk2.h0) zVar.a(this).e(sk2.h0.class)) != null) {
            h0Var.Q3(event);
        }
        sk2.e eVar = (sk2.e) zVar.a(this).e(sk2.e.class);
        if (eVar != null) {
            View view3 = eVar.f356979e;
            if (view3 != null && view3.getVisibility() == 0) {
                z16 = true;
            }
            if (z16) {
                int action2 = event.getAction();
                if (action2 == 0) {
                    eVar.f356957x = event.getY();
                } else if (action2 == 1) {
                    float y17 = event.getY() - eVar.f356957x;
                    if (y17 > 0.0f && y17 > eVar.f356958y) {
                        eVar.O3();
                    }
                }
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI
    public com.tencent.mm.plugin.finder.feed.ji e7() {
        zk zkVar = this.A;
        if (zkVar != null) {
            return zkVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        String string;
        zk zkVar = this.A;
        if (zkVar != null && zkVar.f122335x0) {
            setResult(-1);
        }
        super.finish();
        wl2.w wVar = (wl2.w) d05.z.f207384a.a(this).a(wl2.w.class);
        if (wVar.f393449e != null) {
            lu2 lu2Var = new lu2();
            lu2Var.set(0, Integer.valueOf(wVar.f393454m));
            wl2.q qVar = wVar.f393450f;
            if (qVar != null) {
                string = qVar.f393441i.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
            } else {
                string = "";
            }
            lu2Var.set(1, string);
            com.tencent.mm.sdk.platformtools.m2.j(wVar.f393448d, "doCallback " + lu2Var.getInteger(0) + ", " + lu2Var.getString(1), null);
            pp2.m4 m4Var = wl2.p.f393432a;
            if (m4Var != null) {
                m4Var.a(lu2Var);
            }
            wl2.p.f393432a = null;
        } else {
            pp2.m4 m4Var2 = wl2.p.f393432a;
            if (m4Var2 != null) {
                m4Var2.a(new lu2());
            }
        }
        wl2.p.f393432a = null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b91;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI
    public void h7() {
        FinderItem feedObject;
        h42.c cVarO0;
        h42.c cVarO02;
        h42.c cVarO03;
        r7().f429265c.setVisibility(8);
        z7();
        s7().v0(this.K, getA(), new ei(this));
        fz fzVar = jz.f126821y1;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVarF = fzVar.f(context);
        if (jzVarF != null && (cVarO03 = pp2.k9.O0(jzVarF, 0, 1, null)) != null) {
            cVarO03.a(s7());
        }
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        jz jzVarF2 = fzVar.f(context2);
        if (jzVarF2 != null && (cVarO02 = pp2.k9.O0(jzVarF2, 0, 1, null)) != null) {
            cVarO02.a(this.Y1);
        }
        oh5.g gVar = this.N;
        pp2.i7 i7Var = (pp2.i7) ((oh5.n) gVar).getValue();
        fi fiVar = new fi(this);
        com.tencent.mm.plugin.finder.feed.v8 v8Var = this.B;
        if (v8Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).x0(fiVar, v8Var.getRecyclerView());
        AppCompatActivity context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        jz jzVarF3 = fzVar.f(context3);
        if (jzVarF3 != null && (cVarO0 = pp2.k9.O0(jzVarF3, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) ((pp2.i7) ((oh5.n) gVar).getValue());
            e4Var.getClass();
            cVarO0.a(e4Var);
        }
        r7().f429268f.setVisibility(0);
        r7().f429264b.setOnClickListener(new gi(this));
        r7().f429265c.setOnClickListener(new hi(this));
        r7().f429269g.setVisibility(8);
        r7().f429266d.setVisibility(0);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1024 | 256);
        getWindow().setStatusBarColor(0);
        getController().W0(this, getResources().getColor(R.color.a9e));
        com.tencent.mm.ui.t0.a(this, false);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        r7().f429268f.setPadding(0, com.tencent.mm.ui.nk.h(this), 0, 0);
        C7();
        if (this.I == 13) {
            ((TextView) ((oh5.n) this.f103672x).getValue()).setVisibility(0);
        }
        getController().O0(true);
        setNavigationbarColor(-16777216);
        ((y32.o0) ((oh5.n) this.P1).getValue()).f429277b.setBackgroundColor(getResources().getColor(R.color.rk));
        View viewFindViewById = findViewById(R.id.mta);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(getResources().getColor(R.color.rk));
        }
        if (w7() == 22) {
            setMMTitle(R.string.f2g);
            View viewFindViewById2 = findViewById(R.id.aa4);
            if (viewFindViewById2 instanceof WeImageView) {
                WeImageView weImageView = (WeImageView) viewFindViewById2;
                weImageView.setImageResource(R.raw.icons_outlined_close);
                weImageView.setIconColor(getResources().getColor(R.color.ud));
            }
        }
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Xe();
        if (o7()) {
            r7().f429271i.setVisibility(0);
            FrameLayout personalCenterContainer = r7().f429271i;
            kotlin.jvm.internal.o.f(personalCenterContainer, "personalCenterContainer");
            j42.o0.e(personalCenterContainer, "person_center_head", 0, 0, false, true, null, new ii(this), 46, null);
            r7().f429270h.setOnClickListener(new ji(this));
            androidx.lifecycle.j0 j0Var = com.tencent.mm.plugin.finder.extension.reddot.k9.f99876p;
            AppCompatActivity context4 = getContext();
            kotlin.jvm.internal.o.f(context4, "getContext(...)");
            ah0.v.x(j0Var, context4, new ki(this));
        }
        WeImageView weImageView2 = (WeImageView) findViewById(R.id.aa4);
        if (weImageView2 != null) {
            weImageView2.setIconColor(getResources().getColor(R.color.u4));
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderShareFeedRelUI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "FinderShareFeedRelUI");
        if (getIntent().getBooleanExtra("key_from_topstory", false)) {
            StringBuilder sb6 = new StringBuilder("setCgiPolicyFinder for topstory, contextId:");
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            sb6.append(fx1.b.c());
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.j(this.f121137z, sb6.toString(), null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderWatchLaterTimelineUI);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "FinderWatchLaterTimelineUI");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(this, 12, 1, true);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, x61.r0.CTRL_INDEX, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new li(this));
        sk2.u uVar = (sk2.u) d05.z.f207384a.a(this).a(sk2.u.class);
        com.tencent.mm.plugin.finder.feed.v8 v8Var2 = this.B;
        if (v8Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        uVar.F3(v8Var2.getRecyclerView(), u7());
        String str = this.D1;
        if (str == null || str.length() == 0) {
            BaseFinderFeed baseFinderFeed = this.S;
            if (!((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || !feedObject.isMemberFeed()) ? false : true)) {
                return;
            }
        }
        ah0.v.V(new mi(this));
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI
    public boolean i7() {
        return super.i7() || o7();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set setC = ph5.p1.c(com.tencent.mm.plugin.finder.viewmodel.component.hh.class, com.tencent.mm.plugin.finder.viewmodel.component.di.class, FinderBulletUIC.class, FinderSpeedControlUIC.class, qy.class, wl2.w.class, j70.class, com.tencent.mm.plugin.finder.viewmodel.component.n2.class, cz.class, f73.n.class, dj2.h.class, xo2.m.class, com.tencent.mm.plugin.finder.viewmodel.component.pg.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.k6.class)), bu.class, sk2.u.class, sr.class, sk2.f0.class, sk2.h0.class, sk2.e.class, com.tencent.mm.plugin.finder.viewmodel.component.f4.class, com.tencent.mm.plugin.finder.viewmodel.component.y7.class, com.tencent.mm.plugin.finder.viewmodel.component.z7.class, mw.class, com.tencent.mm.plugin.finder.viewmodel.component.jf.class, com.tencent.mm.plugin.finder.viewmodel.component.ni.class, wl2.b.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.s8.class)), bj2.g.class);
        if (w7() == 15 || t7() == 25 || t7() == 38) {
            setC.add(com.tencent.mm.plugin.finder.viewmodel.component.xc.class);
        }
        return setC;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI
    public void k7() {
        super.k7();
        if (o7()) {
            r7().f429271i.setVisibility(0);
        } else {
            r7().f429271i.setVisibility(8);
        }
    }

    public final boolean o7() {
        boolean zXe = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Xe();
        boolean zIsTeenMode = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
        a20 a20Var = a20.f118939a;
        return (!((Boolean) ((o32.g) ((oh5.n) a20.Vb).getValue()).p()).booleanValue() || zXe || zIsTeenMode) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x009f  */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBackPressed() {
        /*
            r7 = this;
            boolean r0 = r7.W6()
            if (r0 == 0) goto L7
            return
        L7:
            java.util.HashSet r0 = r7.getUiComponents()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            com.tencent.mm.ui.component.UIComponent r1 = (com.tencent.mm.ui.component.UIComponent) r1
            boolean r1 = r1.onBackPressed()
            if (r1 == 0) goto Lf
            return
        L22:
            d05.z r0 = d05.z.f207384a
            d05.v r1 = r0.a(r7)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC> r2 = com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC.class
            d05.b0 r1 = r1.e(r2)
            com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC r1 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC) r1
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L3c
            boolean r1 = r1.onBackPressed()
            if (r1 != r2) goto L3c
            r1 = r2
            goto L3d
        L3c:
            r1 = r3
        L3d:
            if (r1 == 0) goto L40
            return
        L40:
            d05.v r1 = r0.a(r7)
            java.lang.Class<wl2.w> r4 = wl2.w.class
            androidx.lifecycle.c1 r1 = r1.a(r4)
            wl2.w r1 = (wl2.w) r1
            boolean r1 = r1.onBackPressed()
            if (r1 == 0) goto L53
            return
        L53:
            com.tencent.mm.plugin.finder.ui.zk r1 = r7.A
            r4 = 0
            if (r1 == 0) goto Lda
            com.tencent.mm.ui.MMActivity r5 = r1.f101370d
            java.lang.String r6 = "activity"
            kotlin.jvm.internal.o.g(r5, r6)
            d05.v r5 = r0.a(r5)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.z7> r6 = com.tencent.mm.plugin.finder.viewmodel.component.z7.class
            d05.b0 r5 = r5.e(r6)
            com.tencent.mm.plugin.finder.viewmodel.component.z7 r5 = (com.tencent.mm.plugin.finder.viewmodel.component.z7) r5
            if (r5 == 0) goto L75
            boolean r5 = r5.B3()
            if (r5 != r2) goto L75
            r5 = r2
            goto L76
        L75:
            r5 = r3
        L76:
            if (r5 == 0) goto L79
            goto Lb0
        L79:
            com.tencent.mm.plugin.finder.feed.r0 r5 = r1.f101373g
            if (r5 == 0) goto L8d
            com.tencent.mm.plugin.finder.view.s4 r5 = r5.f()
            if (r5 == 0) goto L8d
            boolean r6 = r5.b()
            if (r6 == 0) goto L8d
            r5.a()
            goto Lb0
        L8d:
            com.tencent.mm.plugin.finder.feed.r0 r5 = r1.f101373g
            if (r5 == 0) goto L9f
            com.tencent.mm.plugin.finder.view.FinderLikeDrawer r5 = r5.j()
            boolean r6 = r5.q()
            if (r6 == 0) goto L9f
            r5.u()
            goto Lb0
        L9f:
            com.tencent.mm.plugin.finder.feed.r0 r1 = r1.f101373g
            if (r1 == 0) goto Lb8
            com.tencent.mm.plugin.finder.view.FinderLikeDrawer r1 = r1.f103034h
            if (r1 == 0) goto Lb2
            boolean r4 = r1.q()
            if (r4 == 0) goto Lb8
            r1.u()
        Lb0:
            r1 = r2
            goto Lb9
        Lb2:
            java.lang.String r0 = "friendLikeDrawer"
            kotlin.jvm.internal.o.o(r0)
            throw r4
        Lb8:
            r1 = r3
        Lb9:
            if (r1 != 0) goto Ld4
            d05.v r0 = r0.a(r7)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.pg> r1 = com.tencent.mm.plugin.finder.viewmodel.component.pg.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            com.tencent.mm.plugin.finder.viewmodel.component.pg r0 = (com.tencent.mm.plugin.finder.viewmodel.component.pg) r0
            boolean r0 = r0.C3(r3)
            if (r0 == 0) goto Ld3
            goto Ld4
        Ld3:
            r2 = r3
        Ld4:
            if (r2 != 0) goto Ld9
            r7.finish()
        Ld9:
            return
        Lda:
            java.lang.String r0 = "presenter"
            kotlin.jvm.internal.o.o(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI.onBackPressed():void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        r7().f429269g.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00cb  */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI, com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        if (com.tencent.mm.ui.oj.C()) {
            setTheme(R.style.li);
        } else {
            setTheme(R.style.lj);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ArrayMap arrayMap;
        JSONArray jSONArrayB;
        h42.c cVarO0;
        h42.c cVarO02;
        h42.c cVarO03;
        h42.c cVarO04;
        BaseSearchWebViewUI baseSearchWebViewUI;
        if (w7() != 0 && !this.K1) {
            if (this.C1) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                fk2.f3 f3Var = (fk2.f3) mVarC;
                long j16 = this.U;
                int iW7 = w7();
                String str = this.L;
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                AppCompatActivity context = getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                f3Var.dd(j16, iW7, 4L, str2, 0, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 32) != 0 ? 0 : 2, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 64) != 0 ? null : null, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 128) != 0 ? null : jzVar != null ? jzVar.J3().getString(1) : null, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 256) != 0 ? 0 : this.U1, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 512) != 0 ? 0L : 0L, (com.tencent.mm.plugin.appbrand.jsapi.wb.CTRL_INDEX & 1024) != 0 ? null : null);
            } else {
                bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                fk2.f3 f3Var2 = (fk2.f3) mVarC2;
                long j17 = this.U;
                int iW72 = w7();
                String str3 = this.L;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = str3;
                AppCompatActivity context2 = getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
                f3Var2.jd(j17, iW72, str4, 0, (384 & 16) != 0 ? 0 : 2, (384 & 32) != 0 ? null : jzVar2 != null ? jzVar2.J3().getString(1) : null, (384 & 64) != 0 ? 0 : this.U1, (384 & 128) != 0 ? 0L : 0L, (384 & 256) != 0 ? null : null);
            }
            this.K1 = true;
        }
        String str5 = this.f121125p1;
        if (!(str5 == null || str5.length() == 0)) {
            yb0.k3 k3Var = (yb0.k3) bv4.n0.c(yb0.k3.class);
            String keepAliveToken = this.f121125p1;
            ((xb0.d4) k3Var).getClass();
            com.tencent.mm.plugin.webview.ui.tools.newjsapi.j7 j7Var = com.tencent.mm.plugin.webview.ui.tools.newjsapi.j7.f176153d;
            kotlin.jvm.internal.o.g(keepAliveToken, "keepAliveToken");
            WeakReference weakReference = (WeakReference) com.tencent.mm.plugin.webview.ui.tools.newjsapi.j7.f176154e.remove(keepAliveToken);
            if (weakReference != null && (baseSearchWebViewUI = (BaseSearchWebViewUI) weakReference.get()) != null) {
                baseSearchWebViewUI.f174206e4 = 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderView", "resetKeepAlice: ".concat(keepAliveToken), null);
        }
        s7().onDetach();
        fz fzVar = jz.f126821y1;
        AppCompatActivity context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        jz jzVarF = fzVar.f(context3);
        if (jzVarF != null && (cVarO04 = pp2.k9.O0(jzVarF, 0, 1, null)) != null) {
            cVarO04.d(s7());
        }
        ((com.tencent.mm.plugin.finder.feed.model.e4) ((pp2.i7) ((oh5.n) this.N).getValue())).onDetach();
        AppCompatActivity context4 = getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        jz jzVarF2 = fzVar.f(context4);
        if (jzVarF2 != null && (cVarO03 = pp2.k9.O0(jzVarF2, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) ((pp2.i7) ((oh5.n) this.N).getValue());
            e4Var.getClass();
            cVarO03.d(e4Var);
        }
        AppCompatActivity context5 = getContext();
        kotlin.jvm.internal.o.f(context5, "getContext(...)");
        jz jzVarF3 = fzVar.f(context5);
        if (jzVarF3 != null && (cVarO02 = pp2.k9.O0(jzVarF3, 0, 1, null)) != null) {
            cVarO02.d(this.Y1);
        }
        fk2.p1 p1Var = fk2.p1.f230543a;
        int iX7 = x7();
        jz jzVarF4 = fzVar.f(this);
        p1Var.x(iX7, jzVarF4 != null ? jzVarF4.J3() : null);
        IListener iListener = this.I1;
        if (iListener != null) {
            iListener.dead();
        }
        com.tencent.mm.plugin.finder.feed.s9 s9Var = this.J1;
        if (s9Var != null) {
            AppCompatActivity context6 = getContext();
            kotlin.jvm.internal.o.f(context6, "getContext(...)");
            jz jzVarF5 = fzVar.f(context6);
            if (jzVarF5 != null && (cVarO0 = pp2.k9.O0(jzVarF5, 0, 1, null)) != null) {
                cVarO0.d(s9Var.f102778i);
            }
            s9Var.b();
        }
        this.J1 = null;
        if (getIntent().getBooleanExtra("is_report_feed", false)) {
            FinderIpcResultEvent finderIpcResultEvent = new FinderIpcResultEvent();
            dl.lb lbVar = finderIpcResultEvent.f51627g;
            lbVar.getClass();
            fk2.j3 j3Var = fk2.j3.f230382a;
            synchronized (j3Var) {
                int i16 = uk.b.f373543a;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchFeedInfoCollector", "report", null);
                arrayMap = fk2.j3.f230383b;
                Collection collectionValues = arrayMap.values();
                kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
                jSONArrayB = j3Var.b(collectionValues);
            }
            lbVar.f213496a = jSONArrayB.toString();
            finderIpcResultEvent.e();
            synchronized (j3Var) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchFeedInfoCollector", "clear", null);
                arrayMap.clear();
            }
        }
        for (Map.Entry entry : this.f121138z1.entrySet()) {
            B7(((Number) entry.getKey()).longValue(), ((Boolean) entry.getValue()).booleanValue());
        }
        ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.finder.assist.a5.f96518a;
        kotlin.jvm.internal.m0.c(com.tencent.mm.plugin.finder.assist.a5.f96518a).remove(this.f121136y1);
        this.f121138z1.clear();
        if (this.U != 0 && getA() == 184) {
            d05.u uVar = d05.u.f207372a;
            to2.h2 h2VarE3 = ((to2.i2) uVar.e(dz0.w6.class).a(to2.i2.class)).E3(this.U);
            if (h2VarE3 != null) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f121137z, "OnExitFinderFullscreenEvent isPause:" + h2VarE3.f366250g + " playbackRate:" + h2VarE3.f366249f + " playbackTime:" + (h2VarE3.f366248e / 1000), null);
                OnExitFinderFullscreenEvent onExitFinderFullscreenEvent = new OnExitFinderFullscreenEvent();
                om omVar = onExitFinderFullscreenEvent.f51915g;
                omVar.f213774a = "didExit";
                omVar.f213776c = h2VarE3.f366250g;
                omVar.f213777d = h2VarE3.f366249f;
                omVar.f213775b = (((float) h2VarE3.f366248e) * 1.0f) / ((float) 1000);
                if (!TextUtils.isEmpty(this.f121123l1)) {
                    sf2.d3 d3VarC = dl2.w.c(dl2.w.f214876a, this.f121123l1, false, false, false, 14, null);
                    om omVar2 = onExitFinderFullscreenEvent.f51915g;
                    st2 st2Var = new st2();
                    st2Var.set(20, ah0.v.t(this.U));
                    st2Var.set(1, d3VarC.field_mediaId);
                    st2Var.set(11, Long.valueOf(d3VarC.field_cacheSize));
                    st2Var.set(12, Long.valueOf(d3VarC.field_totalSize));
                    st2Var.set(13, Integer.valueOf(d3VarC.field_dynamicRangeType));
                    st2Var.set(14, Integer.valueOf(d3VarC.field_state));
                    st2Var.set(21, Boolean.valueOf(d3VarC.field_moovReady));
                    omVar2.f213778e = st2Var;
                }
                onExitFinderFullscreenEvent.e();
            }
            ((to2.i2) uVar.e(dz0.w6.class).a(to2.i2.class)).f366261h.clear();
        }
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x00e3  */
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPause() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI.onPause():void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        wl2.w wVar = (wl2.w) d05.z.f207384a.a(this).a(wl2.w.class);
        zk zkVar = this.A;
        if (zkVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        wVar.f393458q = zkVar;
        if (this.C1) {
            IListener iListener = this.I1;
            if (iListener != null) {
                iListener.dead();
            }
            boolean zA7 = A7(this.G1);
            com.tencent.mm.sdk.platformtools.m2.j(this.f121137z, "isFollowed: " + zA7 + " followStatus:" + this.E1, null);
            if (this.F1 != null) {
                int i16 = this.E1;
                if (i16 != 1) {
                    if (i16 == 2 && !zA7) {
                        p7(true);
                    }
                } else if (zA7) {
                    p7(false);
                }
                this.F1 = null;
            }
            if (this.E1 == 0) {
                D7(this.G1);
            }
        }
        fk2.p1.f230543a.s(x7());
        int a16 = getA();
        if (a16 == 25 || a16 == 38 || a16 == 39) {
            ux1.i iVar = ux1.o.f376758a;
        }
        if (this.U != 0 && getA() == 184) {
            new OnEnterFinderFullscreenEvent().e();
        }
        if (((Number) nl.f420402a.e().p()).intValue() != 1) {
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            com.tencent.mm.plugin.finder.feed.v8 v8Var = this.B;
            if (v8Var != null) {
                pp2.qa.K3(qaVar, v8Var.getRecyclerView(), yc2.u1.f434587g, String.valueOf(getA()), yc2.w.f434643e, 0, 0L, 0, 112, null);
            } else {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        ArrayList arrayList;
        super.onStart();
        com.tencent.mm.plugin.finder.feed.v8 v8Var = this.B;
        if (v8Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView = v8Var.getRecyclerView();
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        hh0 hh0Var = new hh0();
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_SHARE_STREAM_TRIGGER_CONFIG_STRING_SYNC, "");
        kotlin.jvm.internal.o.d(strV);
        if (strV.length() > 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m311constructorimpl(hh0Var.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strV)));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
        }
        StringBuilder sb6 = new StringBuilder("[tryRecordShareStreamExposeItem] report_switch=");
        sb6.append(hh0Var.getInteger(0));
        sb6.append("\nreport_ts_interval=");
        sb6.append(hh0Var.getInteger(1));
        sb6.append("\nshare_stream_check_entrance_reddot=");
        sb6.append(hh0Var.getBoolean(25));
        sb6.append("\nexposeFeedSet=");
        HashSet hashSet = com.tencent.mm.plugin.finder.extension.reddot.ba.f99620b;
        if (hashSet != null) {
            arrayList = new ArrayList(ph5.d0.q(hashSet, 10));
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(ah0.v.t(((Number) it.next()).longValue()));
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("FinderShareStreamRedDotHelper", sb6.toString(), null);
        if (hh0Var.getInteger(0) > 0 || hh0Var.getBoolean(25)) {
            s65.a1.g(recyclerView, new com.tencent.mm.plugin.finder.extension.reddot.aa());
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        ArrayList arrayList;
        String str;
        boolean zA;
        boolean z16;
        lk2 lk2Var;
        lk2 lk2Var2;
        super.onStop();
        com.tencent.mm.plugin.finder.extension.reddot.ba baVar = com.tencent.mm.plugin.finder.extension.reddot.ba.f99619a;
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = z8VarKe.I0("FinderEntrance");
        hh0 hh0Var = new hh0();
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_SHARE_STREAM_TRIGGER_CONFIG_STRING_SYNC, "");
        kotlin.jvm.internal.o.d(strV);
        boolean z17 = true;
        if (strV.length() > 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m311constructorimpl(hh0Var.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strV)));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
        }
        StringBuilder sb6 = new StringBuilder("[triggerShareEntrance] report_switch=");
        sb6.append(hh0Var.getInteger(0));
        sb6.append("\nreport_ts_interval=");
        sb6.append(hh0Var.getInteger(1));
        sb6.append("\nshare_stream_check_entrance_reddot=");
        sb6.append(hh0Var.getBoolean(25));
        sb6.append("\nexposeFeedSet=");
        HashSet hashSet = com.tencent.mm.plugin.finder.extension.reddot.ba.f99620b;
        if (hashSet != null) {
            arrayList = new ArrayList(ph5.d0.q(hashSet, 10));
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(ah0.v.t(((Number) it.next()).longValue()));
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        sb6.append("\nFinderEntrance feedId=$");
        sb6.append(ah0.v.t((raVarI0 == null || (lk2Var2 = raVarI0.field_ctrInfo) == null) ? 0L : lk2Var2.C));
        com.tencent.mm.sdk.platformtools.m2.j("FinderShareStreamRedDotHelper", sb6.toString(), null);
        StringBuilder sb7 = new StringBuilder();
        if (hh0Var.getBoolean(25)) {
            zA = baVar.a(raVarI0);
            if (zA) {
                StringBuilder sb8 = new StringBuilder("[revokeRedDot] feed:");
                sb8.append(ah0.v.t((raVarI0 == null || (lk2Var = raVarI0.field_ctrInfo) == null) ? 0L : lk2Var.C));
                sb8.append(" have expose,\u5220\u9664\u7ea2\u70b9\uff0c\u5e76\u6e05\u9664\u7f13\u5b58feed\u5185\u5bb9!\t");
                sb7.append(sb8.toString());
                dl2 dl2Var = new dl2();
                LinkedList list = dl2Var.getList(0);
                el2 el2Var = new el2();
                el2Var.set(0, "FinderEntrance");
                el2Var.set(1, 0);
                list.add(el2Var);
                str = "FinderShareStreamRedDotHelper";
                pp2.c9.O(z8VarKe, "FinderShareStreamRedDotHelper", dl2Var, null, 4, null);
                if (raVarI0 != null) {
                    z8VarKe.m0(str, raVarI0);
                }
            } else {
                str = "FinderShareStreamRedDotHelper";
            }
        } else {
            str = "FinderShareStreamRedDotHelper";
            zA = false;
        }
        if (hh0Var.getInteger(0) > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_SCENE_FROM_SHARE_STREAM_TRIGGER_TIME_LONG_SYNC;
            long jT = r2VarD.t(y2Var, 0L);
            long j16 = (jCurrentTimeMillis - jT) / 1000;
            sb7.append("curTime=" + jCurrentTimeMillis + ",lastFetchTime=" + jT + ",passTime=" + j16 + ",ts_interval=" + hh0Var.getInteger(1) + ';');
            boolean zA2 = j16 > ((long) hh0Var.getInteger(1));
            if (zA2) {
                sb7.append("\u8bf7\u6c42\u95f4\u9694\u8d85\u8fc7ts_interval\uff0c\u53d1\u8d77finderSync!\t");
            } else {
                zA2 = zA ? true : baVar.a(raVarI0);
                if (zA2) {
                    sb7.append("\u8bf7\u6c42\u95f4\u9694\u6ca1\u8d85\u8fc7ts_interval\uff0c\u4f46\u662f\u7ea2\u70b9feed\u5df2\u8bfb\uff0c\u53d1\u8d77finderSync!\t");
                }
            }
            if (zA2) {
                b32.n1.a(((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).N, 289389053, 26, null, null, 8, null);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                rg0.j1.u().d().x(y2Var, Long.valueOf(jCurrentTimeMillis2));
                sb7.append("trigger finder sync fetchTime=" + jCurrentTimeMillis2 + ", scene=26!");
            } else {
                sb7.append("\u65e0\u9700\u53d1\u8d77finderSync");
            }
        }
        if (sb7.length() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "triggerShareEntrance " + ((Object) sb7), null);
        } else {
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (!z16 && !vs4.c.a()) {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z17 = false;
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "triggerShareEntrance empty!", null);
            }
        }
        HashSet hashSet2 = com.tencent.mm.plugin.finder.extension.reddot.ba.f99620b;
        if (hashSet2 != null) {
            hashSet2.clear();
        }
    }

    public final void p7(boolean z16) {
        boolean z17 = !z16;
        this.E1 = z17 ? 2 : 1;
        updateOptionMenuText(1, v7(z17));
        updateOptionMenuStyle(1, z17 ? com.tencent.mm.ui.xa.FEED_UNFOLLOW : com.tencent.mm.ui.xa.FEED_FOLLOW);
    }

    public final void q7() {
        if (kotlin.jvm.internal.o.b("GlobalFav", getContext().getIntent().getStringExtra("KEY_FROM_SOURCE"))) {
            com.tencent.mm.plugin.finder.feed.v8 v8Var = this.B;
            if (v8Var == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RefreshLoadMoreLayout refreshLoadMoreLayoutL = v8Var.l();
            refreshLoadMoreLayoutL.setCanLoadMore(false);
            refreshLoadMoreLayoutL.setEnableLoadMore(false);
        }
    }

    public final y32.o r7() {
        return (y32.o) this.O1.getValue();
    }

    public final com.tencent.mm.plugin.finder.feed.model.m0 s7() {
        return (com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) this.M).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(String str) {
        super.setMMTitle(str);
        C7();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        if (getIntent().getBooleanExtra("key_enable_ringtone_bubble", false)) {
            set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.n5.class)));
            set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.c6.class)));
            set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.l6.class)));
            set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.e6.class)));
            set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.m5.class)));
            set.remove(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.g6.class)));
        }
    }

    public final int t7() {
        return ((Number) ((oh5.n) this.P).getValue()).intValue();
    }

    public final FinderFeedShareRelativeListLoader u7() {
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.C;
        if (finderFeedShareRelativeListLoader != null) {
            return finderFeedShareRelativeListLoader;
        }
        kotlin.jvm.internal.o.o(HostConstants.LOADER_APPID);
        throw null;
    }

    public final String v7(boolean z16) {
        if (z16) {
            String string = getContext().getString(R.string.cy2);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        String string2 = getContext().getString(R.string.cxd);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }

    public final int w7() {
        return ((Number) ((oh5.n) this.H).getValue()).intValue();
    }

    public final int x7() {
        return ((Number) ((oh5.n) this.B1).getValue()).intValue();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI
    /* renamed from: y7 */
    public com.tencent.mm.plugin.finder.feed.v8 g7() {
        com.tencent.mm.plugin.finder.feed.v8 v8Var = this.B;
        if (v8Var != null) {
            return v8Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:559:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:693:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:799:0x0a95  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z7() {
        /*
            Method dump skipped, instructions count: 2717
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI.z7():void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(CharSequence charSequence) {
        super.setMMTitle(charSequence);
        C7();
    }
}
