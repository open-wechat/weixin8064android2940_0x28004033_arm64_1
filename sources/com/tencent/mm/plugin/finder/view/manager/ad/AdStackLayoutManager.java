package com.tencent.mm.plugin.finder.view.manager.ad;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.r2;
import androidx.recyclerview.widget.t2;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import jo2.a;
import jo2.b;
import jo2.c;
import jo2.d;
import jo2.e;
import jo2.f;
import jo2.g;
import jo2.h;
import jo2.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/manager/ad/AdStackLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "jo2/a", "jo2/b", "jo2/c", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class AdStackLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: d */
    public final Context f124617d;

    /* renamed from: e */
    public final c f124618e;

    /* renamed from: f */
    public final int f124619f;

    /* renamed from: g */
    public int f124620g;

    /* renamed from: h */
    public t2 f124621h;

    /* renamed from: i */
    public r2 f124622i;

    /* renamed from: m */
    public final h f124623m;

    /* renamed from: n */
    public final i f124624n;

    /* renamed from: o */
    public final boolean f124625o;

    /* renamed from: p */
    public boolean f124626p;

    /* renamed from: q */
    public boolean f124627q;

    /* renamed from: r */
    public a f124628r;

    /* renamed from: s */
    public int f124629s;

    /* renamed from: t */
    public b f124630t;

    public AdStackLayoutManager(Context context) {
        o.g(context, "context");
        c cVar = c.f281621d;
        this.f124617d = context;
        this.f124618e = cVar;
        this.f124619f = 2;
        this.f124623m = new f(cVar, 2);
        this.f124624n = new g(cVar, 2, context.getResources().getDimensionPixelOffset(R.dimen.dv));
        this.f124625o = true;
        this.f124628r = a.f281615d;
        this.f124620g = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m(com.tencent.mm.plugin.finder.view.manager.ad.AdStackLayoutManager r6, androidx.recyclerview.widget.RecyclerView r7) {
        /*
            int r0 = r6.o()
            jo2.a r1 = r6.f124628r
            jo2.a r2 = jo2.a.f281615d
            r6.f124628r = r2
            jo2.c r2 = r6.f124618e
            int r2 = r2.ordinal()
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 == r3) goto L30
            r4 = 2
            if (r2 == r4) goto L26
            r4 = 3
            if (r2 == r4) goto L1c
            goto L44
        L1c:
            jo2.a r2 = jo2.a.f281619h
            if (r1 != r2) goto L21
            goto L50
        L21:
            jo2.a r2 = jo2.a.f281618g
            if (r1 != r2) goto L44
            goto L52
        L26:
            jo2.a r2 = jo2.a.f281618g
            if (r1 != r2) goto L2b
            goto L50
        L2b:
            jo2.a r2 = jo2.a.f281619h
            if (r1 != r2) goto L44
            goto L52
        L30:
            jo2.a r2 = jo2.a.f281617f
            if (r1 != r2) goto L35
            goto L50
        L35:
            jo2.a r2 = jo2.a.f281616e
            if (r1 != r2) goto L44
            goto L52
        L3a:
            jo2.a r2 = jo2.a.f281616e
            if (r1 != r2) goto L3f
            goto L50
        L3f:
            jo2.a r2 = jo2.a.f281617f
            if (r1 != r2) goto L44
            goto L52
        L44:
            float r1 = r6.n()
            double r1 = (double) r1
            r4 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 >= 0) goto L50
            goto L52
        L50:
            int r0 = r0 + 1
        L52:
            r6.t(r0, r7, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.manager.ad.AdStackLayoutManager.m(com.tencent.mm.plugin.finder.view.manager.ad.AdStackLayoutManager, androidx.recyclerview.widget.RecyclerView):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollHorizontally */
    public boolean getF92972n() {
        if (getItemCount() == 0) {
            return false;
        }
        int iOrdinal = this.f124618e.ordinal();
        return iOrdinal == 0 || iOrdinal == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        if (getItemCount() == 0) {
            return false;
        }
        int iOrdinal = this.f124618e.ordinal();
        return iOrdinal == 2 || iOrdinal == 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public final float n() {
        float width;
        int width2;
        if (getWidth() == 0 || getHeight() == 0) {
            m2.s("AdStackLayoutManager", "getFirstVisibleItemMovePercent: error, width=" + getWidth() + ", height=" + getHeight(), null);
            return 0.0f;
        }
        int iOrdinal = this.f124618e.ordinal();
        if (iOrdinal == 0) {
            float width3 = 1 - (((this.f124620g % getWidth()) * 1.0f) / getWidth());
            if (width3 == 1.0f) {
                return 0.0f;
            }
            return width3;
        }
        if (iOrdinal == 1) {
            width = (this.f124620g % getWidth()) * 1.0f;
            width2 = getWidth();
        } else {
            if (iOrdinal == 2) {
                float height = 1 - (((this.f124620g % getHeight()) * 1.0f) / getHeight());
                if (height == 1.0f) {
                    return 0.0f;
                }
                return height;
            }
            if (iOrdinal != 3) {
                throw new j();
            }
            width = (this.f124620g % getHeight()) * 1.0f;
            width2 = getHeight();
        }
        return width / width2;
    }

    public final int o() {
        int itemCount;
        double dCeil;
        double dFloor;
        if (getWidth() == 0 || getHeight() == 0) {
            m2.s("AdStackLayoutManager", "getFirstVisibleItemPosition: error, width=" + getWidth() + ", height=" + getHeight(), null);
            return 0;
        }
        int iOrdinal = this.f124618e.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                dFloor = Math.floor((this.f124620g * 1.0d) / getWidth());
            } else if (iOrdinal == 2) {
                itemCount = getItemCount() - 1;
                dCeil = Math.ceil((this.f124620g * 1.0d) / getHeight());
            } else {
                if (iOrdinal != 3) {
                    throw new j();
                }
                dFloor = Math.floor((this.f124620g * 1.0d) / getHeight());
            }
            return (int) dFloor;
        }
        itemCount = getItemCount() - 1;
        dCeil = Math.ceil((this.f124620g * 1.0d) / getWidth());
        return itemCount - ((int) dCeil);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView view) {
        o.g(view, "view");
        super.onAttachedToWindow(view);
        d dVar = new d(this, view);
        this.f124622i = dVar;
        view.setOnFlingListener(dVar);
        e eVar = new e(this, view);
        this.f124621h = eVar;
        view.f(eVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, w2 w2Var) {
        super.onDetachedFromWindow(recyclerView, w2Var);
        r2 onFlingListener = recyclerView != null ? recyclerView.getOnFlingListener() : null;
        r2 r2Var = this.f124622i;
        if (r2Var == null) {
            o.o("onFlingListener");
            throw null;
        }
        if (o.b(onFlingListener, r2Var)) {
            recyclerView.setOnFlingListener(null);
        }
        if (recyclerView != null) {
            t2 t2Var = this.f124621h;
            if (t2Var != null) {
                recyclerView.U0(t2Var);
            } else {
                o.o("onScrollListener");
                throw null;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 recycler, e3 state) {
        o.g(recycler, "recycler");
        o.g(state, "state");
        ((g) this.f124624n).f281628c = false;
        removeAndRecycleAllViews(recycler);
        if (getItemCount() > 0) {
            this.f124620g = q(this.f124620g);
            r(recycler);
        }
    }

    public final int p(int i16) {
        int itemCount;
        int width;
        int width2;
        int iOrdinal = this.f124618e.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                width2 = getWidth();
            } else if (iOrdinal == 2) {
                itemCount = (getItemCount() - 1) - i16;
                width = getHeight();
            } else {
                if (iOrdinal != 3) {
                    throw new j();
                }
                width2 = getHeight();
            }
            return i16 * width2;
        }
        itemCount = (getItemCount() - 1) - i16;
        width = getWidth();
        return width * itemCount;
    }

    public final int q(int i16) {
        int iOrdinal = this.f124618e.ordinal();
        return (iOrdinal == 0 || iOrdinal == 1) ? Math.max(Math.min(getWidth() * (getItemCount() - 1), i16), 0) : Math.max(Math.min(getHeight() * (getItemCount() - 1), i16), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(androidx.recyclerview.widget.w2 r25) {
        /*
            Method dump skipped, instructions count: 987
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.manager.ad.AdStackLayoutManager.r(androidx.recyclerview.widget.w2):void");
    }

    public final void s(View view) {
        view.setRotationY(0.0f);
        view.setRotationX(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/manager/ad/AdStackLayoutManager", "resetViewAnimateProperty", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/manager/ad/AdStackLayoutManager", "resetViewAnimateProperty", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 recycler, e3 state) {
        o.g(recycler, "recycler");
        o.g(state, "state");
        int i17 = this.f124620g + i16;
        int iQ = q(i17);
        this.f124620g = iQ;
        int i18 = (iQ - i17) + i16;
        if (i18 == 0) {
            return 0;
        }
        detachAndScrapAttachedViews(recycler);
        r(recycler);
        return i18;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        if (i16 >= 0 && i16 < getItemCount()) {
            this.f124620g = p(i16);
            requestLayout();
            return;
        }
        throw new ArrayIndexOutOfBoundsException(i16 + " is out of bound [0.." + getItemCount() + "-1]");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 recycler, e3 e3Var) {
        o.g(recycler, "recycler");
        int i17 = this.f124620g + i16;
        int iQ = q(i17);
        this.f124620g = iQ;
        int i18 = (iQ - i17) + i16;
        if (i18 == 0) {
            return 0;
        }
        detachAndScrapAttachedViews(recycler);
        r(recycler);
        return i18;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        o.g(recyclerView, "recyclerView");
        if (i16 >= 0 && i16 < getItemCount()) {
            this.f124626p = true;
            t(i16, recyclerView, true);
            return;
        }
        throw new ArrayIndexOutOfBoundsException(i16 + " is out of bound [0.." + getItemCount() + "-1]");
    }

    public final void t(int i16, RecyclerView recyclerView, boolean z16) {
        int iP = p(i16);
        int iOrdinal = this.f124618e.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (z16) {
                recyclerView.smoothScrollBy(iP - this.f124620g, 0);
                return;
            } else {
                recyclerView.scrollBy(iP - this.f124620g, 0);
                return;
            }
        }
        if (z16) {
            recyclerView.smoothScrollBy(0, iP - this.f124620g);
        } else {
            recyclerView.scrollBy(0, iP - this.f124620g);
        }
    }
}
