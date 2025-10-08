package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import g4.d1;
import g4.o1;
import g4.x0;
import gl.d4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.WeakHashMap;
import n5.a1;
import n5.a2;
import n5.b1;
import n5.e2;
import n5.f2;
import n5.g2;
import n5.h1;
import n5.m1;
import n5.n1;
import n5.u0;
import n5.v0;
import n5.w0;
import n5.w1;
import n5.y0;
import n5.z0;
import t0.b;
import t0.e;
import t0.f;
import w3.r;

/* loaded from: classes12.dex */
public abstract class Transition implements Cloneable {
    public static final int[] H = {2, 1, 3, 4};
    public static final PathMotion I = new v0();

    /* renamed from: J */
    public static final ThreadLocal f8062J = new ThreadLocal();
    public boolean A;
    public boolean B;
    public ArrayList C;
    public ArrayList D;
    public h1 E;
    public a1 F;
    public PathMotion G;

    /* renamed from: d */
    public final String f8063d;

    /* renamed from: e */
    public long f8064e;

    /* renamed from: f */
    public long f8065f;

    /* renamed from: g */
    public TimeInterpolator f8066g;

    /* renamed from: h */
    public final ArrayList f8067h;

    /* renamed from: i */
    public final ArrayList f8068i;

    /* renamed from: m */
    public ArrayList f8069m;

    /* renamed from: n */
    public ArrayList f8070n;

    /* renamed from: o */
    public ArrayList f8071o;

    /* renamed from: p */
    public ArrayList f8072p;

    /* renamed from: q */
    public ArrayList f8073q;

    /* renamed from: r */
    public n1 f8074r;

    /* renamed from: s */
    public n1 f8075s;

    /* renamed from: t */
    public TransitionSet f8076t;

    /* renamed from: u */
    public int[] f8077u;

    /* renamed from: v */
    public ArrayList f8078v;

    /* renamed from: w */
    public ArrayList f8079w;

    /* renamed from: x */
    public boolean f8080x;

    /* renamed from: y */
    public final ArrayList f8081y;

    /* renamed from: z */
    public int f8082z;

    public Transition() {
        this.f8063d = getClass().getName();
        this.f8064e = -1L;
        this.f8065f = -1L;
        this.f8066g = null;
        this.f8067h = new ArrayList();
        this.f8068i = new ArrayList();
        this.f8069m = null;
        this.f8070n = null;
        this.f8071o = null;
        this.f8072p = null;
        this.f8073q = null;
        this.f8074r = new n1();
        this.f8075s = new n1();
        this.f8076t = null;
        this.f8077u = H;
        this.f8080x = false;
        this.f8081y = new ArrayList();
        this.f8082z = 0;
        this.A = false;
        this.B = false;
        this.C = null;
        this.D = new ArrayList();
        this.G = I;
    }

