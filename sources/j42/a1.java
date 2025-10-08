package j42;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.RingProgressView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dz0.d2;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import pp2.wa;
import sf2.j5;
import tw4.u7;

/* loaded from: classes2.dex */
public abstract class a1 {

    /* renamed from: a */
    public static final int f276603a = a3.f181960a.getResources().getDisplayMetrics().heightPixels;

    /* renamed from: b */
    public static final Rect f276604b = new Rect();

    /* renamed from: c */
    public static long f276605c = -1;

    /* renamed from: d */
    public static final oh5.g f276606d = oh5.h.a(x0.f276643d);

    /* renamed from: e */
    public static final oh5.g f276607e = oh5.h.a(y0.f276644d);

    /* renamed from: f */
    public static final oh5.g f276608f = oh5.h.a(t0.f276638d);

    /* renamed from: g */
    public static final oh5.g f276609g = oh5.h.a(v0.f276641d);

    public static oh5.l a(Activity activity, float f16, int i16, String str, long j16, int i17, int i18, int i19, Object obj) {
        int i26;
        int i27;
        String str2 = (i19 & 4) != 0 ? "" : str;
        int i28 = (i19 & 16) != 0 ? 0 : i17;
        int i29 = (i19 & 32) != 0 ? 0 : i18;
        kotlin.jvm.internal.o.g(activity, "<this>");
        boolean z16 = activity.getResources().getConfiguration().orientation == 1;
        oh5.g gVar = f276609g;
        if (i29 == 0) {
            if (((Boolean) ((oh5.n) gVar).getValue()).booleanValue()) {
                i29 = activity.getResources().getDisplayMetrics().widthPixels;
            } else if (!z16 ? (i29 = activity.getResources().getDisplayMetrics().widthPixels) < (i27 = activity.getResources().getDisplayMetrics().heightPixels) : (i29 = activity.getResources().getDisplayMetrics().widthPixels) > (i27 = activity.getResources().getDisplayMetrics().heightPixels)) {
                i29 = i27;
            }
        }
        int iIntValue = i16 - ((Number) ((oh5.n) f276608f).getValue()).intValue();
        float f17 = i16;
        float f18 = i29;
        float f19 = (f17 * 1.0f) / f18;
        oh5.g gVar2 = f276607e;
        float fIntValue = ((iIntValue - ((Number) ((oh5.n) gVar2).getValue()).intValue()) * 1.0f) / f18;
        float f26 = (iIntValue * 1.0f) / f18;
        boolean z17 = z16;
        float fP = ((iIntValue - p()) * 1.0f) / f18;
        float f27 = 0.45f * f17;
        int iB = fi5.d.b(0.05f * f17);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = new oh5.o(0, 0, 17);
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        h0Var2.f292782d = new oh5.l(Integer.valueOf(i29), Integer.valueOf(i29));
        if (Float.isNaN(f16)) {
            b(h0Var2, i29, i29);
            c(h0Var, ((Number) ((oh5.n) gVar2).getValue()).intValue(), 0, 48);
            ah0.z.a(np2.b.f313277b, "calculateMedia_radio_error", false, null, null, false, false, new u0(str2, j16), 60, null);
            i26 = -2;
        } else {
            int i36 = 1;
            int i37 = i28 & 1;
            if (i37 != 0 || ((Boolean) ((oh5.n) gVar).getValue()).booleanValue()) {
                if (f16 >= f19) {
                    b(h0Var2, fi5.d.b(f17 / f16), i16);
                } else {
                    b(h0Var2, i29, fi5.d.b(f18 * f16));
                }
                c(h0Var, 0, 0, 17);
                i26 = i37 != 0 ? -100 : -1;
            } else {
                if (f16 >= f19) {
                    b(h0Var2, i29, fi5.d.b(f18 * f16));
                    c(h0Var, 0, 0, 17);
                } else {
                    i36 = 2;
                    if (f26 < f16) {
                        b(h0Var2, fi5.d.b(f17 / f16), i16);
                        c(h0Var, 0, 0, 17);
                    } else if (fIntValue < f16) {
                        b(h0Var2, i29, iIntValue);
                        c(h0Var, 0, 0, 48);
                        i26 = 3;
                    } else {
                        float f28 = f18 * f16;
                        if (f27 - (f28 / 2) >= ((Number) ((oh5.n) gVar2).getValue()).intValue()) {
                            b(h0Var2, i29, fi5.d.b(f28));
                            c(h0Var, -iB, 0, 17);
                            i26 = 4;
                        } else if (fIntValue <= f16 || f16 < 1.7777778f) {
                            b(h0Var2, i29, fi5.d.b(f28));
                            c(h0Var, p(), 0, 48);
                            i26 = 6;
                        } else {
                            b(h0Var2, i29, fi5.d.b(f18 * fP));
                            c(h0Var, p(), 0, 48);
                            i26 = 5;
                        }
                    }
                }
                i26 = i36;
            }
        }
        m2.j("FinderExt", "calculateMediaLayoutParams: source=" + i26 + ", tag=" + str2 + ", screen:[" + i29 + ',' + i16 + "]@" + f19 + ", videoRadio=" + f16 + ", parentLayoutParams:[" + ((Number) ((oh5.o) h0Var.f292782d).f319915d).intValue() + ',' + ((Number) ((oh5.o) h0Var.f292782d).f319916e).intValue() + ',' + ((Number) ((oh5.o) h0Var.f292782d).f319917f).intValue() + "] childLayoutParams:[" + ((Number) ((oh5.l) h0Var2.f292782d).f319907d).intValue() + ',' + ((Number) ((oh5.l) h0Var2.f292782d).f319908e).intValue() + "], isPortrait=" + z17, null);
        return new oh5.l(h0Var.f292782d, h0Var2.f292782d);
    }

