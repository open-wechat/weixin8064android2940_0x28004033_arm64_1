package com.tencent.mm.plugin.multitalk.ui.widget.avatar_view;

import ah0.v;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l83.i;
import l83.i0;
import l83.q;
import l83.r;
import l83.s;
import l83.t;
import l83.u;
import l83.x;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.c0;
import ph5.d0;
import ph5.n0;
import xb.a;
import xb.c;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010$\u001a\u00020#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u00a2\u0006\u0004\b'\u0010(J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R.\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR4\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u001b\u00a8\u0006)"}, d2 = {"Lcom/tencent/mm/plugin/multitalk/ui/widget/avatar_view/MultiTalkAvatarLayout;", "Landroid/widget/FrameLayout;", "", "visibility", "Loh5/f0;", "setVisibility", "Ll83/x;", "value", "f", "Ll83/x;", "getLayoutAdapter", "()Ll83/x;", "setLayoutAdapter", "(Ll83/x;)V", "layoutAdapter", "Lkotlin/Function2;", "", "g", "Ldi5/p;", "getOnMaxYChanged", "()Ldi5/p;", "setOnMaxYChanged", "(Ldi5/p;)V", "onMaxYChanged", "n", "I", "getBottomPanelHeight", "()I", "setBottomPanelHeight", "(I)V", "bottomPanelHeight", "o", "Loh5/g;", "getScreenHeight", "screenHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-multitalk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MultiTalkAvatarLayout extends FrameLayout {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f141553q = 0;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayMap f141554d;

    /* renamed from: e, reason: collision with root package name */
    public HashSet f141555e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public x layoutAdapter;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public p onMaxYChanged;

    /* renamed from: h, reason: collision with root package name */
    public int f141558h;

    /* renamed from: i, reason: collision with root package name */
    public int f141559i;

    /* renamed from: m, reason: collision with root package name */
    public String f141560m;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public int bottomPanelHeight;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final g screenHeight;

    /* renamed from: p, reason: collision with root package name */
    public int f141563p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTalkAvatarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f141554d = new ArrayMap();
        this.f141555e = new HashSet();
        this.onMaxYChanged = t.f296669d;
        this.f141558h = -1;
        this.f141559i = -1;
        this.screenHeight = h.a(new u(context));
    }

    private final int getScreenHeight() {
        return ((Number) ((n) this.screenHeight).getValue()).intValue();
    }

    public final void a() {
        if (getVisibility() == 8) {
            return;
        }
        if (getMeasuredWidth() > 0) {
            c();
        } else {
            requestLayout();
            post(new r(this));
        }
    }

    public final void b(l83.p pVar) {
        int i16;
        m2.j("MicroMsg.MT.MultiTalkAvatarLayout", "innerSelectUser: " + pVar.f296659g, null);
        int i17 = pVar.f296661i;
        if (this.f141558h != i17) {
            this.f141560m = pVar.f296659g.f141488b;
            i16 = i17;
        } else {
            this.f141560m = null;
            i16 = -1;
        }
        this.f141558h = i16;
        m2.j("MicroMsg.MT.MultiTalkAvatarLayout", "addView on avatar click: click " + pVar.f296659g.f141488b + ", idx: " + i17, null);
        x xVar = this.layoutAdapter;
        if (xVar != null) {
            xVar.a(this.f141555e, this.f141560m);
        }
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 1494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ui.widget.avatar_view.MultiTalkAvatarLayout.c():void");
    }

    public final void d(boolean z16) {
        List list;
        Object next;
        m2.j("MicroMsg.MT.MultiTalkAvatarLayout", "refreshLayout: forceUpdate " + z16, null);
        x xVar = this.layoutAdapter;
        if (xVar == null || (list = xVar.f296676d) == null) {
            return;
        }
        ArrayMap arrayMap = this.f141554d;
        ArrayList arrayList = new ArrayList(arrayMap.size());
        Iterator it = arrayMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((l83.p) ((Map.Entry) it.next()).getValue()).f296659g);
        }
        if (!TextUtils.isEmpty(this.f141560m)) {
            Iterator it5 = list.iterator();
            while (true) {
                if (it5.hasNext()) {
                    next = it5.next();
                    if (o.b(((com.tencent.mm.plugin.multitalk.ui.t) next).f141488b, this.f141560m)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (((com.tencent.mm.plugin.multitalk.ui.t) next) == null) {
                m2.j("MicroMsg.MT.MultiTalkAvatarLayout", "refreshLayout: current chosen user quit talking", null);
                this.f141558h = -1;
                this.f141560m = null;
            }
        }
        List<com.tencent.mm.plugin.multitalk.ui.t> listO0 = !z16 ? n0.o0(list, n0.V0(arrayList)) : list;
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            arrayList2.add(((com.tencent.mm.plugin.multitalk.ui.t) it6.next()).f141488b);
        }
        ArrayList arrayList3 = new ArrayList(d0.q(list, 10));
        Iterator it7 = list.iterator();
        while (it7.hasNext()) {
            arrayList3.add(((com.tencent.mm.plugin.multitalk.ui.t) it7.next()).f141488b);
        }
        Iterator it8 = n0.o0(arrayList2, n0.V0(arrayList3)).iterator();
        int i16 = 0;
        boolean z17 = false;
        while (it8.hasNext()) {
            l83.p pVar = (l83.p) arrayMap.remove((String) it8.next());
            if (pVar != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = pVar.d().animate();
                if (viewPropertyAnimatorAnimate != null) {
                    viewPropertyAnimatorAnimate.cancel();
                }
                removeView(pVar.f296654b);
                removeView(pVar.f296655c);
                removeView(pVar.f296656d);
                removeView(pVar.d());
                if (pVar.f296663k) {
                    removeView(pVar.b());
                }
                removeView(pVar.c());
            }
            z17 = true;
        }
        for (com.tencent.mm.plugin.multitalk.ui.t tVar : listO0) {
            l83.p pVar2 = (l83.p) arrayMap.get(tVar.f141488b);
            if (pVar2 != null) {
                com.tencent.mm.plugin.multitalk.ui.t tVar2 = pVar2.f296659g;
                if (tVar2.f141490d != tVar.f141490d || tVar2.a() != tVar.a()) {
                    z17 = true;
                }
                pVar2.e(tVar, z16);
            } else {
                pVar2 = null;
            }
            if (pVar2 == null) {
                String str = tVar.f141488b;
                if (arrayMap.containsKey(str)) {
                    m2.s("MicroMsg.MT.MultiTalkAvatarLayout", "already has this item", null);
                } else {
                    Context context = getContext();
                    o.f(context, "getContext(...)");
                    l83.p pVar3 = new l83.p(context, tVar);
                    arrayMap.put(str, pVar3);
                    q qVar = new q(pVar3, this);
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(i16, i16);
                    i0 i0Var = pVar3.f296654b;
                    addView(i0Var, layoutParams);
                    RelativeLayout relativeLayoutC = pVar3.c();
                    Context context2 = pVar3.f296653a;
                    addView(relativeLayoutC, new ViewGroup.LayoutParams(-1, context2.getResources().getDimensionPixelSize(R.dimen.f36539dj)));
                    i0Var.setOnClickListener(new i(qVar));
                    addView(pVar3.d());
                    addView(pVar3.f296655c, new ViewGroup.LayoutParams(context2.getResources().getDimensionPixelSize(R.dimen.f37390a73), context2.getResources().getDimensionPixelSize(R.dimen.f37390a73)));
                    addView(pVar3.f296656d, new ViewGroup.LayoutParams(context2.getResources().getDimensionPixelSize(R.dimen.f37390a73), context2.getResources().getDimensionPixelSize(R.dimen.f37390a73)));
                    if (pVar3.f296663k) {
                        addView(pVar3.b(), new ViewGroup.LayoutParams(-2, -2));
                        pVar3.b().setVisibility(4);
                    }
                }
                z17 = true;
            }
            i16 = 0;
        }
        int i17 = 0;
        for (Object obj : list) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            l83.p pVar4 = (l83.p) arrayMap.get(((com.tencent.mm.plugin.multitalk.ui.t) obj).f141488b);
            if (pVar4 != null) {
                pVar4.f296661i = i17;
            }
            i17 = i18;
        }
        if (!TextUtils.isEmpty(this.f141560m)) {
            l83.p pVar5 = (l83.p) arrayMap.get(this.f141560m);
            int i19 = pVar5 != null ? pVar5.f296661i : -1;
            boolean z18 = z17 || i19 != this.f141558h;
            this.f141558h = i19;
            z17 = z18;
        }
        if (z17) {
            a();
        }
    }

    public final void e(List list) {
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        int scrollY = view != null ? view.getScrollY() : 0;
        int screenHeight = (getScreenHeight() - this.bottomPanelHeight) + scrollY;
        HashSet hashSet = new HashSet(this.f141555e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            Rect rect = aVar.f422020c;
            int i16 = rect.bottom;
            String str = aVar.f422019b;
            if (i16 < scrollY || rect.top > screenHeight) {
                hashSet.remove(str);
            } else {
                hashSet.add(str);
            }
        }
        this.f141555e = hashSet;
        x xVar = this.layoutAdapter;
        if (xVar != null) {
            xVar.a(hashSet, this.f141560m);
        }
    }

    public final List f(ArrayMap arrayMap) {
        ArrayList arrayList = new ArrayList(arrayMap.size());
        Iterator it = arrayMap.entrySet().iterator();
        while (it.hasNext()) {
            l83.p pVar = (l83.p) ((Map.Entry) it.next()).getValue();
            i0 i0Var = pVar.f296654b;
            arrayList.add(new a(pVar.f296661i, pVar.f296659g.f141488b, new Rect((int) i0Var.getX(), (int) i0Var.getY(), (int) (i0Var.getX() + (i0Var.getWidth() * i0Var.getScaleX())), (int) (i0Var.getY() + (i0Var.getHeight() * i0Var.getScaleY())))));
        }
        return arrayList;
    }

    public final int getBottomPanelHeight() {
        return this.bottomPanelHeight;
    }

    public final x getLayoutAdapter() {
        return this.layoutAdapter;
    }

    public final p getOnMaxYChanged() {
        return this.onMaxYChanged;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        measureChildren(i16, i17);
        List listF = f(this.f141554d);
        int defaultSize = View.getDefaultSize(getSuggestedMinimumWidth(), i16);
        int i18 = this.f141558h;
        c cVar = c.f422021a;
        Integer numValueOf = Integer.valueOf(i18);
        Integer num = null;
        if (!(numValueOf.intValue() < ((ArrayList) listF).size())) {
            numValueOf = null;
        }
        cVar.b(listF, numValueOf != null ? numValueOf.intValue() : -1, defaultSize, this.bottomPanelHeight == 0 ? 0 : (getScreenHeight() - v.s(this)[1]) - this.bottomPanelHeight);
        Iterator it = listF.iterator();
        if (it.hasNext()) {
            Integer numValueOf2 = Integer.valueOf(((a) it.next()).f422020c.bottom);
            loop0: while (true) {
                num = numValueOf2;
                while (it.hasNext()) {
                    numValueOf2 = Integer.valueOf(((a) it.next()).f422020c.bottom);
                    if (num.compareTo(numValueOf2) < 0) {
                        break;
                    }
                }
            }
        }
        Integer num2 = num;
        setMeasuredDimension(defaultSize, (num2 != null ? num2.intValue() : 0) + this.bottomPanelHeight);
    }

    public final void setBottomPanelHeight(int i16) {
        this.bottomPanelHeight = i16;
    }

    public final void setLayoutAdapter(x xVar) {
        this.layoutAdapter = xVar;
        if (xVar == null) {
            return;
        }
        xVar.f296674b = new s(this);
    }

    public final void setOnMaxYChanged(p pVar) {
        o.g(pVar, "<set-?>");
        this.onMaxYChanged = pVar;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        if (i16 != 0) {
            m2.j("MicroMsg.MT.MultiTalkAvatarLayout", "setVisibility: clear visible user", null);
            this.f141555e.clear();
        } else {
            e(f(this.f141554d));
            d(true);
        }
    }
}
