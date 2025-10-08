package qh2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import sf2.j5;
import wq4.js2;
import wq4.w74;

/* loaded from: classes2.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public static final v f337103a = new v();

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedList f337104b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedList f337105c = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedList f337106d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public static final LinkedList f337107e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public static final LinkedList f337108f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public static final LinkedList f337109g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public static final LinkedList f337110h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public static final LinkedList f337111i = new LinkedList();

    /* renamed from: j, reason: collision with root package name */
    public static final LinkedList f337112j = new LinkedList();

    /* renamed from: k, reason: collision with root package name */
    public static final LinkedList f337113k = new LinkedList();

    public final List a(int i16) {
        if (i16 == 15) {
            return f337108f;
        }
        if (i16 != 76) {
            if (i16 == 80) {
                return f337111i;
            }
            if (i16 != 94) {
                return new LinkedList();
            }
        }
        return f337105c;
    }

    public final List b(int i16) {
        if (i16 == 15) {
            return f337107e;
        }
        if (i16 != 76) {
            if (i16 == 80) {
                return f337110h;
            }
            if (i16 != 94) {
                return new LinkedList();
            }
        }
        return f337104b;
    }

    public List c(int i16) {
        List listD = d(i16);
        for (w74 w74Var : a(i16)) {
            for (j5 j5Var : f337103a.b(i16)) {
                if (w74Var.getLong(0) == j5Var.getItemId()) {
                    Iterator it = listD.iterator();
                    int i17 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i17 = -1;
                            break;
                        }
                        if (((w74) it.next()).getLong(0) == w74Var.getLong(0)) {
                            break;
                        }
                        i17++;
                    }
                    if (i17 < 0) {
                        w74Var.set(5, Integer.valueOf((int) (kc.c() - w74Var.getInteger(5))));
                        if (j5Var instanceof BaseFinderFeed) {
                            w74Var.set(4, ((BaseFinderFeed) j5Var).c0());
                        }
                        w74Var.getLong(0);
                        w74Var.getInteger(5);
                        w74Var.getString(4);
                        ((LinkedList) listD).add(w74Var);
                    }
                }
            }
        }
        return listD;
    }

    public final List d(int i16) {
        if (i16 == 15) {
            return f337109g;
        }
        if (i16 != 76) {
            if (i16 == 80) {
                return f337112j;
            }
            if (i16 != 94) {
                return new LinkedList();
            }
        }
        return f337106d;
    }

    public List e(int i16, int i17) {
        LinkedList linkedList = f337113k;
        linkedList.clear();
        for (j5 j5Var : b(i16)) {
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                Iterator it = f337103a.d(i16).iterator();
                int i18 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i18 = -1;
                        break;
                    }
                    if (((w74) it.next()).getLong(0) == j5Var.getItemId()) {
                        break;
                    }
                    i18++;
                }
                if (i18 < 0) {
                    js2 js2Var = new js2();
                    js2Var.set(0, Long.valueOf(baseFinderFeed.getFeedObject().getFeedObject().getId()));
                    js2Var.set(1, baseFinderFeed.getFeedObject().getFeedObject().getObjectNonceId());
                    js2Var.set(2, Integer.valueOf(i17));
                    js2Var.set(3, baseFinderFeed.getFeedObject().getFeedObject().getSessionBuffer());
                    js2Var.set(0, Long.valueOf(baseFinderFeed.getFeedObject().getId()));
                    js2Var.set(1, baseFinderFeed.getFeedObject().getObjectNonceId());
                    linkedList.add(js2Var);
                }
            }
        }
        ((LinkedList) b(i16)).size();
        String str = z.f182616a;
        ((LinkedList) d(i16)).size();
        linkedList.size();
        return linkedList;
    }

    public boolean f(int i16) {
        return i16 == 15 || i16 == 76 || i16 == 80 || i16 == 94;
    }

    public final void g(int i16, List list) {
        kotlin.jvm.internal.o.g(list, "list");
        for (j5 j5Var : b(i16)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                w74 w74Var = (w74) it.next();
                if (j5Var.getItemId() == w74Var.getLong(0)) {
                    v vVar = f337103a;
                    Iterator it5 = vVar.d(i16).iterator();
                    int i17 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            i17 = -1;
                            break;
                        } else if (((w74) it5.next()).getLong(0) == j5Var.getItemId()) {
                            break;
                        } else {
                            i17++;
                        }
                    }
                    if (i17 < 0) {
                        if (j5Var instanceof BaseFinderFeed) {
                            w74Var.set(4, ((BaseFinderFeed) j5Var).c0());
                        }
                        ((LinkedList) vVar.d(i16)).add(w74Var);
                    }
                }
            }
        }
    }

    public final void h(int i16, List list) {
        kotlin.jvm.internal.o.g(list, "list");
        list.size();
        if (i16 == 15) {
            f337109g.clear();
            f337108f.clear();
            LinkedList linkedList = f337107e;
            linkedList.clear();
            linkedList.addAll(list);
            return;
        }
        if (i16 != 76) {
            if (i16 == 80) {
                f337112j.clear();
                f337111i.clear();
                LinkedList linkedList2 = f337110h;
                linkedList2.clear();
                linkedList2.addAll(list);
                return;
            }
            if (i16 != 94) {
                return;
            }
        }
        f337106d.clear();
        f337105c.clear();
        LinkedList linkedList3 = f337104b;
        linkedList3.clear();
        linkedList3.addAll(list);
    }
}
