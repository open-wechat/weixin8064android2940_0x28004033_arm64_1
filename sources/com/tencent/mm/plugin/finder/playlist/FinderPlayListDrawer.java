package com.tencent.mm.plugin.finder.playlist;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pp2.ia;
import wq4.ss0;
import wq4.zd2;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001.B\u001b\b\u0016\u0012\u0006\u0010'\u001a\u00020&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u00a2\u0006\u0004\b*\u0010+B#\b\u0016\u0012\u0006\u0010'\u001a\u00020&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\u0006\u0010,\u001a\u00020\u0012\u00a2\u0006\u0004\b*\u0010-R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/plugin/finder/playlist/FinderPlayListDrawer;", "Lcom/tencent/mm/view/drawer/RecyclerViewDrawer;", "Lcom/tencent/mm/plugin/finder/playlist/e2;", "y", "Lcom/tencent/mm/plugin/finder/playlist/e2;", "getInitParam", "()Lcom/tencent/mm/plugin/finder/playlist/e2;", "setInitParam", "(Lcom/tencent/mm/plugin/finder/playlist/e2;)V", "initParam", "", "z", "Z", "getUseCache", "()Z", "setUseCache", "(Z)V", "useCache", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "I", "getScene", "()I", "setScene", "(I)V", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "B", "getPosition", "setPosition", "position", "Lcom/tencent/mm/plugin/finder/playlist/t1;", "D", "Lcom/tencent/mm/plugin/finder/playlist/t1;", "getMPresenter", "()Lcom/tencent/mm/plugin/finder/playlist/t1;", "setMPresenter", "(Lcom/tencent/mm/plugin/finder/playlist/t1;)V", "mPresenter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/playlist/k", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPlayListDrawer extends RecyclerViewDrawer {
    public static final k G = new k(null);
    public static final com.tencent.mm.plugin.finder.assist.h2 H = new com.tencent.mm.plugin.finder.assist.h2(1);

    /* renamed from: A */
    public int scene;

    /* renamed from: B, reason: from kotlin metadata */
    public int position;
    public p0 C;

    /* renamed from: D, reason: from kotlin metadata */
    public t1 mPresenter;
    public boolean E;
    public final d2 F;

    /* renamed from: y, reason: from kotlin metadata */
    public e2 initParam;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean useCache;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPlayListDrawer(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.useCache = !((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
        this.scene = -1;
        this.position = -1;
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.F = ((ap.i) mVarC).f8373g;
    }

    public final e2 getInitParam() {
        e2 e2Var = this.initParam;
        if (e2Var != null) {
            return e2Var;
        }
        kotlin.jvm.internal.o.o("initParam");
        throw null;
    }

    public final t1 getMPresenter() {
        return this.mPresenter;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getScene() {
        return this.scene;
    }

    public final boolean getUseCache() {
        return this.useCache;
    }

    public final void setInitParam(e2 e2Var) {
        kotlin.jvm.internal.o.g(e2Var, "<set-?>");
        this.initParam = e2Var;
    }

    public final void setMPresenter(t1 t1Var) {
        this.mPresenter = t1Var;
    }

    public final void setPosition(int i16) {
        this.position = i16;
    }

    public final void setScene(int i16) {
        this.scene = i16;
    }

    public final void setUseCache(boolean z16) {
        this.useCache = z16;
    }

    public final void u() {
        if (q()) {
            n(true);
        }
    }

    public final Integer v(a2 a2Var) {
        ss0 ss0Var;
        zd2 object_extend = a2Var.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) {
            return null;
        }
        return Integer.valueOf(ss0Var.getInteger(6));
    }

    public final void w(e2 initParam, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(initParam, "initParam");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawer", "openDrawer, isDrawerOpen = " + q(), null);
        if (q()) {
            return;
        }
        setInitParam(initParam);
        this.E = false;
        ss0 ss0Var = initParam.f115392d;
        d2 d2Var = this.F;
        long j16 = initParam.f115389a;
        d2Var.a(ss0Var, j16);
        p0 p0Var = this.C;
        if (p0Var != null) {
            p0Var.d(null, null, 4);
        }
        this.scene = i16;
        this.position = i17;
        if (j16 == 0) {
            setChangeBackgroundAlpha(true);
            setBackgroundColorRes(R.color.UN_BW_0_Alpha_0_5);
            setBackgroundResource(getBackgroundColorRes());
        }
        if (i18 > 0) {
            int iH = nk.h(getContext());
            int iG = nk.g(getContext());
            j8 j8Var = j8.f96799a;
            int iA = (j8Var.a() - iH) - iG;
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            View decorView = ((Activity) context).getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            setTopOffset((decorView.getSystemUiVisibility() & 1024) > 0 ? j8Var.b(getContext()) - i18 : Math.min((int) (j8Var.a() * 0.4f), (iA - i18) + iH));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawer", "call super.openDrawer(), isDrawerOpen = " + q(), null);
        r(true, true, 0);
    }

    public final boolean x() {
        Integer num;
        Integer numValueOf;
        Integer numV;
        RecyclerView recyclerView = getRecyclerView();
        p0 p0Var = this.C;
        if (!(p0Var != null && p0Var.f115489m) && (num = this.F.f115383c) != null) {
            if (!(num.intValue() > 0)) {
                num = null;
            }
            if (num != null) {
                int iIntValue = num.intValue();
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                List data = wxRecyclerAdapter != null ? wxRecyclerAdapter.getData() : null;
                if (data != null) {
                    Iterator it = data.iterator();
                    int i16 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i16 = -1;
                            break;
                        }
                        c75.c cVar = (c75.c) it.next();
                        if ((cVar instanceof a2) && (numV = v((a2) cVar)) != null && numV.intValue() == iIntValue) {
                            break;
                        }
                        i16++;
                    }
                    numValueOf = Integer.valueOf(i16);
                } else {
                    numValueOf = null;
                }
                if (numValueOf == null || numValueOf.intValue() < 0) {
                    return true;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
                if (finderLinearLayoutManager == null) {
                    return false;
                }
                ss0 ss0Var = getInitParam().f115392d;
                if ((ss0Var != null ? ss0Var.getInteger(4) : 0) - numValueOf.intValue() > 2) {
                    if (numValueOf.intValue() - 1 >= 0) {
                        int iIntValue2 = numValueOf.intValue() - 1;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        arrayList.add(Integer.valueOf(iIntValue2));
                        Collections.reverse(arrayList);
                        ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawer", "realScrollToLastWatched", "()Z", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                        ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawer", "realScrollToLastWatched", "()Z", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    }
                } else if (numValueOf.intValue() >= 0) {
                    int iIntValue3 = numValueOf.intValue();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    arrayList2.add(Integer.valueOf(iIntValue3));
                    Collections.reverse(arrayList2);
                    ie0.a.d(finderLinearLayoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawer", "realScrollToLastWatched", "()Z", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    finderLinearLayoutManager.P(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                    ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawer", "realScrollToLastWatched", "()Z", "Undefined", "scrollToPositionWithOffset", "(II)V");
                }
                ah0.v.T(500L, new m(this));
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y() {
        /*
            r12 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r12.getRecyclerView()
            com.tencent.mm.plugin.finder.playlist.p0 r1 = r12.C
            if (r1 != 0) goto L9
            return
        L9:
            com.tencent.mm.plugin.finder.playlist.d2 r2 = r12.F
            java.lang.Integer r2 = r2.f115383c
            r3 = 1
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L1e
            int r6 = r2.intValue()
            if (r6 <= 0) goto L1a
            r6 = r3
            goto L1b
        L1a:
            r6 = r4
        L1b:
            if (r6 == 0) goto L1e
            goto L1f
        L1e:
            r2 = r5
        L1f:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r6 = r0.getLayoutManager()
            boolean r7 = r6 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r7 == 0) goto L2a
            androidx.recyclerview.widget.LinearLayoutManager r6 = (androidx.recyclerview.widget.LinearLayoutManager) r6
            goto L2b
        L2a:
            r6 = r5
        L2b:
            if (r2 == 0) goto Ld5
            if (r6 != 0) goto L31
            goto Ld5
        L31:
            oh5.l r6 = j42.a1.r(r0, r4)
            java.lang.Object r7 = r6.f319907d
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            java.lang.Object r6 = r6.f319908e
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            androidx.recyclerview.widget.c2 r0 = r0.getAdapter()
            boolean r8 = r0 instanceof com.tencent.mm.view.recyclerview.WxRecyclerAdapter
            if (r8 == 0) goto L50
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r0 = (com.tencent.mm.view.recyclerview.WxRecyclerAdapter) r0
            goto L51
        L50:
            r0 = r5
        L51:
            if (r0 == 0) goto L58
            java.util.List r0 = r0.getData()
            goto L59
        L58:
            r0 = r5
        L59:
            if (r0 == 0) goto L8a
            java.util.Iterator r8 = r0.iterator()
        L5f:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L86
            java.lang.Object r9 = r8.next()
            r10 = r9
            c75.c r10 = (c75.c) r10
            boolean r11 = r10 instanceof com.tencent.mm.plugin.finder.playlist.a2
            if (r11 == 0) goto L82
            com.tencent.mm.plugin.finder.playlist.a2 r10 = (com.tencent.mm.plugin.finder.playlist.a2) r10
            boolean r11 = r10.f115352d
            if (r11 == 0) goto L82
            java.lang.Integer r10 = r12.v(r10)
            boolean r10 = kotlin.jvm.internal.o.b(r10, r2)
            if (r10 == 0) goto L82
            r10 = r3
            goto L83
        L82:
            r10 = r4
        L83:
            if (r10 == 0) goto L5f
            goto L87
        L86:
            r9 = r5
        L87:
            c75.c r9 = (c75.c) r9
            goto L8b
        L8a:
            r9 = r5
        L8b:
            com.tencent.mm.plugin.finder.playlist.k r8 = com.tencent.mm.plugin.finder.playlist.FinderPlayListDrawer.G
            java.lang.Integer r7 = r8.b(r0, r7)
            java.lang.Integer r0 = r8.b(r0, r6)
            if (r9 != 0) goto Lcf
            if (r7 == 0) goto Lcf
            if (r0 != 0) goto L9c
            goto Lcf
        L9c:
            ji5.k r6 = new ji5.k
            int r8 = r7.intValue()
            int r0 = r0.intValue()
            r6.<init>(r8, r0)
            int r0 = r2.intValue()
            boolean r0 = r6.k(r0)
            if (r0 == 0) goto Lb9
            int r0 = com.tencent.mm.plugin.finder.playlist.p0.f115482o
            r1.d(r5, r5, r5)
            goto Lce
        Lb9:
            int r0 = r2.intValue()
            int r6 = r7.intValue()
            if (r0 >= r6) goto Lc4
            goto Lc5
        Lc4:
            r3 = r4
        Lc5:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            int r3 = com.tencent.mm.plugin.finder.playlist.p0.f115482o
            r1.d(r2, r0, r5)
        Lce:
            return
        Lcf:
            int r0 = com.tencent.mm.plugin.finder.playlist.p0.f115482o
            r1.d(r5, r5, r5)
            return
        Ld5:
            int r0 = com.tencent.mm.plugin.finder.playlist.p0.f115482o
            r1.d(r5, r5, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.playlist.FinderPlayListDrawer.y():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPlayListDrawer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.useCache = !((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
        this.scene = -1;
        this.position = -1;
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.F = ((ap.i) mVarC).f8373g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPlayListDrawer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.useCache = !((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
        this.scene = -1;
        this.position = -1;
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.F = ((ap.i) mVarC).f8373g;
    }
}
