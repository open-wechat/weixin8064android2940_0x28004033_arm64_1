package eo5;

import android.os.Looper;
import android.util.Pair;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Table;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a */
    public static final p f222559a = new p();

    /* renamed from: b */
    public static final int f222560b = 86400 * 3;

    /* renamed from: c */
    public static final int f222561c = oc0.f120146a.t() * 86400;

    /* renamed from: d */
    public static final String f222562d;

    /* renamed from: e */
    public static final String f222563e;

    /* renamed from: f */
    public static final String f222564f;

    /* renamed from: g */
    public static final oh5.g f222565g;

    /* renamed from: h */
    public static final oh5.g f222566h;

    /* renamed from: i */
    public static final oh5.g f222567i;

    /* renamed from: j */
    public static final oh5.g f222568j;

    /* renamed from: k */
    public static final oh5.g f222569k;

    /* renamed from: l */
    public static final oh5.g f222570l;

    /* renamed from: m */
    public static final oh5.g f222571m;

    /* renamed from: n */
    public static final oh5.g f222572n;

    /* renamed from: o */
    public static final oh5.g f222573o;

    static {
        new q3(Looper.getMainLooper()).postDelayed(a.f222547d, 10000L);
        f222562d = "finderLocalBackupFeedInfoTable";
        f222563e = "finderDataItemTableName";
        f222564f = "findTabRedDotKaraInfoTable";
        f222565g = oh5.h.a(f.f222549d);
        f222566h = oh5.h.a(n.f222557d);
        f222567i = oh5.h.a(b.f222548d);
        f222568j = oh5.h.a(g.f222550d);
        f222569k = oh5.h.a(k.f222554d);
        f222570l = oh5.h.a(o.f222558d);
        f222571m = oh5.h.a(i.f222552d);
        f222572n = oh5.h.a(h.f222551d);
        f222573o = oh5.h.a(j.f222553d);
    }

    public static final Database a(p pVar) {
        pVar.getClass();
        return (Database) ((oh5.n) f222565g).getValue();
    }

    public final ArrayList b(List list, rj.l lVar, di5.l lVar2) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Object obj2 = lVar.get(obj);
            if (obj2 != null) {
                map.put(obj, obj2);
            } else {
                arrayList.add(obj);
            }
        }
        List<Pair> list2 = (List) lVar2.invoke(arrayList);
        if (list2 != null) {
            for (Pair pair : list2) {
                lVar.put(pair.first, pair.second);
                map.put(pair.first, pair.second);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object obj3 = map.get(it.next());
            if (obj3 != null) {
                arrayList2.add(obj3);
            }
        }
        return arrayList2;
    }

    public final CopyOnWriteArrayList c() {
        return (CopyOnWriteArrayList) ((oh5.n) f222572n).getValue();
    }

    public final Table d() {
        return (Table) ((oh5.n) f222571m).getValue();
    }

    public final Table e() {
        return (Table) ((oh5.n) f222566h).getValue();
    }

    public final boolean f(List feedList) {
        kotlin.jvm.internal.o.g(feedList, "feedList");
        if (feedList.isEmpty()) {
            return false;
        }
        try {
            ((Table) ((oh5.n) f222568j).getValue()).insertOrReplaceObjects(feedList);
            m2.j("Finder.WCFinderWCDB", "updateFinderFeedList success, feedList = " + feedList, null);
            Iterator it = feedList.iterator();
            while (it.hasNext()) {
                ad0.h hVar = (ad0.h) it.next();
                ((rj.l) ((oh5.n) f222569k).getValue()).put(hVar.f2496a, hVar);
            }
            return true;
        } catch (Exception unused) {
            m2.s("Finder.WCFinderWCDB", "updateFinderFeedList fail, feedList = " + feedList, null);
            return false;
        }
    }
}
