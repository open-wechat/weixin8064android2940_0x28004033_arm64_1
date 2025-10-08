package com.tencent.mm.plugin.finder.extension.reddot;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.oc0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.pk2;
import wq4.s14;
import wq4.sh0;
import wq4.u50;
import wq4.v14;
import wq4.xi;

/* loaded from: classes9.dex */
public final class r5 {

    /* renamed from: a, reason: collision with root package name */
    public final da f100050a;

    /* renamed from: b, reason: collision with root package name */
    public final String f100051b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f100052c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f100053d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f100054e;

    /* renamed from: f, reason: collision with root package name */
    public WindowManager f100055f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f100056g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f100057h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f100058i;

    /* renamed from: j, reason: collision with root package name */
    public List f100059j;

    /* renamed from: k, reason: collision with root package name */
    public List f100060k;

    /* renamed from: l, reason: collision with root package name */
    public WeakReference f100061l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f100062m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f100063n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f100064o;

    public r5(da controller) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f100050a = controller;
        this.f100051b = "Finder.RedDotFreqCtrlWindow";
        this.f100052c = oh5.h.a(i5.f99796d);
        this.f100053d = oh5.h.a(h5.f99752d);
        oh5.h.a(l5.f99918d);
        this.f100057h = oh5.h.a(m5.f99926d);
        this.f100058i = oh5.h.a(q5.f99999d);
        this.f100062m = oh5.h.a(new k5(this));
        this.f100063n = oh5.h.a(g5.f99735d);
        this.f100064o = oh5.h.a(o5.f99965d);
    }

    public final Map a() {
        return (Map) ((oh5.n) this.f100052c).getValue();
    }

    public final String b() {
        return (String) ((oh5.n) this.f100064o).getValue();
    }

    public final com.tencent.mm.sdk.platformtools.c0 c() {
        return (com.tencent.mm.sdk.platformtools.c0) ((oh5.n) this.f100058i).getValue();
    }

    public final void d() {
        boolean z16;
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z17) {
            ah0.v.V(new j5(this));
        }
    }

    public final void e(boolean z16) {
        if (z16 != this.f100054e) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f100051b, "showing from:" + this.f100054e + " to " + z16, null);
        }
        this.f100054e = z16;
    }

    public final boolean f() {
        boolean z16;
        boolean z17;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (!z17) {
            return false;
        }
        if (this.f100054e) {
            return true;
        }
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(context)) {
            ah0.v.V(new n5(this, context));
            e(true);
            return true;
        }
        kotlin.jvm.internal.o.d(context);
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName()));
        intent.setFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/extension/reddot/FinderRedDotFreqCtrlWindow", "requestPermission", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/extension/reddot/FinderRedDotFreqCtrlWindow", "requestPermission", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.lang.StringBuilder] */
    public final void g(r4 freqController, pk2 freqConfig, Map nmMap, Map penalizedMap, Map businessTypePenalizedMap, List list, List list2, List list3) {
        boolean z16;
        boolean z17;
        boolean z18;
        ArrayList arrayList;
        ?? sb6;
        ArrayList arrayList2;
        ?? sb7;
        String string;
        kotlin.jvm.internal.o.g(freqController, "freqController");
        kotlin.jvm.internal.o.g(freqConfig, "freqConfig");
        kotlin.jvm.internal.o.g(nmMap, "nmMap");
        kotlin.jvm.internal.o.g(penalizedMap, "penalizedMap");
        kotlin.jvm.internal.o.g(businessTypePenalizedMap, "businessTypePenalizedMap");
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (z17) {
            StringBuilder sb8 = new StringBuilder("\u603b\u5f00\u5173:" + freqController.f100040q + '\n');
            sb8.append("nm\u914d\u7f6e:\n");
            StringBuilder sb9 = new StringBuilder();
            LinkedList<u50> linkedListD = z9.d(freqConfig, 0, null, 3, null);
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(linkedListD, 10));
            for (u50 u50Var : linkedListD) {
                arrayList3.add("(n:" + u50Var.getInteger(0) + " m:" + u50Var.getInteger(1) + ')');
            }
            sb9.append(arrayList3);
            sb9.append('\n');
            sb8.append(sb9.toString());
            LinkedList list4 = freqConfig.getList(4);
            boolean z19 = list4 == null || list4.isEmpty();
            oh5.g gVar = this.f100053d;
            if (!z19) {
                sb8.append("\u81ea\u5b9a\u4e49nm\u914d\u7f6e:\n");
                StringBuilder sb10 = new StringBuilder();
                LinkedList list5 = freqConfig.getList(4);
                kotlin.jvm.internal.o.f(list5, "getBiz_control_items(...)");
                ArrayList arrayList4 = new ArrayList(ph5.d0.q(list5, 10));
                Iterator it = list5.iterator();
                while (it.hasNext()) {
                    xi xiVar = (xi) it.next();
                    StringBuilder sb11 = new StringBuilder();
                    Iterator it5 = it;
                    Object objValueOf = (String) ((Map) ((oh5.n) gVar).getValue()).get(Integer.valueOf(xiVar.getInteger(2)));
                    if (objValueOf == null) {
                        objValueOf = Integer.valueOf(xiVar.getInteger(2));
                    }
                    sb11.append(objValueOf);
                    sb11.append(':');
                    LinkedList list6 = xiVar.getList(1);
                    kotlin.jvm.internal.o.f(list6, "getControl_items(...)");
                    ArrayList arrayList5 = new ArrayList(ph5.d0.q(list6, 10));
                    for (Iterator it6 = list6.iterator(); it6.hasNext(); it6 = it6) {
                        u50 u50Var2 = (u50) it6.next();
                        arrayList5.add("n:" + u50Var2.getInteger(0) + " m:" + u50Var2.getInteger(1));
                    }
                    sb11.append(arrayList5);
                    sb11.append('\n');
                    arrayList4.add(sb11.toString());
                    it = it5;
                }
                sb10.append(arrayList4);
                sb10.append('\n');
                sb8.append(sb10.toString());
            }
            sb8.append("\u70b9\u51fb\u95f4\u9694:" + freqConfig.getInteger(1) + "s\n");
            sb8.append("\u6700\u5927\u53ef\u66dd\u5149\u7ea2\u70b9:" + freqConfig.getInteger(2) + '\n');
            sb8.append(b());
            r4 r4Var = (r4) this.f100050a;
            if (r4Var.h()) {
                sb8.append("\u7ea2\u70b9AI\u6a21\u578b:\n");
                sb8.append(r4Var.s(a()));
            } else if (oc0.f120146a.v()) {
                sb8.append("\u7ea2\u70b9AI\u6a21\u578b:\n");
                sb8.append(r4Var.s(a()));
                sb8.append("\u540c\u5c4f\u9650\u5236\u7b56\u7565:\n");
                sb8.append(r4Var.r((Map) ((oh5.n) gVar).getValue()));
            } else {
                sb8.append("\u540c\u5c4f\u9650\u5236\u7b56\u7565:\n");
                sb8.append(r4Var.r((Map) ((oh5.n) gVar).getValue()));
            }
            sh0 sh0Var = (sh0) freqConfig.getCustom(5);
            if (sh0Var != null) {
                sb8.append(b());
                sb8.append("\u8c41\u514d\u7b56\u7565:\n");
                LinkedList list7 = sh0Var.getList(2);
                kotlin.jvm.internal.o.f(list7, "getBusiness_type_priorities(...)");
                ArrayList arrayList6 = new ArrayList(ph5.d0.q(list7, 10));
                Iterator it7 = list7.iterator();
                while (it7.hasNext()) {
                    arrayList6.add((String) ((Map) ((oh5.n) gVar).getValue()).get((Integer) it7.next()));
                }
                sb8.append(arrayList6);
                sb8.append("\t\u662f\u5426\u53c2\u4e0e\u540c\u5c4f\u8ba1\u6570:");
                sb8.append(sh0Var.getBoolean(1));
                sb8.append("\n");
            }
            sb8.append(b());
            sb8.append("\u53c2\u4e0e\u9891\u63a7\u7684\u4e1a\u52a1:\n");
            for (String str3 : r4.H.e()) {
                m3 m3Var = r4.H;
                if (r4.L.contains(str3)) {
                    List list8 = (List) m3Var.d().get(str3);
                    if (list8 != null) {
                        Iterator it8 = list8.iterator();
                        while (it8.hasNext()) {
                            String str4 = (String) a().get(r4.H.b(str3, ((Number) it8.next()).intValue()));
                            if (str4 == null) {
                                str4 = str3;
                            }
                            sb8.append(str4.concat(";"));
                        }
                    }
                } else {
                    StringBuilder sb12 = new StringBuilder();
                    String str5 = (String) a().get(str3);
                    if (str5 != null) {
                        str3 = str5;
                    }
                    sb12.append(str3);
                    sb12.append(';');
                    sb8.append(sb12.toString());
                }
            }
            sb8.append("\n");
            if (list != null) {
                sb8.append(b());
                sb8.append("\u3010\u7ea2\u70b9\u66dd\u5149\u3011\n");
                StringBuilder sb13 = new StringBuilder();
                ArrayList arrayList7 = new ArrayList(ph5.d0.q(list, 10));
                Iterator it9 = list.iterator();
                while (it9.hasNext()) {
                    arrayList7.add((String) a().get(((v14) it9.next()).getString(2)));
                }
                sb13.append(arrayList7);
                sb13.append('\n');
                sb8.append(sb13.toString());
            }
            if (!(list2 == null || list2.isEmpty())) {
                sb8.append(b());
                sb8.append("\u3010s\u7ea7\u7ea2\u70b9\u66dd\u5149\u3011\n");
                StringBuilder sb14 = new StringBuilder();
                ArrayList arrayList8 = new ArrayList(ph5.d0.q(list2, 10));
                Iterator it10 = list2.iterator();
                while (it10.hasNext()) {
                    arrayList8.add((String) a().get(((v14) it10.next()).getString(2)));
                }
                sb14.append(arrayList8);
                sb14.append('\n');
                sb8.append(sb14.toString());
            }
            if (!(list3 == null || list3.isEmpty())) {
                sb8.append(b());
                sb8.append("\u3010\u8c41\u514d\u7ea2\u70b9\u66dd\u5149\u3011\n");
                StringBuilder sb15 = new StringBuilder();
                ArrayList arrayList9 = new ArrayList(ph5.d0.q(list3, 10));
                Iterator it11 = list3.iterator();
                while (it11.hasNext()) {
                    arrayList9.add((String) a().get(((v14) it11.next()).getString(2)));
                }
                sb15.append(arrayList9);
                sb15.append('\n');
                sb8.append(sb15.toString());
            }
            sb8.append(b());
            sb8.append("\u3010\u5f53\u524d\u4e1a\u52a1\u66dd\u5149\u6b21\u6570\u548c\u60e9\u7f5a\u6b21\u6570\u3011\n");
            for (String str6 : r4.H.e()) {
                Collection collectionValues = nmMap.values();
                ArrayList arrayList10 = new ArrayList();
                for (Object obj : collectionValues) {
                    if (kotlin.jvm.internal.o.b(((xa) obj).field_findTabRedDotPath, str6)) {
                        arrayList10.add(obj);
                    }
                }
                if (!arrayList10.isEmpty()) {
                    int size = arrayList10.size();
                    sb8.append("[");
                    Iterator it12 = arrayList10.iterator();
                    int i16 = 0;
                    while (it12.hasNext()) {
                        Object next = it12.next();
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        xa xaVar = (xa) next;
                        StringBuilder sb16 = new StringBuilder();
                        sb16.append((String) a().get(xaVar.field_dicPath));
                        sb16.append(" n=");
                        sb16.append(xaVar.field_exposeCnt.getInteger(0));
                        sb16.append(" m=");
                        sb16.append(xaVar.field_banCnt.getInteger(0));
                        int i18 = xaVar.field_exposeCntLimit;
                        int i19 = xaVar.field_exposeCntStrategy;
                        if (i18 > 0) {
                            StringBuilder sb17 = new StringBuilder(" \u5c55\u793a");
                            sb17.append(i18);
                            sb17.append("\u6b21\u540e");
                            sb17.append(i19 != 1 ? i19 != 2 ? "do nothing" : "\u5220\u9664" : "\u5237\u65b0");
                            string = sb17.toString();
                        } else {
                            string = "";
                        }
                        sb16.append(string);
                        sb8.append(sb16.toString());
                        if (i16 < size - 1) {
                            sb8.append("\n");
                        }
                        i16 = i17;
                    }
                    sb8.append("]\n");
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : penalizedMap.entrySet()) {
                if (((s14) entry.getValue()).getBoolean(0)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if ((!businessTypePenalizedMap.isEmpty()) || (!linkedHashMap.isEmpty())) {
                sb8.append(b());
                sb8.append("\u3010\u5b50\u4e1a\u52a1\u5f53\u524d\u88ab\u60e9\u7f5a\u7684\u961f\u5217\u3011\n");
                StringBuilder sb18 = new StringBuilder();
                ArrayList arrayList11 = new ArrayList(businessTypePenalizedMap.size());
                for (Map.Entry entry2 : businessTypePenalizedMap.entrySet()) {
                    StringBuilder sb19 = new StringBuilder();
                    sb19.append((String) a().get(entry2.getKey()));
                    sb19.append(" \u961f\u5217=");
                    LinkedList list9 = ((xa) entry2.getValue()).field_businessTypeBanModel.getList(1);
                    kotlin.jvm.internal.o.f(list9, "getBanPathList(...)");
                    ArrayList arrayList12 = new ArrayList(ph5.d0.q(list9, 10));
                    Iterator it13 = list9.iterator();
                    while (it13.hasNext()) {
                        arrayList12.add((String) a().get((String) it13.next()));
                    }
                    sb19.append(arrayList12);
                    sb19.append(" \u6307\u9488=");
                    sb19.append(((xa) entry2.getValue()).field_businessTypeBanModel.getInteger(0));
                    sb19.append('\n');
                    arrayList11.add(sb19.toString());
                }
                z18 = false;
                sb18.append(arrayList11);
                sb18.append('\n');
                sb8.append(sb18.toString());
            } else {
                z18 = false;
            }
            if (!linkedHashMap.isEmpty()) {
                sb8.append(b());
                sb8.append("\u3010\u53d1\u73b0\u9875\u671f\u95f4\u88ab\u60e9\u7f5a\u4e1a\u52a1\u3011\n");
                StringBuilder sb20 = new StringBuilder();
                ArrayList arrayList13 = new ArrayList(linkedHashMap.size());
                Iterator it14 = linkedHashMap.entrySet().iterator();
                while (it14.hasNext()) {
                    arrayList13.add((String) a().get(((Map.Entry) it14.next()).getKey()));
                }
                sb20.append(arrayList13);
                sb20.append('\n');
                sb8.append(sb20.toString());
            }
            List list10 = this.f100060k;
            if (!((list10 == null || list10.isEmpty()) ? true : z18)) {
                sb8.append(b());
                sb8.append("\u3010\u8d85\u8fc7\u6700\u5927\u66dd\u5149\u6570\u88ab\u4e22\u5f03\u3011\n");
                StringBuilder sb21 = new StringBuilder();
                List<oh5.l> list11 = this.f100060k;
                if (list11 != null) {
                    arrayList2 = new ArrayList(ph5.d0.q(list11, 10));
                    for (oh5.l lVar : list11) {
                        boolean zContainsKey = c().f181998b.containsKey(lVar.f319908e);
                        Object obj2 = lVar.f319907d;
                        if (zContainsKey) {
                            String str7 = (String) a().get(obj2);
                            if (str7 == null) {
                                str7 = "";
                            }
                            sb7 = new StringBuilder(str7);
                            sb7.append(" [\u9ad8\u4f18(");
                            List<oh5.l> list12 = (List) c().b(lVar.f319908e);
                            if (list12 != null) {
                                for (oh5.l lVar2 : list12) {
                                    sb7.append((String) a().get(lVar2.f319907d));
                                    sb7.append("_");
                                    sb7.append(lVar2.f319908e);
                                }
                            }
                            sb7.append(" )]");
                        } else {
                            sb7 = a().get(obj2);
                        }
                        arrayList2.add(sb7);
                    }
                } else {
                    arrayList2 = null;
                }
                sb21.append(arrayList2);
                sb21.append("}\n");
                sb8.append(sb21.toString());
            }
            List list13 = this.f100059j;
            if (list13 == null || ((ArrayList) list13).isEmpty()) {
                z18 = true;
            }
            if (!z18) {
                sb8.append(b());
                sb8.append("\u3010\u6700\u8fd1\u4e00\u6b21\u63a5\u6536\u65f6\u8d85\u8fc7\u6700\u5927\u66dd\u5149\u6570\u88ab\u4e22\u5f03\u3011\n");
                StringBuilder sb22 = new StringBuilder();
                List list14 = this.f100059j;
                if (list14 != null) {
                    arrayList = new ArrayList(ph5.d0.q(list14, 10));
                    Iterator it15 = ((ArrayList) list14).iterator();
                    while (it15.hasNext()) {
                        oh5.l lVar3 = (oh5.l) it15.next();
                        boolean zContainsKey2 = c().f181998b.containsKey(lVar3.f319908e);
                        Object obj3 = lVar3.f319907d;
                        if (zContainsKey2) {
                            String str8 = (String) a().get(obj3);
                            if (str8 == null) {
                                str8 = "";
                            }
                            sb6 = new StringBuilder(str8);
                            sb6.append(" \u9ad8\u4f18(");
                            List<oh5.l> list15 = (List) c().b(lVar3.f319908e);
                            if (list15 != null) {
                                for (oh5.l lVar4 : list15) {
                                    sb6.append((String) a().get(lVar4.f319907d));
                                    sb6.append(lVar4.f319908e);
                                }
                            }
                            sb6.append(" )");
                        } else {
                            sb6 = a().get(obj3);
                        }
                        arrayList.add(sb6);
                    }
                } else {
                    arrayList = null;
                }
                sb22.append(arrayList);
                sb22.append("}\n");
                sb8.append(sb22.toString());
            }
            ah0.v.V(new p5(this, sb8));
        }
    }
}