    public static boolean B(m1 m1Var, m1 m1Var2, String str) {
        Object obj = ((HashMap) m1Var.f308817a).get(str);
        Object obj2 = ((HashMap) m1Var2.f308817a).get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public static void f(n1 n1Var, View view, m1 m1Var) {
        n1Var.f308821a.put(view, m1Var);
        int id6 = view.getId();
        if (id6 >= 0) {
            SparseArray sparseArray = n1Var.f308822b;
            if (sparseArray.indexOfKey(id6) >= 0) {
                sparseArray.put(id6, null);
            } else {
                sparseArray.put(id6, view);
            }
        }
        WeakHashMap weakHashMap = o1.f235921a;
        String strK = d1.k(view);
        if (strK != null) {
            b bVar = n1Var.f308824d;
            if (bVar.containsKey(strK)) {
                bVar.put(strK, null);
            } else {
                bVar.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                f fVar = n1Var.f308823c;
                if (fVar.f360049d) {
                    fVar.b();
                }
                if (e.b(fVar.f360050e, fVar.f360052g, itemIdAtPosition) < 0) {
                    x0.r(view, true);
                    fVar.d(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) fVar.c(itemIdAtPosition, null);
                if (view2 != null) {
                    x0.r(view2, false);
                    fVar.d(itemIdAtPosition, null);
                }
            }
        }
    }

    public static b w() {
        ThreadLocal threadLocal = f8062J;
        b bVar = (b) threadLocal.get();
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        threadLocal.set(bVar2);
        return bVar2;
    }

    public boolean A(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id6 = view.getId();
        ArrayList arrayList3 = this.f8071o;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id6))) {
            return false;
        }
        ArrayList arrayList4 = this.f8072p;
        if (arrayList4 != null) {
            int size = arrayList4.size();
            for (int i16 = 0; i16 < size; i16++) {
                if (((Class) this.f8072p.get(i16)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f8073q != null) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (d1.k(view) != null && this.f8073q.contains(d1.k(view))) {
                return false;
            }
        }
        ArrayList arrayList5 = this.f8067h;
        int size2 = arrayList5.size();
        ArrayList arrayList6 = this.f8068i;
        if ((size2 == 0 && arrayList6.size() == 0 && (((arrayList = this.f8070n) == null || arrayList.isEmpty()) && ((arrayList2 = this.f8069m) == null || arrayList2.isEmpty()))) || arrayList5.contains(Integer.valueOf(id6)) || arrayList6.contains(view)) {
            return true;
        }
        ArrayList arrayList7 = this.f8069m;
        if (arrayList7 != null) {
            WeakHashMap weakHashMap2 = o1.f235921a;
            if (arrayList7.contains(d1.k(view))) {
                return true;
            }
        }
        if (this.f8070n != null) {
            for (int i17 = 0; i17 < this.f8070n.size(); i17++) {
                if (((Class) this.f8070n.get(i17)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void C(View view) {
        int i16;
        if (this.B) {
            return;
        }
        b bVarW = w();
        int i17 = bVarW.f360074f;
        a2 a2Var = w1.f308875a;
        WindowId windowId = view.getWindowId();
        int i18 = i17 - 1;
        while (true) {
            i16 = 0;
            if (i18 < 0) {
                break;
            }
            y0 y0Var = (y0) bVarW.j(i18);
            if (y0Var.f308887a != null) {
                g2 g2Var = y0Var.f308890d;
                if ((g2Var instanceof f2) && ((f2) g2Var).f308780a.equals(windowId)) {
                    i16 = 1;
                }
                if (i16 != 0) {
                    ((Animator) bVarW.h(i18)).pause();
                }
            }
            i18--;
        }
        ArrayList arrayList = this.C;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.C.clone();
            int size = arrayList2.size();
            while (i16 < size) {
                ((b1) arrayList2.get(i16)).c(this);
                i16++;
            }
        }
        this.A = true;
    }

    public Transition D(b1 b1Var) {
        ArrayList arrayList = this.C;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(b1Var);
        if (this.C.size() == 0) {
            this.C = null;
        }
        return this;
    }

    public Transition E(View view) {
        this.f8068i.remove(view);
        return this;
    }

    public void G(View view) {
        if (this.A) {
            if (!this.B) {
                b bVarW = w();
                int i16 = bVarW.f360074f;
                a2 a2Var = w1.f308875a;
                WindowId windowId = view.getWindowId();
                for (int i17 = i16 - 1; i17 >= 0; i17--) {
                    y0 y0Var = (y0) bVarW.j(i17);
                    if (y0Var.f308887a != null) {
                        g2 g2Var = y0Var.f308890d;
                        if ((g2Var instanceof f2) && ((f2) g2Var).f308780a.equals(windowId)) {
                            ((Animator) bVarW.h(i17)).resume();
                        }
                    }
                }
                ArrayList arrayList = this.C;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.C.clone();
                    int size = arrayList2.size();
                    for (int i18 = 0; i18 < size; i18++) {
                        ((b1) arrayList2.get(i18)).a(this);
                    }
                }
            }
            this.A = false;
        }
    }

    public void H() {
        R();
        b bVarW = w();
        Iterator it = this.D.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (bVarW.containsKey(animator)) {
                R();
                if (animator != null) {
                    animator.addListener(new w0(this, bVarW));
                    long j16 = this.f8065f;
                    if (j16 >= 0) {
                        animator.setDuration(j16);
                    }
                    long j17 = this.f8064e;
                    if (j17 >= 0) {
                        animator.setStartDelay(j17);
                    }
                    TimeInterpolator timeInterpolator = this.f8066g;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new n5.x0(this));
                    animator.start();
                }
            }
        }
        this.D.clear();
        r();
    }

    public void J(boolean z16) {
        this.f8080x = z16;
    }

    public Transition K(long j16) {
        this.f8065f = j16;
        return this;
    }

    public void L(a1 a1Var) {
        this.F = a1Var;
    }

    public Transition M(TimeInterpolator timeInterpolator) {
        this.f8066g = timeInterpolator;
        return this;
    }

    public void N(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.G = I;
        } else {
            this.G = pathMotion;
        }
    }

    public void O(h1 h1Var) {
        this.E = h1Var;
    }

    public Transition P(ViewGroup viewGroup) {
        return this;
    }

    public Transition Q(long j16) {
        this.f8064e = j16;
        return this;
    }

    public void R() {
        if (this.f8082z == 0) {
            ArrayList arrayList = this.C;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.C.clone();
                int size = arrayList2.size();
                for (int i16 = 0; i16 < size; i16++) {
                    ((b1) arrayList2.get(i16)).b(this);
                }
            }
            this.B = false;
        }
        this.f8082z++;
    }

