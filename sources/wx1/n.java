package wx1;

import android.util.Pair;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.n0;
import ux1.o;

/* loaded from: classes14.dex */
public final class n {

    /* renamed from: t */
    public static int f417932t;

    /* renamed from: b */
    public final String f417934b;

    /* renamed from: c */
    public int f417935c;

    /* renamed from: d */
    public long f417936d;

    /* renamed from: f */
    public int f417938f;

    /* renamed from: g */
    public float f417939g;

    /* renamed from: h */
    public float f417940h;

    /* renamed from: i */
    public float f417941i;

    /* renamed from: j */
    public float f417942j;

    /* renamed from: k */
    public float f417943k;

    /* renamed from: l */
    public qx1.c f417944l;

    /* renamed from: m */
    public final WeakReference f417945m;

    /* renamed from: n */
    public final d f417946n;

    /* renamed from: o */
    public WeakReference f417947o;

    /* renamed from: p */
    public WeakReference f417948p;

    /* renamed from: q */
    public final HashMap f417949q;

    /* renamed from: r */
    public long f417950r;

    /* renamed from: s */
    public int f417951s;

    /* renamed from: a */
    public final HashMap f417933a = new HashMap();

    /* renamed from: e */
    public final long f417937e = System.currentTimeMillis();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public n(android.app.Activity r11, androidx.fragment.app.Fragment r12) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wx1.n.<init>(android.app.Activity, androidx.fragment.app.Fragment):void");
    }

    public final void a(m mVar) {
        float f16 = mVar.f417919m;
        float f17 = mVar.f417920n;
        float f18 = f16 + f17;
        float f19 = this.f417941i;
        float f26 = 0.0f;
        if (f16 < f19) {
            float f27 = this.f417942j;
            if (f18 > f27) {
                f26 = f27 - f19;
            } else if (f18 > f19) {
                f26 = f18 - f19;
            }
        } else {
            float f28 = this.f417942j;
            if (f18 <= f28) {
                f26 = f17;
            } else if (f16 < f28) {
                f26 = f28 - f16;
            }
        }
        mVar.f417911e = (f26 * 100.0f) / f17;
        mVar.f417912f = ((f26 * mVar.f417921o) * 100.0f) / this.f417943k;
    }

    public final void b(m mVar) {
        int i16;
        if (mVar.f417918l <= this.f417940h) {
            ux1.i iVar = o.f376758a;
            List list = o.f376783z;
            if (!n0.M(list, mVar.f417926t)) {
                String str = mVar.f417926t;
                kotlin.jvm.internal.o.d(str);
                ((ArrayList) list).add(str);
            }
            mVar.f417925s = n0.a0(list, mVar.f417926t);
            i16 = 0;
        } else {
            ux1.i iVar2 = o.f376758a;
            List list2 = o.A;
            if (!n0.M(list2, mVar.f417926t)) {
                String str2 = mVar.f417926t;
                kotlin.jvm.internal.o.d(str2);
                ((ArrayList) list2).add(str2);
            }
            mVar.f417925s = n0.a0(list2, mVar.f417926t);
            i16 = 1;
        }
        mVar.f417924r = i16;
    }

    public final void c(m mVar) {
        boolean z16;
        ux1.i iVar = o.f376758a;
        List list = o.f376782y;
        if (!n0.M(list, mVar.f417926t)) {
            z16 = false;
        } else if (mVar.f417923q >= 0) {
            return;
        } else {
            z16 = true;
        }
        if (!z16) {
            String str = mVar.f417926t;
            kotlin.jvm.internal.o.d(str);
            ((ArrayList) list).add(str);
        }
        mVar.f417923q = n0.a0(list, mVar.f417926t);
    }

    public final m d(View view, int i16, RecyclerView recyclerView) {
        qx1.c cVar = this.f417944l;
        if (cVar != null) {
            cVar.setRecyclerView(recyclerView);
        }
        qx1.c cVar2 = this.f417944l;
        String strE = cVar2 != null ? cVar2.e(view, i16) : null;
        if (strE == null) {
            return null;
        }
        HashMap map = this.f417933a;
        m mVar = (m) map.get(strE);
        String strYa = this.f417934b;
        if (mVar == null) {
            mVar = new m(null, 0L, 0L, 0, 0.0f, 0.0f, null, 0, 0L, 0L, false, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, null, null, null, 0, 0, null, 33554431, null);
            mVar.f417926t = strE;
            qx1.c cVar3 = this.f417944l;
            mVar.f417927u = cVar3 != null ? cVar3.a(view, i16) : null;
            qx1.c cVar4 = this.f417944l;
            mVar.f417928v = cVar4 != null ? cVar4.f(view, i16) : null;
            qx1.c cVar5 = this.f417944l;
            String strD = cVar5 != null ? cVar5.d(i16) : null;
            mVar.f417931y = strD != null ? strD.replace(",", ".") : null;
            if (strYa == null) {
                strYa = by1.g.aa().ya();
            }
            mVar.f417907a = strYa;
            mVar.f417914h = this.f417935c;
            mVar.f417913g = fx1.b.d();
            Pair pairJ = fx1.b.j(view);
            Object first = pairJ.first;
            kotlin.jvm.internal.o.f(first, "first");
            mVar.f417921o = ((Number) first).floatValue();
            Object second = pairJ.second;
            kotlin.jvm.internal.o.f(second, "second");
            mVar.f417920n = ((Number) second).floatValue();
            map.put(strE, mVar);
        } else if (mVar.f417931y == null || mVar.f417920n <= 0.0f || mVar.f417919m <= 0) {
            mVar.f417926t = strE;
            qx1.c cVar6 = this.f417944l;
            mVar.f417927u = cVar6 != null ? cVar6.a(view, i16) : null;
            qx1.c cVar7 = this.f417944l;
            mVar.f417928v = cVar7 != null ? cVar7.f(view, i16) : null;
            qx1.c cVar8 = this.f417944l;
            String strD2 = cVar8 != null ? cVar8.d(i16) : null;
            mVar.f417931y = strD2 != null ? strD2.replace(",", ".") : null;
            if (strYa == null) {
                strYa = by1.g.aa().ya();
            }
            mVar.f417907a = strYa;
            mVar.f417914h = this.f417935c;
            mVar.f417913g = fx1.b.d();
            Pair pairJ2 = fx1.b.j(view);
            Object first2 = pairJ2.first;
            kotlin.jvm.internal.o.f(first2, "first");
            mVar.f417921o = ((Number) first2).floatValue();
            Object second2 = pairJ2.second;
            kotlin.jvm.internal.o.f(second2, "second");
            mVar.f417920n = ((Number) second2).floatValue();
        }
        return mVar;
    }

    public final void e(Map map) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        WeakReference weakReference = this.f417947o;
        if (weakReference == null || (staggeredGridLayoutManager = (StaggeredGridLayoutManager) weakReference.get()) == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            View viewFindViewByPosition = staggeredGridLayoutManager.findViewByPosition(f417932t + ((m) entry.getValue()).f417922p);
            if (viewFindViewByPosition != null) {
                Pair pairA = fx1.b.a(viewFindViewByPosition);
                m mVar = (m) entry.getValue();
                Object first = pairA.first;
                kotlin.jvm.internal.o.f(first, "first");
                mVar.f417918l = ((Number) first).intValue();
                m mVar2 = (m) entry.getValue();
                Object second = pairA.second;
                kotlin.jvm.internal.o.f(second, "second");
                mVar2.f417919m = ((Number) second).intValue();
                Pair pairJ = fx1.b.j(viewFindViewByPosition);
                m mVar3 = (m) entry.getValue();
                Object first2 = pairJ.first;
                kotlin.jvm.internal.o.f(first2, "first");
                mVar3.f417921o = ((Number) first2).floatValue();
                m mVar4 = (m) entry.getValue();
                Object second2 = pairJ.second;
                kotlin.jvm.internal.o.f(second2, "second");
                mVar4.f417920n = ((Number) second2).floatValue();
                a((m) entry.getValue());
            }
        }
    }

    public final void f(Map map, long j16) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            m mVar = (m) ((Map.Entry) it.next()).getValue();
            mVar.f417909c = j16;
            mVar.f417916j = j16 - mVar.f417908b;
            mVar.f417910d = this.f417938f;
            if (mVar.f417915i <= 0) {
                long j17 = this.f417936d;
                if (j17 <= 0) {
                    j17 = this.f417937e;
                }
                mVar.f417915i = j17;
            }
            vx1.f.f387077a.b(mVar);
        }
        map.clear();
    }

    public final void g(Object obj, long j16) {
        Map map;
        ux1.i iVar = o.f376758a;
        if (obj == null) {
            map = null;
        } else {
            map = (Map) ((LinkedHashMap) o.f376761d).get(Integer.valueOf(obj.hashCode()));
            if (map == null) {
                map = (Map) ((LinkedHashMap) o.f376762e).get(obj.getClass().getName());
            }
        }
        if (map == null) {
            return;
        }
        m2.j("HABBYGE-MALI.WaterfallsFlowStatistics", "startStatisticsByHand, lastFeedMap: " + map.size(), null);
        if (!map.isEmpty()) {
            HashMap map2 = this.f417933a;
            map2.clear();
            map2.putAll(map);
            if (obj != null) {
                o.f376761d.remove(Integer.valueOf(obj.hashCode()));
                o.f376762e.remove(obj.getClass().getName());
            }
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                m mVar = (m) ((Map.Entry) it.next()).getValue();
                mVar.f417908b = j16;
                mVar.f417909c = 0L;
                mVar.f417916j = 0L;
                mVar.f417910d = 0;
                if (mVar.f417915i <= 0) {
                    long j17 = this.f417936d;
                    if (j17 <= 0) {
                        j17 = this.f417937e;
                    }
                    mVar.f417915i = j17;
                }
            }
        }
    }

    public final void h(Object obj, long j16) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        View viewFindViewByPosition;
        HashMap map = new HashMap();
        HashMap map2 = this.f417933a;
        map.putAll(map2);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            m mVar = (m) entry.getValue();
            WeakReference weakReference = this.f417947o;
            if (weakReference != null && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) weakReference.get()) != null && (viewFindViewByPosition = staggeredGridLayoutManager.findViewByPosition(f417932t + mVar.f417922p)) != null) {
                Pair pairA = fx1.b.a(viewFindViewByPosition);
                Object first = pairA.first;
                kotlin.jvm.internal.o.f(first, "first");
                mVar.f417918l = ((Number) first).intValue();
                Object second = pairA.second;
                kotlin.jvm.internal.o.f(second, "second");
                mVar.f417919m = ((Number) second).intValue();
                Pair pairJ = fx1.b.j(viewFindViewByPosition);
                Object first2 = pairJ.first;
                kotlin.jvm.internal.o.f(first2, "first");
                mVar.f417921o = ((Number) first2).floatValue();
                Object second2 = pairJ.second;
                kotlin.jvm.internal.o.f(second2, "second");
                mVar.f417920n = ((Number) second2).floatValue();
                a(mVar);
            }
            if (((m) entry.getValue()).f417911e <= 0.0f) {
                it.remove();
            }
        }
        ux1.i iVar = o.f376758a;
        if (obj != null) {
            o.f376761d.put(Integer.valueOf(obj.hashCode()), map);
            o.f376762e.put(obj.getClass().getName(), map);
        }
        m2.j("HABBYGE-MALI.WaterfallsFlowStatistics", "stopStatisticsByHand, realFeedMap=" + map.size() + ", mFeedMap=" + map2.size(), null);
        f(map2, j16);
    }
}
