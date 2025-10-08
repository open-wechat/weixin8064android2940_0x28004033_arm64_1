package t42;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Looper;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.tavkit.component.TAVPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.l71;
import wq4.w26;
import wq4.xo5;
import wq4.zb5;
import wq4.zc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public abstract class a7 extends UIComponent {

    /* renamed from: t */
    public static final y5 f360765t = new y5(null);

    /* renamed from: u */
    public static final float f360766u = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.dv);

    /* renamed from: v */
    public static final float f360767v = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.bl);

    /* renamed from: w */
    public static final HashMap f360768w = new HashMap();

    /* renamed from: x */
    public static final String f360769x = "priority_group";

    /* renamed from: d */
    public final oh5.g f360770d;

    /* renamed from: e */
    public final com.tencent.mm.sdk.platformtools.q3 f360771e;

    /* renamed from: f */
    public final HashMap f360772f;

    /* renamed from: g */
    public final oh5.g f360773g;

    /* renamed from: h */
    public final int f360774h;

    /* renamed from: i */
    public final int f360775i;

    /* renamed from: m */
    public final int f360776m;

    /* renamed from: n */
    public di5.l f360777n;

    /* renamed from: o */
    public final SparseIntArray f360778o;

    /* renamed from: p */
    public final ConcurrentHashMap f360779p;

    /* renamed from: q */
    public final ConcurrentHashMap f360780q;

    /* renamed from: r */
    public final HashMap f360781r;

    /* renamed from: s */
    public final com.tencent.mm.sdk.platformtools.c0 f360782s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f360770d = oh5.h.a(j6.f361023d);
        this.f360771e = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f360772f = new HashMap();
        this.f360773g = oh5.h.a(new x6(this));
        this.f360774h = R.id.eeo;
        this.f360775i = R.id.eel;
        this.f360776m = R.id.eek;
        this.f360778o = new SparseIntArray();
        this.f360779p = new ConcurrentHashMap();
        this.f360780q = new ConcurrentHashMap();
        this.f360781r = new HashMap();
        this.f360782s = new com.tencent.mm.sdk.platformtools.c0(5);
    }

    public static final y42.l0 B3(a7 a7Var, FinderJumpInfo finderJumpInfo, BaseFinderFeed baseFinderFeed, String str, y42.t tVar, int i16, long j16, y42.y0 y0Var) {
        Object next;
        a7Var.getClass();
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        l0Var.f429616f = baseFinderFeed;
        l0Var.f429619i = str;
        l0Var.f429628r = tVar.f429707c;
        l0Var.f429629s = i16;
        l0Var.f429617g = j16;
        String str2 = tVar.f429710f;
        kotlin.jvm.internal.o.g(str2, "<set-?>");
        l0Var.f429626p = str2;
        l0Var.S = y0Var;
        LinkedList<w26> style = l0Var.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            w26 w26Var = (w26) next;
            if (w26Var.getInteger(2) == i16 && w26Var.getInteger(1) == tVar.f429707c) {
                break;
            }
        }
        w26 w26Var2 = (w26) next;
        int integer = w26Var2 != null ? w26Var2.getInteger(11) : 0;
        l0Var.f429631u = integer;
        l0Var.f429630t = integer * 1000;
        l0Var.f429636z = w26Var2 != null && w26Var2.getInteger(12) == 1;
        l0Var.B = w26Var2 != null ? w26Var2.getInteger(20) : 0;
        l0Var.E = (w26Var2 != null ? w26Var2.getInteger(14) : 0) / 1000;
        l0Var.F = (w26Var2 != null ? w26Var2.getInteger(15) : 0) / 1000;
        l0Var.f429614d0 = w26Var2 != null ? (l71) w26Var2.getCustom(51) : null;
        HashMap map = f360768w;
        AppCompatActivity activity = a7Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        int i17 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).f126830m;
        BaseFinderFeed baseFinderFeed2 = l0Var.f429616f;
        f6 f6Var = new f6(baseFinderFeed2 != null ? baseFinderFeed2.getItemId() : 0L, i17, l0Var.f429628r, l0Var.f429629s);
        Object z7Var = map.get(f6Var);
        if (z7Var == null) {
            z7Var = new z7();
            map.put(f6Var, z7Var);
        }
        l0Var.f429606J = (z7) z7Var;
        return l0Var;
    }

    public static final y42.i0 C3(a7 a7Var) {
        return (y42.i0) ((oh5.n) a7Var.f360770d).getValue();
    }

    public static final View D3(a7 a7Var, b52.j jVar, ViewGroup viewGroup, int i16, boolean z16, FinderJumpInfo finderJumpInfo, int i17, int i18) {
        View childAt;
        y42.l0 l0Var;
        FinderJumpInfo finderJumpInfo2;
        a7Var.getClass();
        d7 d7Var = (d7) jVar;
        d7Var.getClass();
        int iB = j7.G.b(i16, d7Var.f360858a);
        if (iB > 0) {
            if (z16) {
                String jump_id = finderJumpInfo.getJump_id();
                if (jump_id == null) {
                    jump_id = "";
                }
                int childCount = viewGroup.getChildCount();
                int i19 = 0;
                while (true) {
                    if (i19 >= childCount) {
                        childAt = null;
                        break;
                    }
                    childAt = viewGroup.getChildAt(i19);
                    Object tag = childAt.getTag(a7Var.f360774h);
                    b52.h hVar = tag instanceof b52.h ? (b52.h) tag : null;
                    String jump_id2 = (hVar == null || (l0Var = hVar.f12658g) == null || (finderJumpInfo2 = l0Var.f429607a) == null) ? null : finderJumpInfo2.getJump_id();
                    Object tag2 = childAt.getTag(a7Var.f360775i);
                    Integer num = tag2 instanceof Integer ? (Integer) tag2 : null;
                    if (i16 == (num != null ? num.intValue() : -1) && kotlin.jvm.internal.o.b(jump_id2, jump_id)) {
                        break;
                    }
                    i19++;
                }
                if (childAt == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.BaseAdFeedJumperUIC", "[getJumperView] containLayout:" + viewGroup.hashCode() + " layoutChild is null}", null);
                }
            } else {
                childAt = null;
            }
            if (childAt == null) {
                LinkedList linkedList = (LinkedList) a7Var.f360772f.get(Integer.valueOf(i16));
                viewInflate = linkedList != null ? (View) linkedList.poll() : null;
                if (viewInflate == null) {
                    viewInflate = ad.b(a7Var.getContext()).inflate(iB, viewGroup, false);
                }
            } else {
                viewInflate = childAt;
            }
            if (i17 == 5) {
                if (i18 == 0) {
                    ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) f360767v;
                } else {
                    ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams2).topMargin = (int) f360766u;
                }
            }
            if (!z16) {
                viewGroup.addView(viewInflate);
            }
        }
        return viewInflate;
    }

    public static final b52.h E3(a7 a7Var, View view, int i16, b52.j jVar) {
        int i17 = a7Var.f360774h;
        Object tag = view.getTag(i17);
        b52.h hVar = tag instanceof b52.h ? (b52.h) tag : null;
        if (hVar != null) {
            return hVar;
        }
        d7 d7Var = (d7) jVar;
        d7Var.getClass();
        b52.h hVarA = j7.G.a(i16, d7Var.f360858a);
        if (hVarA == null) {
            return null;
        }
        view.setTag(i17, hVarA);
        return hVarA;
    }

    public static /* synthetic */ int R3(a7 a7Var, BaseFinderFeed baseFinderFeed, c75.s0 s0Var, String str, boolean z16, y42.y0 y0Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBindView");
        }
        if ((i16 & 4) != 0) {
            str = "timeline";
        }
        String str2 = str;
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if ((i16 & 16) != 0) {
            y0Var = null;
        }
        return a7Var.P3(baseFinderFeed, s0Var, str2, z17, y0Var);
    }

    public boolean F3() {
        return true;
    }

    public final void G3(c75.s0 holder, di5.l callback) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(callback, "callback");
        a20 a20Var = a20.f118939a;
        if (!((Boolean) ((o32.g) ((oh5.n) a20.H8).getValue()).p()).booleanValue()) {
            b52.h hVar = (b52.h) this.f360779p.get(Integer.valueOf(holder.hashCode()));
            if (hVar != null) {
                callback.invoke(hVar);
                return;
            }
            return;
        }
        b52.i iVar = (b52.i) this.f360780q.get(Integer.valueOf(holder.hashCode()));
        if (iVar != null) {
            Iterator it = iVar.f12670d.entrySet().iterator();
            while (it.hasNext()) {
                callback.invoke((b52.h) ((Map.Entry) it.next()).getValue());
            }
        }
    }

    public final void I3(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        a20 a20Var = a20.f118939a;
        if (!((Boolean) ((o32.g) ((oh5.n) a20.H8).getValue()).p()).booleanValue()) {
            Iterator it = new HashMap(this.f360779p).entrySet().iterator();
            while (it.hasNext()) {
                b52.h hVar = (b52.h) ((Map.Entry) it.next()).getValue();
                kotlin.jvm.internal.o.d(hVar);
                callback.invoke(hVar);
            }
            return;
        }
        Iterator it5 = new HashMap(this.f360780q).entrySet().iterator();
        while (it5.hasNext()) {
            Iterator it6 = new HashMap(((b52.i) ((Map.Entry) it5.next()).getValue()).f12670d).entrySet().iterator();
            while (it6.hasNext()) {
                b52.h hVar2 = (b52.h) ((Map.Entry) it6.next()).getValue();
                kotlin.jvm.internal.o.d(hVar2);
                callback.invoke(hVar2);
            }
        }
    }

    public final xo5 J3(long j16) {
        g6 g6Var = (g6) this.f360782s.b(Long.valueOf(j16));
        if (g6Var != null) {
            return g6Var.f360942b;
        }
        return null;
    }

    public abstract y42.z0 K3(y42.l0 l0Var);

    public abstract Map L3();

    public abstract y42.u2 M3(y42.l0 l0Var, int i16);

    public final void N3(b52.h observer, c75.s0 holder, View view, y42.l0 infoEx, w26 w26Var) {
        kotlin.jvm.internal.o.g(observer, "observer");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
        StringBuilder sb6 = new StringBuilder("[initObserver] cur:[");
        sb6.append(infoEx.f429619i);
        sb6.append(':');
        sb6.append(ah0.v.t(itemId));
        sb6.append(':');
        sb6.append(holder.hashCode());
        sb6.append(':');
        sb6.append(view.hashCode());
        sb6.append(':');
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        sb6.append(finderJumpInfo.hashCode());
        sb6.append("] last:[");
        sb6.append(observer.f12656e);
        sb6.append(':');
        sb6.append(ah0.v.t(observer.f12657f));
        sb6.append(':');
        c75.s0 s0Var = observer.f12659h;
        sb6.append(s0Var != null ? s0Var.hashCode() : 0);
        sb6.append(':');
        View view2 = observer.f12655d;
        sb6.append(view2 != null ? view2.hashCode() : 0);
        sb6.append(':');
        y42.l0 l0Var = observer.f12658g;
        FinderJumpInfo finderJumpInfo2 = l0Var != null ? l0Var.f429607a : null;
        sb6.append(finderJumpInfo2 != null ? finderJumpInfo2.hashCode() : 0);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", sb6.toString(), null);
        observer.f12659h = holder;
        observer.f12655d = view;
        observer.f12660i = w26Var;
        y42.l0 l0Var2 = observer.f12658g;
        boolean zB = kotlin.jvm.internal.o.b(l0Var2 != null ? l0Var2.f429607a : null, finderJumpInfo);
        boolean z16 = observer.f12662n == null;
        boolean z17 = observer.f12663o == null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", "[setHandlers] isSameJumpInfo:" + zB + " eventHandlerIsNull:" + z16 + " cacheHandlerIsNull:" + z17, null);
        if (!zB || z16) {
            w26 w26Var2 = observer.f12660i;
            observer.f12662n = M3(infoEx, w26Var2 != null ? w26Var2.getInteger(2) : -1);
        }
        if (!zB || z17) {
            observer.f12663o = K3(infoEx);
        }
        String str = infoEx.f429619i;
        if (str == null) {
            str = "";
        }
        observer.f12656e = str;
        observer.f12657f = itemId;
        observer.f12658g = infoEx;
        observer.f12661m = finderJumpInfo.getBusiness_type();
        finderJumpInfo.getJumpinfo_type();
    }

    public void O3(BaseFinderFeed feed, c75.s0 holder, View view, y42.l0 infoEx, String source, b52.h observer) {
        Object next;
        FinderVideoLayout finderVideoLayout;
        zb5 zb5Var;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(observer, "observer");
        if (view == null) {
            return;
        }
        z7 z7Var = infoEx.f429606J;
        if (!(z7Var != null && z7Var.f361404a) && (infoEx.f429630t > 0 || infoEx.a())) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderFeedJumperBaseUIC", "onAfterBindView", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/FinderFeedJumperBaseUIC", "onAfterBindView", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Ljava/lang/String;Lcom/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (infoEx.f429628r == 10) {
            int iS = j42.a1.s(view);
            int height = view.getHeight();
            Object parent = view.getParent();
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            View view2 = parent instanceof View ? (View) parent : null;
            if (height <= 0 && view2 != null) {
                height = j42.a1.n(view, view2).y;
            }
            LinkedList<w26> style = infoEx.f429607a.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator<T> it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((w26) next).getInteger(2) == infoEx.f429629s) {
                        break;
                    }
                }
            }
            w26 w26Var = (w26) next;
            if (w26Var == null || (finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k)) == null || (zb5Var = (zb5) w26Var.getCustom(19)) == null) {
                return;
            }
            float measuredHeight = (finderVideoLayout.getMeasuredHeight() * (zb5Var.getInteger(1) / 100.0f)) - (height / 2);
            float measuredWidth = (finderVideoLayout.getMeasuredWidth() * (zb5Var.getInteger(0) / 100.0f)) - (iS / 2);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", "onAfterBindView viewWidth=" + iS + " height=" + height + " videoWidth=" + finderVideoLayout.getMeasuredWidth() + " videoHeight=" + finderVideoLayout.getMeasuredHeight() + " marginTop=" + measuredHeight + " marginLeft=" + measuredWidth, null);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = (int) measuredHeight;
                marginLayoutParams2.leftMargin = (int) measuredWidth;
                marginLayoutParams = marginLayoutParams2;
            }
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public final int P3(BaseFinderFeed feed, c75.s0 holder, String source, boolean z16, y42.y0 y0Var) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(source, "source");
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        long itemId = feed.getItemId();
        Context context = itemView.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) context;
        if (!F3()) {
            T3(holder);
            V3(holder);
            return 0;
        }
        y42.i0 i0Var = (y42.i0) ((oh5.n) this.f360770d).getValue();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.j0 j0VarI3 = i0Var.I3(itemId, ((jz) d05.z.f207384a.a(activity).a(jz.class)).f126830m);
        int iHashCode = holder.hashCode();
        int iHashCode2 = j0VarI3.hashCode();
        SparseIntArray sparseIntArray = this.f360778o;
        if (!z16 && sparseIntArray.get(iHashCode) == iHashCode2) {
            return 2;
        }
        T3(holder);
        V3(holder);
        e6 e6Var = new e6(this, holder, feed, source, 0L, y0Var, 8, null);
        this.f360781r.put(Integer.valueOf(iHashCode), e6Var);
        if (kotlin.jvm.internal.o.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            ah0.v.x(j0VarI3, mMActivity, e6Var);
        } else {
            itemView.post(new m6(j0VarI3, mMActivity, e6Var));
        }
        sparseIntArray.put(iHashCode, iHashCode2);
        return 1;
    }

    public final void Q3(BaseFinderFeed feed, long j16, c75.s0 holder, String source, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(source, "source");
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        feed.getItemId();
        Context context = itemView.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) context;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", "[onBindView] holder:" + holder.hashCode() + ", position:" + i16 + " itemView:" + itemView.hashCode() + ", commentID:" + j16 + ", feedID:" + feed.getFeedObject().getId(), null);
        if (!F3()) {
            T3(holder);
            V3(holder);
            return;
        }
        y42.i0 i0Var = (y42.i0) ((oh5.n) this.f360770d).getValue();
        long itemId = feed.getItemId();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.j0 j0VarE3 = i0Var.E3(itemId, j16, ((jz) d05.z.f207384a.a(activity).a(jz.class)).f126830m);
        int iHashCode = holder.hashCode();
        int iHashCode2 = j0VarE3.hashCode();
        SparseIntArray sparseIntArray = this.f360778o;
        if (sparseIntArray.get(iHashCode) == iHashCode2) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", "[onBindView] same data hash, skip on bind", null);
            return;
        }
        T3(holder);
        V3(holder);
        e6 e6Var = new e6(this, holder, feed, source, j16, null, 16, null);
        this.f360781r.put(Integer.valueOf(iHashCode), e6Var);
        if (kotlin.jvm.internal.o.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            ah0.v.x(j0VarE3, mMActivity, e6Var);
        } else {
            itemView.post(new l6(j0VarE3, mMActivity, e6Var));
        }
        sparseIntArray.put(iHashCode, iHashCode2);
    }

    public final void S3(c75.s0 holder, String source) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(source, "source");
        G3(holder, new p6(holder, source, this));
    }

    public final void T3(c75.s0 holder) {
        BaseFinderFeed baseFinderFeed;
        View view;
        kotlin.jvm.internal.o.g(holder, "holder");
        int iHashCode = holder.hashCode();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", "[recycleCacheForViewHolder] holder:" + iHashCode, null);
        this.f360778o.delete(iHashCode);
        ConcurrentHashMap concurrentHashMap = this.f360779p;
        b52.h hVar = (b52.h) concurrentHashMap.get(Integer.valueOf(iHashCode));
        if (hVar != null) {
            hVar.B(holder);
        }
        if (hVar != null && (view = hVar.f12655d) != null) {
            view.setTag(this.f360776m, "");
        }
        concurrentHashMap.remove(Integer.valueOf(iHashCode));
        ConcurrentHashMap concurrentHashMap2 = this.f360780q;
        b52.i iVar = (b52.i) concurrentHashMap2.get(Integer.valueOf(iHashCode));
        concurrentHashMap2.remove(Integer.valueOf(iHashCode));
        StringBuilder sb6 = new StringBuilder("[recycleCacheForViewHolder] holder:");
        sb6.append(holder.hashCode());
        sb6.append(" observerWrapper:");
        sb6.append(iVar != null ? Integer.valueOf(iVar.hashCode()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", sb6.toString(), null);
        if (hVar != null) {
            long j16 = hVar.f12657f;
            y42.l0 l0Var = hVar.f12658g;
            if (l0Var == null || (baseFinderFeed = l0Var.f429616f) == null) {
                return;
            }
            long j17 = l0Var.f429617g;
            baseFinderFeed.getFeedObject().getFeedObject().getAdFlag();
            Activity context = getContext();
            if ((context instanceof MMActivity ? (MMActivity) context : null) == null) {
                return;
            }
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            int i16 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).f126830m;
            oh5.g gVar = this.f360770d;
            androidx.lifecycle.j0 j0VarI3 = j17 == 0 ? ((y42.i0) ((oh5.n) gVar).getValue()).I3(j16, i16) : ((y42.i0) ((oh5.n) gVar).getValue()).E3(j16, j17, i16);
            e6 e6Var = (e6) this.f360781r.remove(Integer.valueOf(iHashCode));
            if (e6Var != null) {
                e6Var.f360882h = null;
                if (kotlin.jvm.internal.o.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                    j0VarI3.removeObserver(e6Var);
                } else {
                    new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new w6(j0VarI3, e6Var));
                }
            }
        }
    }

    public abstract Map U3();

    public final void V3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Iterator it = L3().entrySet().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = (ViewGroup) holder.itemView.findViewById(((Number) ((Map.Entry) it.next()).getValue()).intValue());
            if (viewGroup != null) {
                W3(holder, viewGroup, false);
                viewGroup.setVisibility(0);
            }
        }
    }

    public final void W3(c75.s0 s0Var, ViewGroup viewGroup, boolean z16) {
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (!z16) {
                Object tag = childAt.getTag(this.f360775i);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                int iIntValue = num != null ? num.intValue() : -1;
                if (iIntValue >= 0) {
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    HashMap map = this.f360772f;
                    Object linkedList = map.get(numValueOf);
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        map.put(numValueOf, linkedList);
                    }
                    ((LinkedList) linkedList).add(childAt);
                }
            }
            b52.i iVar = (b52.i) this.f360780q.get(Integer.valueOf(s0Var.hashCode()));
            if (iVar != null) {
                int iHashCode = childAt.hashCode();
                b52.h hVar = (b52.h) iVar.f12670d.remove(Integer.valueOf(iHashCode));
                StringBuilder sb6 = new StringBuilder("[removeObserver] key:");
                sb6.append(iHashCode);
                sb6.append(" observer:");
                sb6.append(hVar != null ? hVar.hashCode() : 0);
                sb6.append(" observerWrapper:");
                sb6.append(iVar.hashCode());
                com.tencent.mm.sdk.platformtools.m2.j("FeedJumperObserverWrapper", sb6.toString(), null);
            }
            StringBuilder sb7 = new StringBuilder("[removeAndRecycleView] holder:");
            sb7.append(s0Var.hashCode());
            sb7.append(" view:");
            sb7.append(childAt.hashCode());
            sb7.append(" observerWrapper:");
            sb7.append(iVar != null ? Integer.valueOf(iVar.hashCode()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", sb7.toString(), null);
        }
        if (z16) {
            return;
        }
        viewGroup.setTag(this.f360776m, "");
        viewGroup.removeAllViews();
    }

    public final void X3(c75.s0 holder) {
        boolean z16;
        FinderJumpInfo finderJumpInfo;
        zc2 zc2Var;
        zc2 zc2Var2;
        zc2 zc2Var3;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null || !j42.i0.y(baseFinderFeed.getFeedObject().getFeedObject(), false)) {
            return;
        }
        long itemId = baseFinderFeed.getItemId();
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.x1 x1Var = (com.tencent.mm.plugin.finder.viewmodel.component.x1) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.x1.class);
        if (x1Var != null) {
            x1Var.C3(itemId);
        }
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        int integer = jzVar != null ? jzVar.J3().getInteger(5) : 0;
        r42.b bVar = r42.b.f341954a;
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        r42.b.a(bVar, 3, itemId, integer, (object_extend == null || (zc2Var3 = (zc2) object_extend.getCustom(4)) == null) ? 0L : zc2Var3.getLong(1), false, "", 0, 0, false, null, TAVPlayer.VIDEO_PLAYER_HEIGHT, null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.viewmodel.component.x1 x1Var2 = (com.tencent.mm.plugin.finder.viewmodel.component.x1) d05.z.f207384a.a(activity).e(com.tencent.mm.plugin.finder.viewmodel.component.x1.class);
        if (x1Var2 != null) {
            FinderObject feed = baseFinderFeed.getFeedObject().getFeedObject();
            kotlin.jvm.internal.o.g(feed, "feed");
            zd2 object_extend2 = feed.getObject_extend();
            long j16 = (object_extend2 == null || (zc2Var2 = (zc2) object_extend2.getCustom(4)) == null) ? 0L : zc2Var2.getLong(1);
            zd2 object_extend3 = feed.getObject_extend();
            if (object_extend3 == null || (zc2Var = (zc2) object_extend3.getCustom(4)) == null) {
                z16 = false;
                finderJumpInfo = null;
            } else {
                z16 = false;
                finderJumpInfo = (FinderJumpInfo) zc2Var.getCustom(0);
            }
            boolean z17 = finderJumpInfo != null ? true : z16;
            if (j42.i0.y(feed, z16) && j16 != 0) {
                Boolean bool = (Boolean) ((LinkedHashMap) x1Var2.f128243e).get(Long.valueOf(feed.getId()));
                boolean zBooleanValue = bool != null ? bool.booleanValue() : z16;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AdTraceUIC", "checkHasReport feedId=" + ah0.v.t(feed.getId()) + " hasReport=" + zBooleanValue + " hasComponent=" + z17, null);
                ah0.z.a(np2.b.f313277b, "finderAdExposureReport", zBooleanValue, null, null, false, false, new com.tencent.mm.plugin.finder.viewmodel.component.w1(feed, j16, z17), 60, null);
            }
        }
        com.tencent.mm.plugin.finder.viewmodel.component.u1 u1VarA = com.tencent.mm.plugin.finder.viewmodel.component.u1.f127963d.a();
        FinderObject feed2 = baseFinderFeed.getFeedObject().getFeedObject();
        u1VarA.getClass();
        kotlin.jvm.internal.o.g(feed2, "feed");
        if (com.tencent.mm.plugin.finder.viewmodel.component.u1.f127964e.contains(Integer.valueOf(integer))) {
            com.tencent.mm.plugin.finder.viewmodel.component.r1 r1Var = (com.tencent.mm.plugin.finder.viewmodel.component.r1) u1VarA.f127966a.get(new com.tencent.mm.plugin.finder.viewmodel.component.s1(feed2.getId(), integer));
            if (r1Var == null || r1Var.f127591f < 3) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AdTraceMgr", "onFeedUnFocused return! unfocus without consume, dispatch and focus, commentScene=" + integer + " feedId=" + ah0.v.t(feed2.getId()), null);
                return;
            }
            r1Var.f127591f = 4;
            r1Var.f127595j = System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdTraceMgr", "onFeedUnFocused dispatchFeed=" + r1Var + " [unFocus-focus]=" + (r1Var.f127595j - r1Var.f127594i) + "ms", null);
        }
    }

    public final void Y3(long j16, long j17) {
        g6 g6Var = (g6) this.f360782s.c(Long.valueOf(j16), z6.f361403d);
        if (g6Var == null) {
            return;
        }
        g6Var.f360941a = j17;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        I3(new n6(newConfig));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.f360771e.removeCallbacksAndMessages(null);
        I3(r6.f361207d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f360770d = oh5.h.a(j6.f361023d);
        this.f360771e = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f360772f = new HashMap();
        this.f360773g = oh5.h.a(new x6(this));
        this.f360774h = R.id.eeo;
        this.f360775i = R.id.eel;
        this.f360776m = R.id.eek;
        this.f360778o = new SparseIntArray();
        this.f360779p = new ConcurrentHashMap();
        this.f360780q = new ConcurrentHashMap();
        this.f360781r = new HashMap();
        this.f360782s = new com.tencent.mm.sdk.platformtools.c0(5);
    }
}