    public static final void b(kotlin.jvm.internal.h0 h0Var, int i16, int i17) {
        h0Var.f292782d = new oh5.l(Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public static final void c(kotlin.jvm.internal.h0 h0Var, int i16, int i17, int i18) {
        h0Var.f292782d = new oh5.o(Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
    }

    public static final void d(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.S9).getValue()).p()).intValue() == 1) {
            v(view);
        }
    }

    public static final String e(TextPaint textPaint, String str, int i16, int i17) {
        kotlin.jvm.internal.o.g(textPaint, "<this>");
        if (str == null || x8.K0(str)) {
            return str == null ? "" : str;
        }
        try {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = a3.f181960a;
            ((w90.e) xVar).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str);
            if (new StaticLayout(spannableStringI, 0, spannableStringI.length(), textPaint, i17, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() <= 1) {
                return str;
            }
            String strSubstring = str.substring(0, new StaticLayout(spannableStringI, 0, spannableStringI.length(), textPaint, i16, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineEnd(0));
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            return strSubstring.concat("\u2026");
        } catch (Throwable th6) {
            m2.n("FinderExt", th6, "ellipseText: ".concat(str), new Object[0]);
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x02c7 A[LOOP:2: B:216:0x00ec->B:323:0x02c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x02d9 A[EDGE_INSN: B:335:0x02d9->B:325:0x02d9 BREAK  A[LOOP:2: B:216:0x00ec->B:323:0x02c7], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tencent.mm.plugin.finder.assist.q0 f(androidx.recyclerview.widget.RecyclerView r35, int r36, int r37, java.util.Set r38) {
        /*
            Method dump skipped, instructions count: 826
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j42.a1.f(androidx.recyclerview.widget.RecyclerView, int, int, java.util.Set):com.tencent.mm.plugin.finder.assist.q0");
    }

    public static com.tencent.mm.plugin.finder.assist.q0 g(RecyclerView recyclerView, int i16, int i17, Set set, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i16 = Integer.MIN_VALUE;
        }
        if ((i18 & 2) != 0) {
            i17 = Integer.MIN_VALUE;
        }
        if ((i18 & 4) != 0) {
            set = i0.f276624b;
        }
        return f(recyclerView, i16, i17, set);
    }

    public static final RefreshLoadMoreLayout h(ViewGroup viewGroup) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutH;
        kotlin.jvm.internal.o.g(viewGroup, "<this>");
        int childCount = viewGroup.getChildCount();
        int i16 = 0;
        while (true) {
            if (i16 >= childCount) {
                return null;
            }
            View childAt = viewGroup.getChildAt(i16);
            if (childAt != null) {
                if (childAt instanceof RefreshLoadMoreLayout) {
                    return (RefreshLoadMoreLayout) childAt;
                }
                ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                if (viewGroup2 != null && (refreshLoadMoreLayoutH = h(viewGroup2)) != null) {
                    return refreshLoadMoreLayoutH;
                }
            }
            i16++;
        }
    }

    public static final View i(ViewGroup viewGroup, int i16, Object tag) {
        View viewI;
        kotlin.jvm.internal.o.g(viewGroup, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        int childCount = viewGroup.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = viewGroup.getChildAt(i17);
            if (kotlin.jvm.internal.o.b(tag, childAt.getTag(i16))) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (viewI = i((ViewGroup) childAt, i16, tag)) != null) {
                return viewI;
            }
        }
        return null;
    }

    public static final int j(RecyclerView recyclerView, boolean z16, int i16, int i17) {
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        if (!z16) {
            return i16;
        }
        Rect rect = new Rect();
        h3 h3VarP0 = recyclerView.p0(i16, false);
        View view = h3VarP0 != null ? h3VarP0.itemView : null;
        if (view != null) {
            view.getGlobalVisibleRect(rect);
        }
        return rect.height() >= (view != null ? view.getHeight() : 0) / 2 ? i16 : j(recyclerView, true, i16 + i17, i17);
    }

    public static final String k(TextView textView, Context context, int i16, String str, int i17) {
        int length;
        int lineEnd;
        kotlin.jvm.internal.o.g(textView, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        if (i17 <= 0 || str == null) {
            return str;
        }
        StaticLayout staticLayout = new StaticLayout(str, 0, str.length(), textView.getPaint(), i16, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true);
        if (staticLayout.getLineCount() < i17) {
            return str;
        }
        if (i17 > 1) {
            lineEnd = staticLayout.getLineEnd(i17 - 2);
            length = staticLayout.getLineEnd(i17 - 1);
        } else {
            length = str.length();
            lineEnd = 0;
        }
        String string = context.getString(R.string.ctg);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        StaticLayout staticLayout2 = new StaticLayout(str, lineEnd, length, textView.getPaint(), (int) (i16 - textView.getPaint().measureText(string)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true);
        if (staticLayout2.getLineCount() <= 0) {
            return str;
        }
        String strSubstring = str.substring(0, staticLayout2.getLineEnd(0));
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring.concat(string);
    }

    public static final List l(DataBuffer dataBuffer, int i16, di5.l lVar) {
        int i17 = 0;
        if (lVar == null) {
            ArrayList arrayList = new ArrayList();
            int i18 = 0;
            for (Object obj : dataBuffer) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                if (i18 >= i16) {
                    arrayList.add(obj);
                }
                i18 = i19;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : dataBuffer) {
            int i26 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            j5 j5Var = (j5) obj2;
            if (i17 >= i16 && ((Boolean) lVar.invoke(j5Var)).booleanValue()) {
                arrayList2.add(j5Var);
            }
            i17 = i26;
        }
        return arrayList2;
    }

    public static final List m(RecyclerView recyclerView, int i16, int i17) {
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        LinkedList linkedList = new LinkedList();
        if (i16 < 0 || i17 < 0 || i16 > i17) {
            return ph5.n0.T0(linkedList);
        }
        Object adapter = recyclerView.getAdapter();
        if (adapter instanceof WxRecyclerAdapter) {
            WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
            List data = wxRecyclerAdapter.getData();
            if (i16 <= i17) {
                while (true) {
                    int iX = i16 - wxRecyclerAdapter.X();
                    if (iX >= 0 && iX < data.size()) {
                        c75.c cVar = (c75.c) data.get(iX);
                        if (cVar.getItemId() != 0 && (cVar instanceof j5)) {
                            h42.q qVar = new h42.q((j5) cVar, iX, null, 4, null);
                            c75.v0 v0Var = (c75.v0) wxRecyclerAdapter.f200368y.get(cVar.getItemId());
                            if (v0Var != null) {
                                qVar.f258960c = v0Var;
                            }
                            linkedList.add(qVar);
                        }
                    }
                    if (i16 == i17) {
                        break;
                    }
                    i16++;
                }
            }
        } else if (adapter instanceof wa) {
            wa waVar = (wa) adapter;
            List data2 = waVar.getData();
            if (i16 <= i17) {
                while (true) {
                    int iL = waVar.l(i16);
                    if (iL >= 0 && iL < data2.size()) {
                        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) data2.get(iL);
                        if (baseFinderFeed.getItemId() != 0) {
                            linkedList.add(new h42.q(baseFinderFeed, iL, null, 4, null));
                        }
                    }
                    if (i16 == i17) {
                        break;
                    }
                    i16++;
                }
            }
        }
        return ph5.n0.T0(linkedList);
    }

    public static final Point n(View view, View parent) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(parent, "parent");
        view.measure(View.MeasureSpec.makeMeasureSpec(parent.getWidth(), 0), View.MeasureSpec.makeMeasureSpec(parent.getHeight(), 0));
        return new Point(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public static final int o(TextView textView) {
        kotlin.jvm.internal.o.g(textView, "<this>");
        Rect rect = new Rect();
        textView.getPaint().getTextBounds("\u5168", 0, 1, rect);
        return rect.width();
    }

    public static final int p() {
        return ((Number) ((oh5.n) f276606d).getValue()).intValue();
    }

    public static final int q(TextView textView, int i16) {
        if (textView != null && textView.getVisibility() == 0) {
            return ((int) textView.getPaint().measureText(textView.getText().toString())) + i16;
        }
        return 0;
    }

    public static final oh5.l r(RecyclerView recyclerView, boolean z16) {
        int iW;
        int iY;
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            Integer numE0 = ph5.z.e0(staggeredGridLayoutManager.u(null));
            iW = numE0 != null ? numE0.intValue() : 0;
            Integer numC0 = ph5.z.c0(staggeredGridLayoutManager.v(null));
            iY = numC0 != null ? numC0.intValue() : 0;
        } else {
            if (!(layoutManager instanceof LinearLayoutManager)) {
                return new oh5.l(-1, -1);
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iW = linearLayoutManager.w();
            iY = linearLayoutManager.y();
        }
        int iJ = j(recyclerView, z16, iW, 1);
        int iJ2 = j(recyclerView, z16, iY, -1);
        Rect rect = new Rect();
        if (iW <= iY) {
            int i16 = iW;
            while (true) {
                h3 h3VarO0 = recyclerView.o0(i16);
                c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
                View childAt = layoutManager.getChildAt(i16);
                if (childAt != null) {
                    boolean z17 = childAt.isShown() && childAt.getAlpha() > 0.0f && childAt.getLocalVisibleRect(rect);
                    Object obj = s0Var != null ? s0Var.f20435i : null;
                    if ((!(obj instanceof BaseFinderFeed) && obj != null) || !z17) {
                        if (i16 == iW) {
                            iJ++;
                        } else {
                            iJ2--;
                        }
                    }
                }
                if (i16 == iY) {
                    break;
                }
                i16++;
            }
        }
        m2.j("FinderExt", "profileScroll realFirstVisibleItemPosition: " + iJ + ", realLastVisibleItemPosition: " + iJ2, null);
        return new oh5.l(Integer.valueOf(iJ), Integer.valueOf(iJ2));
    }

    public static final int s(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        int width = view.getWidth();
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        return (width > 0 || view2 == null) ? width : n(view, view2).x;
    }

    public static final s9 t(RecyclerView recyclerView, Intent data, BaseFeedLoader feedLoader, boolean z16, di5.l lVar) {
        com.tencent.mm.protobuf.g gVar;
        int i16;
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        c2 adapter = recyclerView.getAdapter();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        feedLoader.initBackCache(data);
        s9 backCache = feedLoader.getBackCache();
        if ((adapter instanceof WxRecyclerAdapter) && backCache != null) {
            ArrayList arrayList = backCache.f102466a;
            if (!x8.L0(arrayList) && (gVar = backCache.f102467b) != null) {
                WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
                int iX = wxRecyclerAdapter.X();
                DataBuffer<T> dataList = feedLoader.getDataList();
                List listL = l(dataList, 0, lVar);
                if (listL.size() != arrayList.size()) {
                    Iterator it = listL.iterator();
                    while (it.hasNext()) {
                        dataList.remove((j5) it.next());
                    }
                    dataList.addAll(arrayList);
                    if (z16) {
                        feedLoader.setLastBuffer(gVar);
                    }
                    wxRecyclerAdapter.notifyDataSetChanged();
                }
                int i17 = backCache.f102468c;
                if (i17 >= 0) {
                    if (((j5) ph5.n0.Y(arrayList, i17)) != null) {
                        Iterator it5 = dataList.iterator();
                        i16 = 0;
                        while (true) {
                            if (!it5.hasNext()) {
                                i16 = -1;
                                break;
                            }
                            j5 j5Var = (j5) it5.next();
                            if (j5Var.getItemId() == j5Var.getItemId()) {
                                break;
                            }
                            i16++;
                        }
                    } else {
                        i16 = 0;
                    }
                    if (layoutManager instanceof StaggeredGridLayoutManager) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(0);
                        arrayList2.add(Integer.valueOf(i16 + iX));
                        Collections.reverse(arrayList2);
                        ie0.a.d(staggeredGridLayoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ext/FinderViewExtKt", "mergeBackCacheAndNotify", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/content/Intent;Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;ZLkotlin/jvm/functions/Function1;)Lcom/tencent/mm/plugin/finder/feed/model/LoaderCache;", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        staggeredGridLayoutManager.O(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                        ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/ext/FinderViewExtKt", "mergeBackCacheAndNotify", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/content/Intent;Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;ZLkotlin/jvm/functions/Function1;)Lcom/tencent/mm/plugin/finder/feed/model/LoaderCache;", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    } else if (layoutManager instanceof LinearLayoutManager) {
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList3.add(0);
                        arrayList3.add(Integer.valueOf(i16 + iX));
                        Collections.reverse(arrayList3);
                        ie0.a.d(linearLayoutManager, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ext/FinderViewExtKt", "mergeBackCacheAndNotify", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/content/Intent;Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;ZLkotlin/jvm/functions/Function1;)Lcom/tencent/mm/plugin/finder/feed/model/LoaderCache;", "Undefined", "scrollToPositionWithOffset", "(II)V");
                        linearLayoutManager.P(((Integer) arrayList3.get(0)).intValue(), ((Integer) arrayList3.get(1)).intValue());
                        ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/ext/FinderViewExtKt", "mergeBackCacheAndNotify", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/content/Intent;Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;ZLkotlin/jvm/functions/Function1;)Lcom/tencent/mm/plugin/finder/feed/model/LoaderCache;", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    }
                }
                m2.j("FinderExt", "mergeBackCacheAndNotify, pos:" + i17 + ", headCount:" + iX, null);
                return backCache;
            }
        }
        return null;
    }

    public static s9 u(RecyclerView recyclerView, Intent data, BaseFeedLoader feedLoader, boolean z16, di5.l lVar, int i16, Object obj) {
        com.tencent.mm.protobuf.g gVar;
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        if ((i16 & 8) != 0) {
            lVar = null;
        }
        kotlin.jvm.internal.o.g(recyclerView, "<this>");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        feedLoader.initBackCache(data);
        s9 backCache = feedLoader.getBackCache();
        if (backCache == null) {
            return null;
        }
        ArrayList arrayList = backCache.f102466a;
        if (x8.L0(arrayList) || (gVar = backCache.f102467b) == null) {
            return null;
        }
        DataBuffer<T> dataList = feedLoader.getDataList();
        List listL = l(dataList, 0, lVar);
        if (listL.size() != arrayList.size()) {
            Iterator it = listL.iterator();
            while (it.hasNext()) {
                dataList.remove((j5) it.next());
            }
            dataList.addAll(arrayList);
            if (z16) {
                feedLoader.setLastBuffer(gVar);
            }
            c2 adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
        return backCache;
    }

    public static final void v(View view) {
        if (view != null) {
            view.performHapticFeedback(4);
        }
    }

    public static void w(TextView textView, int i16, int i17, int i18, boolean z16, int i19, Object obj) {
        String strO;
        if ((i19 & 4) != 0) {
            i18 = 2;
        }
        if ((i19 & 8) != 0) {
            z16 = false;
        }
        Context context = textView != null ? textView.getContext() : null;
        if (context == null) {
            return;
        }
        if (i17 == 0) {
            textView.setVisibility(8);
            return;
        }
        ((d2) ((pa) bv4.n0.c(pa.class))).getClass();
        if (i18 == 1) {
            Pattern pattern = ah0.v.f3296a;
            strO = w2.i(i17);
        } else {
            strO = w2.o(i17, z16);
        }
        textView.setText(context.getResources().getString(i16, strO));
    }

    public static final void x(Context context, String wording) {
        kotlin.jvm.internal.o.g(context, "<this>");
        kotlin.jvm.internal.o.g(wording, "wording");
        u7.f(context, wording, w0.f276642a);
    }

    public static final void y(i1 i1Var, Context context) {
        kotlin.jvm.internal.o.g(i1Var, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        if (context instanceof Activity) {
            if (((Activity) context).isFinishing() || !i1Var.i()) {
                m2.j("FinderExt", "context is finishing or not showing :" + i1Var.i(), null);
            } else {
                try {
                    i1Var.j();
                } catch (Exception e16) {
                    m2.m("FinderExt", "", e16);
                }
            }
        }
    }

    public static final void z(RingProgressView ringProgressView, int i16, String source, String tag) {
        kotlin.jvm.internal.o.g(ringProgressView, "<this>");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(tag, "tag");
        if (ringProgressView.getProgress() != i16) {
            m2.j(tag, "[refreshPostProgress] source:" + source + " progress:" + ringProgressView.getProgress() + " postProgress:" + i16, null);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(ringProgressView.getProgress(), i16);
            valueAnimatorOfInt.addUpdateListener(new z0(ringProgressView));
            ValueAnimator duration = valueAnimatorOfInt.setDuration(400L);
            if (duration != null) {
                duration.start();
            }
        }
    }
}
