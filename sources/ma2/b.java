package ma2;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.ratio.RatioLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import kotlin.jvm.internal.o;
import l92.h;
import oa2.j;
import ph5.c0;
import ph5.g0;
import ph5.n0;
import qa2.m;
import qa2.n;
import qa2.r;
import xd2.p;
import zd2.x0;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: i */
    public static final int f303684i = is4.a.b(a3.f181960a, 192);

    /* renamed from: a */
    public final Context f303685a;

    /* renamed from: b */
    public final n92.c f303686b;

    /* renamed from: c */
    public final RatioLayout f303687c;

    /* renamed from: d */
    public final c f303688d;

    /* renamed from: e */
    public int f303689e;

    /* renamed from: f */
    public int f303690f;

    /* renamed from: g */
    public LinkedList f303691g;

    /* renamed from: h */
    public final j f303692h;

    public b(Context context, n92.c pluginAbility, RatioLayout ratioLayout) {
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(ratioLayout, "ratioLayout");
        this.f303685a = context;
        this.f303686b = pluginAbility;
        this.f303687c = ratioLayout;
        c cVar = new c(context, pluginAbility, pluginAbility.o());
        this.f303688d = cVar;
        this.f303689e = 1;
        this.f303690f = 1;
        j jVar = new j();
        this.f303692h = jVar;
        ratioLayout.setAdapter(cVar);
        ratioLayout.setItemDecoration(jVar);
        ratioLayout.setLayoutManager(new com.tencent.mm.view.ratio.a());
    }

    public final void a(LinkedList linkedList, LinkedList linkedList2, String str) {
        Object next;
        Object next2;
        h hVar;
        h hVar2;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((l92.a) next).f296807b.f296835e == 1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        l92.a aVar = (l92.a) next;
        Iterator it5 = linkedList.iterator();
        while (true) {
            if (it5.hasNext()) {
                next2 = it5.next();
                if (o.b(((l92.a) next2).b(), str)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        l92.a aVar2 = (l92.a) next2;
        p pVar = aVar != null ? aVar.f296806a : null;
        if (aVar != null) {
            aVar.f296806a = aVar2 != null ? aVar2.f296806a : null;
        }
        if (aVar2 != null) {
            aVar2.f296806a = pVar;
        }
        int i16 = (aVar == null || (hVar2 = aVar.f296807b) == null) ? 0 : hVar2.f296839i;
        h hVar3 = aVar != null ? aVar.f296807b : null;
        if (hVar3 != null) {
            hVar3.f296839i = (aVar2 == null || (hVar = aVar2.f296807b) == null) ? 0 : hVar.f296839i;
        }
        h hVar4 = aVar2 != null ? aVar2.f296807b : null;
        if (hVar4 != null) {
            hVar4.f296839i = i16;
        }
        int size = linkedList.size();
        for (int i17 = 0; i17 < size; i17++) {
            l92.a aVar3 = (l92.a) n0.Y(linkedList2, ((l92.a) linkedList.get(i17)).f296807b.f296835e - 1);
            if (aVar3 != null) {
                aVar3.f296806a = ((l92.a) linkedList.get(i17)).f296806a;
                h hVar5 = aVar3.f296807b;
                hVar5.f296838h = false;
                hVar5.f296839i = ((l92.a) linkedList.get(i17)).f296807b.f296839i;
            }
        }
    }

    public final LinkedList b(int i16, LinkedList list, String curFocusId) throws Resources.NotFoundException {
        LinkedList linkedList;
        String str;
        Object next;
        Object next2;
        h hVar;
        h hVar2;
        Object next3;
        Object next4;
        int i17;
        boolean z16;
        float f16;
        int i18;
        float f17;
        float f18;
        Object objPrevious;
        o.g(list, "list");
        o.g(curFocusId, "curFocusId");
        LinkedList linkedList2 = new LinkedList();
        linkedList2.addAll(list);
        int i19 = this.f303689e;
        n92.c cVar = this.f303686b;
        int i26 = 2;
        if (i19 != i16 || i16 == 2) {
            LinkedList<l92.a> linkedList3 = new LinkedList();
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedList2) {
                if (!((l92.a) obj).f296807b.f296838h) {
                    arrayList.add(obj);
                }
            }
            linkedList3.addAll(n0.D0(arrayList, new a()));
            if (linkedList3.size() > 1) {
                g0.t(linkedList3, new m());
            }
            ArrayList arrayList2 = new ArrayList();
            HashMap map = new HashMap();
            for (l92.a aVar : linkedList3) {
                int i27 = aVar.f296807b.f296835e;
                if (i27 <= 0 || i27 > 9) {
                    arrayList2.add(aVar);
                } else if (map.containsKey(Integer.valueOf(i27))) {
                    arrayList2.add(aVar);
                } else {
                    map.put(Integer.valueOf(aVar.f296807b.f296835e), aVar);
                }
            }
            int i28 = 0;
            for (int i29 = 1; i29 < 10; i29++) {
                if (!map.containsKey(Integer.valueOf(i29))) {
                    int i36 = i28 + 1;
                    l92.a aVar2 = (l92.a) n0.Y(arrayList2, i28);
                    h hVar3 = aVar2 != null ? aVar2.f296807b : null;
                    if (hVar3 != null) {
                        hVar3.f296835e = i29;
                    }
                    i28 = i36;
                }
            }
            if (linkedList3.size() > 1) {
                g0.t(linkedList3, new n());
            }
            this.f303690f = 1;
            if (i16 == 1) {
                int size = linkedList3.size();
                linkedList = new LinkedList();
                if (size == 1) {
                    linkedList.add(new l92.a(null, new h(0.0f, 0.0f, 1.0f, 1.0f, 1, 0, 0, false, 0, 0, 0L, 2016, null)));
                } else if (size == 2) {
                    int i37 = 0;
                    while (i37 < size) {
                        float f19 = 0.5f * (i37 % 2);
                        i37++;
                        linkedList.add(new l92.a(null, new h(f19, 0.0f, 0.5f, 1.0f, i37, 0, 0, false, 0, 0, 0L, 2016, null)));
                    }
                } else if (size == 3) {
                    int i38 = 0;
                    while (i38 < size) {
                        float f26 = i38 == 0 ? 0.0f : 0.5f;
                        float f27 = i38 != 0 ? (i38 - 1) * 0.5f : 0.0f;
                        float f28 = i38 == 0 ? 1.0f : 0.5f;
                        i38++;
                        linkedList.add(new l92.a(null, new h(f26, f27, 0.5f, f28, i38, 0, 0, false, 0, 0, 0L, 2016, null)));
                    }
                } else if (size == 4) {
                    int i39 = 0;
                    while (i39 < size) {
                        float f29 = 0.5f * (i39 % 2);
                        float f36 = 0.5f * (i39 / 2);
                        i39++;
                        linkedList.add(new l92.a(null, new h(f29, f36, 0.5f, 0.5f, i39, 0, 0, false, 0, 0, 0L, 2016, null)));
                    }
                } else if (5 <= size && size < 10) {
                    int i46 = 0;
                    while (i46 < size) {
                        float f37 = (i46 % 3) * 0.33333334f;
                        float f38 = (i46 / 3) * 0.33333334f;
                        i46++;
                        linkedList.add(new l92.a(null, new h(f37, f38, 0.33333334f, 0.33333334f, i46, 0, 0, false, 0, 0, 0L, 2016, null)));
                    }
                }
                String str2 = ((x0) cVar.m().a(x0.class)).f444316p.f411178n;
                str = str2 != null ? str2 : "";
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : linkedList3) {
                    if (o.b(((l92.a) obj2).b(), str)) {
                        arrayList3.add(obj2);
                    }
                }
                l92.a aVar3 = (l92.a) n0.Y(arrayList3, 0);
                if (aVar3 != null) {
                    linkedList3.remove(aVar3);
                    l92.a aVar4 = (l92.a) linkedList.get(0);
                    aVar4.f296806a = aVar3.f296806a;
                    h hVar4 = aVar4.f296807b;
                    hVar4.f296838h = false;
                    hVar4.f296835e = 1;
                    int size2 = linkedList3.size();
                    int i47 = 0;
                    while (i47 < size2) {
                        int i48 = i47 + 1;
                        l92.a aVar5 = (l92.a) n0.Y(linkedList, i48);
                        if (aVar5 != null) {
                            aVar5.f296806a = ((l92.a) linkedList3.get(i47)).f296806a;
                            h hVar5 = aVar5.f296807b;
                            hVar5.f296838h = false;
                            hVar5.f296835e = i47 + 2;
                            hVar5.f296839i = ((l92.a) linkedList3.get(i47)).f296807b.f296839i;
                        }
                        i47 = i48;
                    }
                }
            } else if (i16 == 2) {
                Iterator it = linkedList3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((l92.a) next).f296807b.f296835e == 1) {
                        break;
                    }
                }
                l92.a aVar6 = (l92.a) next;
                Iterator it5 = linkedList3.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                    if (o.b(((l92.a) next2).b(), curFocusId)) {
                        break;
                    }
                }
                l92.a aVar7 = (l92.a) next2;
                p pVar = aVar6 != null ? aVar6.f296806a : null;
                if (aVar6 != null) {
                    aVar6.f296806a = aVar7 != null ? aVar7.f296806a : null;
                }
                if (aVar7 != null) {
                    aVar7.f296806a = pVar;
                }
                int i49 = (aVar6 == null || (hVar2 = aVar6.f296807b) == null) ? 0 : hVar2.f296839i;
                h hVar6 = aVar6 != null ? aVar6.f296807b : null;
                if (hVar6 != null) {
                    hVar6.f296839i = (aVar7 == null || (hVar = aVar7.f296807b) == null) ? 0 : hVar.f296839i;
                }
                h hVar7 = aVar7 != null ? aVar7.f296807b : null;
                if (hVar7 != null) {
                    hVar7.f296839i = i49;
                }
                int size3 = linkedList3.size();
                linkedList2 = new LinkedList();
                float f39 = (1.0f - (3 * 0.30481285f)) / 3.0f;
                float f46 = 0.6507937f - f39;
                linkedList2.add(new l92.a(null, new h(0.0f, 0.0f, 1.0f, 1.0f, 1, 0, 1, false, 0, 0, 0L, 1824, null)));
                int i56 = size3 - 1;
                int i57 = 0;
                while (i57 < i56) {
                    linkedList2.add(new l92.a(null, new h(f46, (i26 * f39) + (i57 * 0.30481285f), 0.34920636f, 0.30481285f, i57 + 2, 0, 2, false, 0, 0, 0L, 1824, null)));
                    i57++;
                    i26 = 2;
                }
                int i58 = 0;
                for (Object obj3 : linkedList3) {
                    int i59 = i58 + 1;
                    if (i58 < 0) {
                        c0.p();
                        throw null;
                    }
                    ((l92.a) linkedList2.get(i58)).f296806a = ((l92.a) linkedList3.get(i58)).f296806a;
                    ((l92.a) linkedList2.get(i58)).f296807b.f296839i = ((l92.a) linkedList3.get(i58)).f296807b.f296839i;
                    i58 = i59;
                }
            } else if (i16 == 3) {
                if (this.f303689e == 4) {
                    Iterator it6 = linkedList3.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it6.next();
                        if (((l92.a) next3).f296807b.f296835e == 1) {
                            break;
                        }
                    }
                    l92.a aVar8 = (l92.a) next3;
                    if (aVar8 != null) {
                        String str3 = ((x0) cVar.m().a(x0.class)).f444316p.f411178n;
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (!o.b(aVar8.b(), str3)) {
                            Iterator it7 = linkedList3.iterator();
                            while (true) {
                                if (!it7.hasNext()) {
                                    next4 = null;
                                    break;
                                }
                                next4 = it7.next();
                                if (o.b(((l92.a) next4).b(), str3)) {
                                    break;
                                }
                            }
                            l92.a aVar9 = (l92.a) next4;
                            if (aVar9 != null) {
                                p pVar2 = aVar8.f296806a;
                                aVar8.f296806a = aVar9.f296806a;
                                aVar9.f296806a = pVar2;
                                h hVar8 = aVar8.f296807b;
                                int i66 = hVar8 != null ? hVar8.f296839i : 0;
                                if (hVar8 != null) {
                                    h hVar9 = aVar9.f296807b;
                                    hVar8.f296839i = hVar9 != null ? hVar9.f296839i : 0;
                                }
                                h hVar10 = aVar9.f296807b;
                                if (hVar10 != null) {
                                    hVar10.f296839i = i66;
                                }
                            }
                        }
                    }
                }
                linkedList = new LinkedList();
                int i67 = 0;
                while (i67 < 9) {
                    float f47 = (i67 % 3) * 0.333333f;
                    float f48 = (i67 / 3) * 0.333333f;
                    i67++;
                    linkedList.add(new l92.a(null, new h(f47, f48, 0.333333f, 0.333333f, i67, 0, 0, true, 0, 0, 0L, 1888, null)));
                }
                String str4 = ((x0) cVar.m().a(x0.class)).f444316p.f411178n;
                a(linkedList3, linkedList, str4 != null ? str4 : "");
            } else if (i16 != 4) {
                linkedList2 = linkedList3;
            } else {
                linkedList = new LinkedList();
                linkedList.add(new l92.a(null, new h(0.0f, 0.0f, 0.5f, 1.0f, 1, 0, 1, true, 0, 0, 0L, 1824, null)));
                for (int i68 = 0; i68 < 8; i68++) {
                    linkedList.add(new l92.a(null, new h(((i68 % 2) * 0.25f) + 0.5f, (i68 / 2) * 0.25f, 0.25f, 0.25f, i68 + 2, 0, 2, true, 0, 0, 0L, 1824, null)));
                }
                a(linkedList3, linkedList, curFocusId);
            }
            linkedList2 = linkedList;
        } else if (i16 == 4 || i16 == 2) {
            Object obj4 = linkedList2.get(0);
            o.f(obj4, "get(...)");
            l92.a aVar10 = (l92.a) obj4;
            if (!o.b(aVar10.b(), curFocusId)) {
                Iterator it8 = linkedList2.iterator();
                int i69 = 0;
                while (true) {
                    if (!it8.hasNext()) {
                        break;
                    }
                    Object next5 = it8.next();
                    int i76 = i69 + 1;
                    if (i69 < 0) {
                        c0.p();
                        throw null;
                    }
                    l92.a aVar11 = (l92.a) next5;
                    if (o.b(aVar11.b(), curFocusId)) {
                        p pVar3 = aVar10.f296806a;
                        aVar10.f296806a = aVar11.f296806a;
                        aVar11.f296806a = pVar3;
                        h hVar11 = aVar10.f296807b;
                        int i77 = hVar11 != null ? hVar11.f296839i : 0;
                        if (hVar11 != null) {
                            h hVar12 = aVar11.f296807b;
                            hVar11.f296839i = hVar12 != null ? hVar12.f296839i : 0;
                        }
                        h hVar13 = aVar11.f296807b;
                        if (hVar13 != null) {
                            hVar13.f296839i = i77;
                        }
                    } else {
                        i69 = i76;
                    }
                }
                String str5 = ((x0) cVar.m().a(x0.class)).f444316p.f411178n;
                str = str5 != null ? str5 : "";
                ListIterator listIterator = linkedList2.listIterator(linkedList2.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    if (o.b(((l92.a) objPrevious).b(), str)) {
                        break;
                    }
                }
                l92.a aVar12 = (l92.a) objPrevious;
                if (aVar12 != null) {
                    this.f303690f = aVar12.f296807b.f296835e;
                }
            }
        }
        boolean zI = cVar.i();
        c cVar2 = this.f303688d;
        cVar2.f303699h = zI;
        this.f303689e = i16;
        r rVar = r.f334077a;
        j jVar = this.f303692h;
        if (i16 == 3) {
            i17 = 2;
            z16 = false;
            LinkedList linkedListK = rVar.k(list);
            m2.j("FinderLiveMicNewPreviewLayoutManager", "pointList size = " + linkedListK.size() + " list = " + linkedListK, null);
            j.b(jVar, linkedListK, 0, 2, null);
        } else if (i16 != 4) {
            i17 = 2;
            z16 = false;
            j.b(jVar, new LinkedList(), 0, 2, null);
        } else {
            i17 = 2;
            z16 = false;
            LinkedList linkedListJ = rVar.j(list);
            m2.j("FinderLiveMicNewPreviewLayoutManager", "pointList size = " + linkedListJ.size() + " list = " + linkedListJ, null);
            j.b(jVar, linkedListJ, 0, 2, null);
        }
        int i78 = f303684i;
        if (i16 != i17) {
            if (i16 != 3) {
                if (i16 != 4) {
                    int size4 = linkedList2.size();
                    if (size4 != 1) {
                        if ((5 > size4 || size4 >= 7) ? z16 : true) {
                            i18 = i78 * 1;
                        }
                    }
                    f18 = i78;
                    f17 = 0.5625f;
                    i18 = (int) (f18 * f17);
                } else {
                    f16 = 1.1195652f;
                    i18 = (int) (i78 * f16);
                }
            }
            f18 = i78;
            f17 = 1.0f;
            i18 = (int) (f18 * f17);
        } else {
            if (linkedList2.size() > 1) {
                f16 = 0.6737968f;
                i18 = (int) (i78 * f16);
            }
            f18 = i78;
            f17 = 0.5625f;
            i18 = (int) (f18 * f17);
        }
        ViewGroup.LayoutParams layoutParams = this.f303687c.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i18;
            layoutParams.height = i78;
        }
        cVar2.h(i16, linkedList2);
        cVar2.f();
        this.f303691g = linkedList2;
        return linkedList2;
    }
}