    public String S(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f8065f != -1) {
            str2 = str2 + "dur(" + this.f8065f + ") ";
        }
        if (this.f8064e != -1) {
            str2 = str2 + "dly(" + this.f8064e + ") ";
        }
        if (this.f8066g != null) {
            str2 = str2 + "interp(" + this.f8066g + ") ";
        }
        ArrayList arrayList = this.f8067h;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f8068i;
        if (size <= 0 && arrayList2.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (arrayList.size() > 0) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                if (i16 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + arrayList.get(i16);
            }
        }
        if (arrayList2.size() > 0) {
            for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                if (i17 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + arrayList2.get(i17);
            }
        }
        return str3 + ")";
    }

    public Transition a(b1 b1Var) {
        if (this.C == null) {
            this.C = new ArrayList();
        }
        this.C.add(b1Var);
        return this;
    }

    public Transition b(int i16) {
        if (i16 != 0) {
            this.f8067h.add(Integer.valueOf(i16));
        }
        return this;
    }

    public Transition c(View view) {
        this.f8068i.add(view);
        return this;
    }

    public Transition d(Class cls) {
        if (this.f8070n == null) {
            this.f8070n = new ArrayList();
        }
        this.f8070n.add(cls);
        return this;
    }

    public Transition e(String str) {
        if (this.f8069m == null) {
            this.f8069m = new ArrayList();
        }
        this.f8069m.add(str);
        return this;
    }

    public abstract void g(m1 m1Var);

    public final void h(View view, boolean z16) {
        if (view == null) {
            return;
        }
        int id6 = view.getId();
        ArrayList arrayList = this.f8071o;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id6))) {
            ArrayList arrayList2 = this.f8072p;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i16 = 0; i16 < size; i16++) {
                    if (((Class) this.f8072p.get(i16)).isInstance(view)) {
                        return;
                    }
                }
            }
            if (view.getParent() instanceof ViewGroup) {
                m1 m1Var = new m1();
                m1Var.f308818b = view;
                if (z16) {
                    j(m1Var);
                } else {
                    g(m1Var);
                }
                m1Var.f308819c.add(this);
                i(m1Var);
                if (z16) {
                    f(this.f8074r, view, m1Var);
                } else {
                    f(this.f8075s, view, m1Var);
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i17 = 0; i17 < viewGroup.getChildCount(); i17++) {
                    h(viewGroup.getChildAt(i17), z16);
                }
            }
        }
    }

    public void i(m1 m1Var) {
        Map map;
        boolean z16;
        if (this.E == null || ((HashMap) m1Var.f308817a).isEmpty()) {
            return;
        }
        this.E.getClass();
        String[] strArr = e2.f308775a;
        int i16 = 0;
        while (true) {
            map = m1Var.f308817a;
            if (i16 >= 2) {
                z16 = true;
                break;
            } else {
                if (!((HashMap) map).containsKey(strArr[i16])) {
                    z16 = false;
                    break;
                }
                i16++;
            }
        }
        if (z16) {
            return;
        }
        ((e2) this.E).getClass();
        View view = m1Var.f308818b;
        HashMap map2 = (HashMap) map;
        Integer numValueOf = (Integer) map2.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        map2.put("android:visibilityPropagation:visibility", numValueOf);
        int[] iArr = {iRound, 0};
        view.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iRound + (view.getWidth() / 2);
        int iRound2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iRound2;
        iArr[1] = iRound2 + (view.getHeight() / 2);
        map2.put("android:visibilityPropagation:center", iArr);
    }

    public abstract void j(m1 m1Var);

    public void k(ViewGroup viewGroup, boolean z16) {
        ArrayList arrayList;
        ArrayList arrayList2;
        l(z16);
        ArrayList arrayList3 = this.f8067h;
        int size = arrayList3.size();
        ArrayList arrayList4 = this.f8068i;
        if ((size <= 0 && arrayList4.size() <= 0) || (((arrayList = this.f8069m) != null && !arrayList.isEmpty()) || ((arrayList2 = this.f8070n) != null && !arrayList2.isEmpty()))) {
            h(viewGroup, z16);
            return;
        }
        for (int i16 = 0; i16 < arrayList3.size(); i16++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList3.get(i16)).intValue());
            if (viewFindViewById != null) {
                m1 m1Var = new m1();
                m1Var.f308818b = viewFindViewById;
                if (z16) {
                    j(m1Var);
                } else {
                    g(m1Var);
                }
                m1Var.f308819c.add(this);
                i(m1Var);
                if (z16) {
                    f(this.f8074r, viewFindViewById, m1Var);
                } else {
                    f(this.f8075s, viewFindViewById, m1Var);
                }
            }
        }
        for (int i17 = 0; i17 < arrayList4.size(); i17++) {
            View view = (View) arrayList4.get(i17);
            m1 m1Var2 = new m1();
            m1Var2.f308818b = view;
            if (z16) {
                j(m1Var2);
            } else {
                g(m1Var2);
            }
            m1Var2.f308819c.add(this);
            i(m1Var2);
            if (z16) {
                f(this.f8074r, view, m1Var2);
            } else {
                f(this.f8075s, view, m1Var2);
            }
        }
    }

    public void l(boolean z16) {
        if (z16) {
            this.f8074r.f308821a.clear();
            this.f8074r.f308822b.clear();
            this.f8074r.f308823c.clear();
        } else {
            this.f8075s.f308821a.clear();
            this.f8075s.f308822b.clear();
            this.f8075s.f308823c.clear();
        }
    }

    @Override // 
    /* renamed from: m */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.D = new ArrayList();
            transition.f8074r = new n1();
            transition.f8075s = new n1();
            transition.f8078v = null;
            transition.f8079w = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator o(ViewGroup viewGroup, m1 m1Var, m1 m1Var2) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(android.view.ViewGroup r21, n5.n1 r22, n5.n1 r23, java.util.ArrayList r24, java.util.ArrayList r25) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.p(android.view.ViewGroup, n5.n1, n5.n1, java.util.ArrayList, java.util.ArrayList):void");
    }

    public void r() {
        int i16 = this.f8082z - 1;
        this.f8082z = i16;
        if (i16 == 0) {
            ArrayList arrayList = this.C;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.C.clone();
                int size = arrayList2.size();
                for (int i17 = 0; i17 < size; i17++) {
                    ((b1) arrayList2.get(i17)).d(this);
                }
            }
            for (int i18 = 0; i18 < this.f8074r.f308823c.e(); i18++) {
                View view = (View) this.f8074r.f308823c.f(i18);
                if (view != null) {
                    WeakHashMap weakHashMap = o1.f235921a;
                    x0.r(view, false);
                }
            }
            for (int i19 = 0; i19 < this.f8075s.f308823c.e(); i19++) {
                View view2 = (View) this.f8075s.f308823c.f(i19);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = o1.f235921a;
                    x0.r(view2, false);
                }
            }
            this.B = true;
        }
    }

    public Transition s(int i16, boolean z16) {
        ArrayList arrayListA = this.f8071o;
        if (i16 > 0) {
            if (z16) {
                arrayListA = z0.a(arrayListA, Integer.valueOf(i16));
            } else {
                Integer numValueOf = Integer.valueOf(i16);
                if (arrayListA != null) {
                    arrayListA.remove(numValueOf);
                    if (arrayListA.isEmpty()) {
                        arrayListA = null;
                    }
                }
            }
        }
        this.f8071o = arrayListA;
        return this;
    }

    public Transition t(Class cls, boolean z16) {
        ArrayList arrayListA = this.f8072p;
        if (cls != null) {
            if (z16) {
                arrayListA = z0.a(arrayListA, cls);
            } else if (arrayListA != null) {
                arrayListA.remove(cls);
                if (arrayListA.isEmpty()) {
                    arrayListA = null;
                }
            }
        }
        this.f8072p = arrayListA;
        return this;
    }

    public String toString() {
        return S("");
    }

    public Transition u(String str, boolean z16) {
        ArrayList arrayListA = this.f8073q;
        if (str != null) {
            if (z16) {
                arrayListA = z0.a(arrayListA, str);
            } else if (arrayListA != null) {
                arrayListA.remove(str);
                if (arrayListA.isEmpty()) {
                    arrayListA = null;
                }
            }
        }
        this.f8073q = arrayListA;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x002d, code lost:
    
        if (r3 < 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x002f, code lost:
    
        if (r7 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0031, code lost:
    
        r6 = r5.f8079w;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0034, code lost:
    
        r6 = r5.f8078v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x003d, code lost:
    
        return (n5.m1) r6.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public n5.m1 v(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            androidx.transition.TransitionSet r0 = r5.f8076t
            if (r0 == 0) goto L9
            n5.m1 r6 = r0.v(r6, r7)
            return r6
        L9:
            if (r7 == 0) goto Le
            java.util.ArrayList r0 = r5.f8078v
            goto L10
        Le:
            java.util.ArrayList r0 = r5.f8079w
        L10:
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            int r2 = r0.size()
            r3 = 0
        L19:
            if (r3 >= r2) goto L2c
            java.lang.Object r4 = r0.get(r3)
            n5.m1 r4 = (n5.m1) r4
            if (r4 != 0) goto L24
            return r1
        L24:
            android.view.View r4 = r4.f308818b
            if (r4 != r6) goto L29
            goto L2d
        L29:
            int r3 = r3 + 1
            goto L19
        L2c:
            r3 = -1
        L2d:
            if (r3 < 0) goto L3d
            if (r7 == 0) goto L34
            java.util.ArrayList r6 = r5.f8079w
            goto L36
        L34:
            java.util.ArrayList r6 = r5.f8078v
        L36:
            java.lang.Object r6 = r6.get(r3)
            r1 = r6
            n5.m1 r1 = (n5.m1) r1
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Transition.v(android.view.View, boolean):n5.m1");
    }

    public String[] x() {
        return null;
    }

    public m1 y(View view, boolean z16) {
        TransitionSet transitionSet = this.f8076t;
        if (transitionSet != null) {
            return transitionSet.y(view, z16);
        }
        return (m1) (z16 ? this.f8074r : this.f8075s).f308821a.getOrDefault(view, null);
    }

    public boolean z(m1 m1Var, m1 m1Var2) {
        if (m1Var == null || m1Var2 == null) {
            return false;
        }
        String[] strArrX = x();
        if (strArrX == null) {
            Iterator it = ((HashMap) m1Var.f308817a).keySet().iterator();
            while (it.hasNext()) {
                if (B(m1Var, m1Var2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrX) {
            if (!B(m1Var, m1Var2, str)) {
            }
        }
        return false;
        return true;
    }

    public Transition(Context context, AttributeSet attributeSet) {
        boolean z16;
        this.f8063d = getClass().getName();
        this.f8064e = -1L;
        this.f8065f = -1L;
        this.f8066g = null;
        this.f8067h = new ArrayList();
        this.f8068i = new ArrayList();
        this.f8069m = null;
        this.f8070n = null;
        this.f8071o = null;
        this.f8072p = null;
        this.f8073q = null;
        this.f8074r = new n1();
        this.f8075s = new n1();
        this.f8076t = null;
        int[] iArr = H;
        this.f8077u = iArr;
        this.f8080x = false;
        this.f8081y = new ArrayList();
        this.f8082z = 0;
        this.A = false;
        this.B = false;
        this.C = null;
        this.D = new ArrayList();
        this.G = I;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u0.f308861b);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long jE = r.e(typedArrayObtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (jE >= 0) {
            K(jE);
        }
        long jE2 = r.e(typedArrayObtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (jE2 > 0) {
            Q(jE2);
        }
        int iF = r.f(typedArrayObtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (iF > 0) {
            M(AnimationUtils.loadInterpolator(context, iF));
        }
        String strG = r.g(typedArrayObtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (strG != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(strG, ",");
            int[] iArr2 = new int[stringTokenizer.countTokens()];
            int i16 = 0;
            while (stringTokenizer.hasMoreTokens()) {
                String strTrim = stringTokenizer.nextToken().trim();
                if (d4.COL_ID.equalsIgnoreCase(strTrim)) {
                    iArr2[i16] = 3;
                } else if ("instance".equalsIgnoreCase(strTrim)) {
                    iArr2[i16] = 1;
                } else if (TPReportKeys.PlayerStep.PLAYER_TRACK_NAME.equalsIgnoreCase(strTrim)) {
                    iArr2[i16] = 2;
                } else if ("itemId".equalsIgnoreCase(strTrim)) {
                    iArr2[i16] = 4;
                } else if (strTrim.isEmpty()) {
                    int[] iArr3 = new int[iArr2.length - 1];
                    System.arraycopy(iArr2, 0, iArr3, 0, i16);
                    i16--;
                    iArr2 = iArr3;
                } else {
                    throw new InflateException("Unknown match type in matchOrder: '" + strTrim + "'");
                }
                i16++;
            }
            if (iArr2.length == 0) {
                this.f8077u = iArr;
            } else {
                for (int i17 = 0; i17 < iArr2.length; i17++) {
                    int i18 = iArr2[i17];
                    if (!(i18 >= 1 && i18 <= 4)) {
                        throw new IllegalArgumentException("matches contains invalid value");
                    }
                    int i19 = 0;
                    while (true) {
                        if (i19 >= i17) {
                            z16 = false;
                            break;
                        } else {
                            if (iArr2[i19] == i18) {
                                z16 = true;
                                break;
                            }
                            i19++;
                        }
                    }
                    if (z16) {
                        throw new IllegalArgumentException("matches contains a duplicate value");
                    }
                }
                this.f8077u = (int[]) iArr2.clone();
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
