package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.google.android.gms.gcm.Task;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.cc;
import com.tencent.mapsdk.internal.cg;
import com.tencent.mapsdk.internal.hq;
import com.tencent.mapsdk.internal.ko;
import com.tencent.mapsdk.internal.rk;
import com.tencent.mapsdk.internal.v;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.VisibleRegion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes11.dex */
public final class rl implements cg {

    /* renamed from: k */
    private static final String f32643k = "PromoteImageCache";

    /* renamed from: a */
    boolean f32644a;

    /* renamed from: b */
    cg.a f32645b;

    /* renamed from: c */
    final cd f32646c;

    /* renamed from: d */
    final b f32647d;

    /* renamed from: e */
    final Map<cc, Boolean> f32648e;

    /* renamed from: f */
    final Map<cc, Boolean> f32649f;

    /* renamed from: g */
    final Map<cc, Boolean> f32650g;

    /* renamed from: h */
    final Map<cc, Boolean> f32651h;

    /* renamed from: i */
    final Map<String, Set<cc>> f32652i;

    /* renamed from: j */
    final a f32653j;

    /* renamed from: l */
    private int f32654l;

    /* renamed from: m */
    private int f32655m;

    /* renamed from: n */
    private final lw f32656n;

    /* renamed from: o */
    private final lu f32657o;

    /* renamed from: p */
    private final ko.a<Boolean> f32658p;

    /* renamed from: com.tencent.mapsdk.internal.rl$1 */
    public class AnonymousClass1 extends ko.a<Boolean> {
        public AnonymousClass1() {
        }

        private void a(Boolean bool) {
            if (!bool.booleanValue() || rl.this.f32645b == null) {
                LogUtil.b(rl.f32643k, "thisCallbackRunnable do nothing !");
                return;
            }
            LogUtil.b(rl.f32643k, "notify layer handle result before :" + rl.this.f32651h.size() + "|" + rl.this.f32650g.size() + "|" + rl.this.f32649f.size());
            rl rlVar = rl.this;
            rlVar.f32645b.a(rlVar.f32651h.keySet(), rl.this.f32650g.keySet(), rl.this.f32649f.keySet());
            for (cc ccVar : rl.this.f32649f.keySet()) {
                if (ccVar.g() == cc.a.REMOVE) {
                    rl.this.f32649f.remove(ccVar);
                    rl.this.f32648e.remove(ccVar);
                }
            }
            for (cc ccVar2 : rl.this.f32651h.keySet()) {
                if (ccVar2.g() == cc.a.ADD) {
                    rl.this.f32651h.remove(ccVar2);
                }
            }
            for (cc ccVar3 : rl.this.f32650g.keySet()) {
                if (ccVar3.g() == cc.a.ADD || ccVar3.g() == cc.a.SHOWING) {
                    rl.this.f32650g.remove(ccVar3);
                }
            }
            LogUtil.b(rl.f32643k, "notify layer handle result after:" + rl.this.f32651h.size() + "|" + rl.this.f32650g.size() + "|" + rl.this.f32649f.size());
        }

        @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
        public final /* synthetic */ void callback(Object obj) {
            if (!((Boolean) obj).booleanValue() || rl.this.f32645b == null) {
                LogUtil.b(rl.f32643k, "thisCallbackRunnable do nothing !");
                return;
            }
            LogUtil.b(rl.f32643k, "notify layer handle result before :" + rl.this.f32651h.size() + "|" + rl.this.f32650g.size() + "|" + rl.this.f32649f.size());
            rl rlVar = rl.this;
            rlVar.f32645b.a(rlVar.f32651h.keySet(), rl.this.f32650g.keySet(), rl.this.f32649f.keySet());
            for (cc ccVar : rl.this.f32649f.keySet()) {
                if (ccVar.g() == cc.a.REMOVE) {
                    rl.this.f32649f.remove(ccVar);
                    rl.this.f32648e.remove(ccVar);
                }
            }
            for (cc ccVar2 : rl.this.f32651h.keySet()) {
                if (ccVar2.g() == cc.a.ADD) {
                    rl.this.f32651h.remove(ccVar2);
                }
            }
            for (cc ccVar3 : rl.this.f32650g.keySet()) {
                if (ccVar3.g() == cc.a.ADD || ccVar3.g() == cc.a.SHOWING) {
                    rl.this.f32650g.remove(ccVar3);
                }
            }
            LogUtil.b(rl.f32643k, "notify layer handle result after:" + rl.this.f32651h.size() + "|" + rl.this.f32650g.size() + "|" + rl.this.f32649f.size());
        }
    }

    public rl(cd cdVar) {
        lw lwVar = new lw();
        this.f32656n = lwVar;
        this.f32657o = new ma();
        this.f32647d = new b();
        this.f32648e = new ConcurrentHashMap();
        this.f32649f = new ConcurrentHashMap();
        this.f32650g = new ConcurrentHashMap();
        this.f32651h = new ConcurrentHashMap();
        this.f32652i = new ConcurrentHashMap();
        this.f32653j = new a();
        this.f32658p = new ko.a<Boolean>() { // from class: com.tencent.mapsdk.internal.rl.1
            public AnonymousClass1() {
            }

            private void a(Boolean bool) {
                if (!bool.booleanValue() || rl.this.f32645b == null) {
                    LogUtil.b(rl.f32643k, "thisCallbackRunnable do nothing !");
                    return;
                }
                LogUtil.b(rl.f32643k, "notify layer handle result before :" + rl.this.f32651h.size() + "|" + rl.this.f32650g.size() + "|" + rl.this.f32649f.size());
                rl rlVar = rl.this;
                rlVar.f32645b.a(rlVar.f32651h.keySet(), rl.this.f32650g.keySet(), rl.this.f32649f.keySet());
                for (cc ccVar : rl.this.f32649f.keySet()) {
                    if (ccVar.g() == cc.a.REMOVE) {
                        rl.this.f32649f.remove(ccVar);
                        rl.this.f32648e.remove(ccVar);
                    }
                }
                for (cc ccVar2 : rl.this.f32651h.keySet()) {
                    if (ccVar2.g() == cc.a.ADD) {
                        rl.this.f32651h.remove(ccVar2);
                    }
                }
                for (cc ccVar3 : rl.this.f32650g.keySet()) {
                    if (ccVar3.g() == cc.a.ADD || ccVar3.g() == cc.a.SHOWING) {
                        rl.this.f32650g.remove(ccVar3);
                    }
                }
                LogUtil.b(rl.f32643k, "notify layer handle result after:" + rl.this.f32651h.size() + "|" + rl.this.f32650g.size() + "|" + rl.this.f32649f.size());
            }

            @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
            public final /* synthetic */ void callback(Object obj) {
                if (!((Boolean) obj).booleanValue() || rl.this.f32645b == null) {
                    LogUtil.b(rl.f32643k, "thisCallbackRunnable do nothing !");
                    return;
                }
                LogUtil.b(rl.f32643k, "notify layer handle result before :" + rl.this.f32651h.size() + "|" + rl.this.f32650g.size() + "|" + rl.this.f32649f.size());
                rl rlVar = rl.this;
                rlVar.f32645b.a(rlVar.f32651h.keySet(), rl.this.f32650g.keySet(), rl.this.f32649f.keySet());
                for (cc ccVar : rl.this.f32649f.keySet()) {
                    if (ccVar.g() == cc.a.REMOVE) {
                        rl.this.f32649f.remove(ccVar);
                        rl.this.f32648e.remove(ccVar);
                    }
                }
                for (cc ccVar2 : rl.this.f32651h.keySet()) {
                    if (ccVar2.g() == cc.a.ADD) {
                        rl.this.f32651h.remove(ccVar2);
                    }
                }
                for (cc ccVar3 : rl.this.f32650g.keySet()) {
                    if (ccVar3.g() == cc.a.ADD || ccVar3.g() == cc.a.SHOWING) {
                        rl.this.f32650g.remove(ccVar3);
                    }
                }
                LogUtil.b(rl.f32643k, "notify layer handle result after:" + rl.this.f32651h.size() + "|" + rl.this.f32650g.size() + "|" + rl.this.f32649f.size());
            }
        };
        this.f32646c = cdVar;
        lwVar.a(new mb() { // from class: com.tencent.mapsdk.internal.rl.2
            public AnonymousClass2() {
            }

            @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
            public final void a(String str, byte[] bArr) {
                super.a(str, bArr);
                Set<cc> set = rl.this.f32652i.get(str);
                if (set != null) {
                    Iterator<cc> it = set.iterator();
                    while (it.hasNext()) {
                        rl.this.a(str, bArr, it.next());
                    }
                }
            }

            @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
            public final void c(String str) {
                super.c(str);
                Set<cc> setRemove = rl.this.f32652i.remove(str);
                if (setRemove != null) {
                    for (cc ccVar : setRemove) {
                        if (ccVar != null && ccVar.b(rl.this.f32644a) != null) {
                            ccVar.a(cc.a.WILL_ADD);
                            rl.this.f32651h.put(ccVar, Boolean.TRUE);
                        }
                    }
                }
                if (!rl.this.f32652i.isEmpty() || rl.this.f32651h.isEmpty()) {
                    return;
                }
                LogUtil.b(rl.f32643k, "onCompleted all icons to add on layer");
                rl.this.b();
            }

            @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
            public final void a(String str, lx lxVar) {
                LogUtil.b(rl.f32643k, "download icon " + lxVar + " url : " + str);
                if (lxVar == lx.CANCEL || lxVar == lx.ERROR) {
                    rl.this.f32653j.c(str);
                }
            }
        });
    }

    public static class a extends lg<String, byte[]> {
        public a() {
            super(Task.EXTRAS_LIMIT_BYTES);
        }

        @Override // com.tencent.mapsdk.internal.lg
        public final /* bridge */ /* synthetic */ int a(byte[] bArr) {
            return bArr.length;
        }

        /* renamed from: a */
        private static int a2(byte[] bArr) {
            return bArr.length;
        }
    }

    private boolean b(List<cc> list) {
        LogUtil.b(f32643k, "mergeNewImages ... :".concat(String.valueOf(list)));
        List[] listArrA = hq.a((List) new ArrayList(this.f32648e.keySet()), (List) list);
        LogUtil.b(f32643k, "diff :" + listArrA[0]);
        LogUtil.b(f32643k, "same :" + listArrA[1]);
        LogUtil.b(f32643k, "insert :" + listArrA[2]);
        LogUtil.b(f32643k, "merge :" + listArrA[3]);
        Iterator it = listArrA[3].iterator();
        while (it.hasNext()) {
            this.f32648e.put((cc) it.next(), Boolean.TRUE);
        }
        if (listArrA[1].size() > 0) {
            a(this.f32650g, (List<cc>) listArrA[1], cc.a.WILL_UPDATE);
        }
        if (listArrA[2].size() > 0) {
            a(this.f32651h, (List<cc>) listArrA[2], cc.a.WILL_ADD);
        }
        return listArrA[1].size() > 0 || listArrA[2].size() > 0;
    }

    public final void a(String str, byte[] bArr, cc ccVar) {
        BitmapDescriptor bitmapDescriptorA;
        if (ccVar != null) {
            String strA = ccVar.a(false);
            String strA2 = ccVar.a(true);
            if (str.equals(strA)) {
                BitmapDescriptor bitmapDescriptorA2 = this.f32646c.a(ccVar, bArr, false, false);
                if (bitmapDescriptorA2 != null) {
                    ccVar.a(bitmapDescriptorA2, false);
                }
                if (hr.a(strA2)) {
                    ccVar.a(this.f32646c.a(ccVar, bArr, true, true), true);
                    return;
                }
                return;
            }
            if (!str.equals(strA2) || (bitmapDescriptorA = this.f32646c.a(ccVar, bArr, true, false)) == null) {
                return;
            }
            ccVar.a(bitmapDescriptorA, true);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.rl$3 */
    public class AnonymousClass3 extends ko.g<Boolean> {

        /* renamed from: a */
        final /* synthetic */ String f32661a;

        /* renamed from: b */
        final /* synthetic */ String f32662b;

        /* renamed from: c */
        final /* synthetic */ v.c f32663c;

        public AnonymousClass3(String str, String str2, v.c cVar) {
            this.f32661a = str;
            this.f32662b = str2;
            this.f32663c = cVar;
        }

        private Boolean a() {
            LogUtil.b(rl.f32643k, "load from network ... range:" + this.f32661a + " level:" + this.f32662b);
            NetResponse netResponseFetchData = cf.b().fetchData(this.f32661a, this.f32662b);
            if (netResponseFetchData.available()) {
                String data = netResponseFetchData.getData();
                LogUtil.b(rl.f32643k, "fetch json:".concat(String.valueOf(data)));
                if (!TextUtils.isEmpty(data)) {
                    List<cc> listA = rl.this.f32646c.a(data);
                    LogUtil.b(rl.f32643k, "mergeNewImages :" + listA.size());
                    rl.this.f32647d.a(this.f32663c, listA);
                    if (rl.a(rl.this, listA)) {
                        List[] listArrA = hq.a((List) new ArrayList(rl.this.f32651h.keySet()), (List) new ArrayList(rl.this.f32650g.keySet()));
                        LogUtil.b(rl.f32643k, "notify new or update Images :" + listArrA[3].size());
                        LogUtil.b(rl.f32643k, "notify downloadIcons :".concat(String.valueOf(rl.b(rl.this, listArrA[3]))));
                        int iIntValue = ((Integer) hq.a((Iterable) listArrA[3], (hq.e) new AnonymousClass1(0))).intValue();
                        StringBuilder sb6 = new StringBuilder("notify update ? ");
                        sb6.append(iIntValue > 0);
                        LogUtil.b(rl.f32643k, sb6.toString());
                        return Boolean.valueOf(iIntValue > 0);
                    }
                }
            }
            return Boolean.FALSE;
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() {
            LogUtil.b(rl.f32643k, "load from network ... range:" + this.f32661a + " level:" + this.f32662b);
            NetResponse netResponseFetchData = cf.b().fetchData(this.f32661a, this.f32662b);
            if (netResponseFetchData.available()) {
                String data = netResponseFetchData.getData();
                LogUtil.b(rl.f32643k, "fetch json:".concat(String.valueOf(data)));
                if (!TextUtils.isEmpty(data)) {
                    List<cc> listA = rl.this.f32646c.a(data);
                    LogUtil.b(rl.f32643k, "mergeNewImages :" + listA.size());
                    rl.this.f32647d.a(this.f32663c, listA);
                    if (rl.a(rl.this, listA)) {
                        List[] listArrA = hq.a((List) new ArrayList(rl.this.f32651h.keySet()), (List) new ArrayList(rl.this.f32650g.keySet()));
                        LogUtil.b(rl.f32643k, "notify new or update Images :" + listArrA[3].size());
                        LogUtil.b(rl.f32643k, "notify downloadIcons :".concat(String.valueOf(rl.b(rl.this, listArrA[3]))));
                        int iIntValue = ((Integer) hq.a((Iterable) listArrA[3], (hq.e) new AnonymousClass1(0))).intValue();
                        StringBuilder sb6 = new StringBuilder("notify update ? ");
                        sb6.append(iIntValue > 0);
                        LogUtil.b(rl.f32643k, sb6.toString());
                        return Boolean.valueOf(iIntValue > 0);
                    }
                }
            }
            return Boolean.FALSE;
        }

        /* renamed from: com.tencent.mapsdk.internal.rl$3$1 */
        public class AnonymousClass1 extends hq.e<cc, Integer> {
            public AnonymousClass1(Integer num) {
                super(num);
            }

            @Override // com.tencent.mapsdk.internal.hq.e
            public final /* synthetic */ Integer a(Integer num, cc ccVar) {
                Integer num2 = num;
                cc ccVar2 = ccVar;
                if (ccVar2.g() == cc.a.WILL_ADD || ccVar2.g() == cc.a.WILL_UPDATE || ccVar2.g() == cc.a.WILL_REMOVE) {
                    return Integer.valueOf(num2.intValue() + 1);
                }
                return 0;
            }

            /* renamed from: a */
            private static Integer a2(Integer num, cc ccVar) {
                if (ccVar.g() != cc.a.WILL_ADD && ccVar.g() != cc.a.WILL_UPDATE && ccVar.g() != cc.a.WILL_REMOVE) {
                    return 0;
                }
                return Integer.valueOf(num.intValue() + 1);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.rl$2 */
    public class AnonymousClass2 extends mb {
        public AnonymousClass2() {
        }

        @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
        public final void a(String str, byte[] bArr) {
            super.a(str, bArr);
            Set<cc> set = rl.this.f32652i.get(str);
            if (set != null) {
                Iterator<cc> it = set.iterator();
                while (it.hasNext()) {
                    rl.this.a(str, bArr, it.next());
                }
            }
        }

        @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
        public final void c(String str) {
            super.c(str);
            Set<cc> setRemove = rl.this.f32652i.remove(str);
            if (setRemove != null) {
                for (cc ccVar : setRemove) {
                    if (ccVar != null && ccVar.b(rl.this.f32644a) != null) {
                        ccVar.a(cc.a.WILL_ADD);
                        rl.this.f32651h.put(ccVar, Boolean.TRUE);
                    }
                }
            }
            if (!rl.this.f32652i.isEmpty() || rl.this.f32651h.isEmpty()) {
                return;
            }
            LogUtil.b(rl.f32643k, "onCompleted all icons to add on layer");
            rl.this.b();
        }

        @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
        public final void a(String str, lx lxVar) {
            LogUtil.b(rl.f32643k, "download icon " + lxVar + " url : " + str);
            if (lxVar == lx.CANCEL || lxVar == lx.ERROR) {
                rl.this.f32653j.c(str);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.cg
    public final void a(cg.a aVar) {
        this.f32645b = aVar;
    }

    @Override // com.tencent.mapsdk.internal.cg
    public final void a() {
        LogUtil.b(f32643k, "destroyCache ... ");
        this.f32653j.a();
        this.f32647d.a();
        this.f32648e.clear();
        this.f32651h.clear();
        this.f32649f.clear();
        this.f32650g.clear();
        this.f32652i.clear();
        this.f32645b = null;
    }

    public final void b() {
        this.f32658p.callback(Boolean.TRUE);
    }

    public static /* synthetic */ int b(rl rlVar, List list) {
        LogUtil.b(f32643k, "downloadIcons ... ");
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            cc ccVar = (cc) it.next();
            cc.a aVarG = ccVar.g();
            cc.a aVar = cc.a.PREPARING;
            if (aVarG != aVar) {
                String strA = ccVar.a(rlVar.f32644a);
                LogUtil.b(f32643k, "id[" + ccVar.a() + "]icon url : " + strA);
                BitmapDescriptor bitmapDescriptorB = ccVar.b(rlVar.f32644a);
                if (bitmapDescriptorB == null) {
                    if (hr.a(strA)) {
                        strA = ccVar.a(false);
                    }
                    byte[] bArrB = rlVar.f32653j.b((a) strA);
                    if (bArrB != null && bArrB.length > 0) {
                        rlVar.a(strA, bArrB, ccVar);
                    } else {
                        Set<cc> concurrentSkipListSet = rlVar.f32652i.get(strA);
                        if (concurrentSkipListSet == null) {
                            concurrentSkipListSet = new ConcurrentSkipListSet<>();
                            rlVar.f32652i.put(strA, concurrentSkipListSet);
                        }
                        concurrentSkipListSet.add(ccVar);
                        if (concurrentSkipListSet.size() == 1) {
                            i16++;
                            rlVar.f32656n.a(strA, rlVar.f32657o);
                        }
                        ccVar.a(aVar);
                    }
                } else {
                    Bitmap bitmap = bitmapDescriptorB.getBitmap(rlVar.f32646c.getMapContext().getContext());
                    if (bitmap == null || bitmap.isRecycled()) {
                        ccVar.a(aVar);
                    }
                }
            }
        }
        LogUtil.b(f32643k, "<= downloadIcons");
        return i16;
    }

    public class b extends lg<v.c, List<cc>> {
        public b() {
            super(9);
        }

        @Override // com.tencent.mapsdk.internal.lg
        public final /* synthetic */ void a(boolean z16, v.c cVar, List<cc> list, List<cc> list2) {
            v.c cVar2 = cVar;
            List<cc> list3 = list;
            List<cc> list4 = list2;
            super.a(z16, (boolean) cVar2, list3, list4);
            LogUtil.b(rl.f32643k, "LRU entryRemoved key:".concat(String.valueOf(cVar2)));
            if (((rk) rl.this.f32646c).f32624b == rk.a.f32639c) {
                List[] listArrA = hq.a((List) list3, (List) list4);
                if (listArrA[3].size() > 0) {
                    rl.a(rl.this.f32649f, (List<cc>) listArrA[3], cc.a.WILL_REMOVE);
                    if (rl.this.f32649f.isEmpty()) {
                        return;
                    }
                    LogUtil.b(rl.f32643k, "LRU entryRemoved notify callback to remove");
                    rl.this.b();
                }
            }
        }

        /* renamed from: a */
        private void a2(boolean z16, v.c cVar, List<cc> list, List<cc> list2) {
            super.a(z16, (boolean) cVar, list, list2);
            LogUtil.b(rl.f32643k, "LRU entryRemoved key:".concat(String.valueOf(cVar)));
            if (((rk) rl.this.f32646c).f32624b == rk.a.f32639c) {
                List[] listArrA = hq.a((List) list, (List) list2);
                if (listArrA[3].size() > 0) {
                    rl.a(rl.this.f32649f, (List<cc>) listArrA[3], cc.a.WILL_REMOVE);
                    if (rl.this.f32649f.isEmpty()) {
                        return;
                    }
                    LogUtil.b(rl.f32643k, "LRU entryRemoved notify callback to remove");
                    rl.this.b();
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.cg
    public final void a(CameraPosition cameraPosition, boolean z16, int i16, int i17) {
        LogUtil.b(f32643k, "loadCurrent... pos:" + cameraPosition + " isNight:" + z16 + " minLevel:" + i16 + " maxLevel:" + i17);
        boolean z17 = (this.f32644a == z16 && this.f32654l == i16 && this.f32655m == i17) ? false : true;
        this.f32644a = z16;
        this.f32654l = i16;
        this.f32655m = i17;
        VisibleRegion visibleRegion = ((bd) this.f32646c.getMapContext()).d().getMap().getProjection().getVisibleRegion();
        HashSet hashSet = new HashSet();
        hashSet.add(y.c(visibleRegion.farLeft));
        hashSet.add(y.c(visibleRegion.farRight));
        hashSet.add(y.c(visibleRegion.nearRight));
        hashSet.add(y.c(visibleRegion.nearLeft));
        ArrayList arrayList = new ArrayList(hashSet);
        ArrayList arrayList2 = new ArrayList(this.f32647d.d().keySet());
        List[] listArrA = hq.a((List) arrayList2, (List) arrayList);
        LogUtil.b(f32643k, "\u5f53\u524d\u74e6\u7247\u6570\u636e\uff1a".concat(String.valueOf(arrayList2)));
        if (listArrA[2].size() > 0) {
            for (v.c cVar : listArrA[2]) {
                LogUtil.b(f32643k, "\u65b0\u589e\u74e6\u7247[" + cVar + "]");
                if (cVar != null) {
                    LatLngBounds latLngBoundsBuild = LatLngBounds.builder().include(Arrays.asList(y.a(cVar))).build();
                    if (!latLngBoundsBuild.isEmptySpan()) {
                        ko.a((ko.g) new AnonymousClass3(latLngBoundsBuild.northeast.latitude + "," + latLngBoundsBuild.northeast.longitude + ";" + latLngBoundsBuild.southwest.latitude + "," + latLngBoundsBuild.southwest.longitude, this.f32654l + "," + this.f32655m, cVar)).a((ko.b.a) Boolean.FALSE, (ko.a<ko.b.a>) this.f32658p);
                    }
                }
            }
        } else {
            LogUtil.b(f32643k, "\u65e0\u65b0\u589e\u74e6\u7247\u6570\u636e:" + this.f32647d.b());
        }
        if (z17) {
            for (Map.Entry<v.c, List<cc>> entry : this.f32647d.d().entrySet()) {
                if (entry != null && entry.getValue() != null && !entry.getValue().isEmpty()) {
                    a(this.f32650g, entry.getValue(), cc.a.WILL_UPDATE);
                    LogUtil.b(f32643k, "\u66f4\u65b0\u74e6\u7247[" + entry.getKey() + "]\u7684\u6570\u636e\uff0c\u603b\u6570=" + entry.getValue().size() + " \u53ef\u66f4\u65b0\uff1a" + this.f32650g.size());
                }
            }
            b();
            return;
        }
        LogUtil.b(f32643k, "\u65e0\u66f4\u65b0\u74e6\u7247\u6570\u636e");
    }

    @Override // com.tencent.mapsdk.internal.cg
    public final List<cc> a(long j16, long j17, long j18) {
        return this.f32647d.b((b) new v.c(j16, j17, j18));
    }

    private void a(v.c cVar) {
        if (cVar == null) {
            return;
        }
        LatLngBounds latLngBoundsBuild = LatLngBounds.builder().include(Arrays.asList(y.a(cVar))).build();
        if (latLngBoundsBuild.isEmptySpan()) {
            return;
        }
        ko.a((ko.g) new AnonymousClass3(latLngBoundsBuild.northeast.latitude + "," + latLngBoundsBuild.northeast.longitude + ";" + latLngBoundsBuild.southwest.latitude + "," + latLngBoundsBuild.southwest.longitude, this.f32654l + "," + this.f32655m, cVar)).a((ko.b.a) Boolean.FALSE, (ko.a<ko.b.a>) this.f32658p);
    }

    private int a(List<cc> list) {
        LogUtil.b(f32643k, "downloadIcons ... ");
        int i16 = 0;
        for (cc ccVar : list) {
            cc.a aVarG = ccVar.g();
            cc.a aVar = cc.a.PREPARING;
            if (aVarG != aVar) {
                String strA = ccVar.a(this.f32644a);
                LogUtil.b(f32643k, "id[" + ccVar.a() + "]icon url : " + strA);
                BitmapDescriptor bitmapDescriptorB = ccVar.b(this.f32644a);
                if (bitmapDescriptorB == null) {
                    if (hr.a(strA)) {
                        strA = ccVar.a(false);
                    }
                    byte[] bArrB = this.f32653j.b((a) strA);
                    if (bArrB != null && bArrB.length > 0) {
                        a(strA, bArrB, ccVar);
                    } else {
                        Set<cc> concurrentSkipListSet = this.f32652i.get(strA);
                        if (concurrentSkipListSet == null) {
                            concurrentSkipListSet = new ConcurrentSkipListSet<>();
                            this.f32652i.put(strA, concurrentSkipListSet);
                        }
                        concurrentSkipListSet.add(ccVar);
                        if (concurrentSkipListSet.size() == 1) {
                            i16++;
                            this.f32656n.a(strA, this.f32657o);
                        }
                        ccVar.a(aVar);
                    }
                } else {
                    Bitmap bitmap = bitmapDescriptorB.getBitmap(this.f32646c.getMapContext().getContext());
                    if (bitmap == null || bitmap.isRecycled()) {
                        ccVar.a(aVar);
                    }
                }
            }
        }
        LogUtil.b(f32643k, "<= downloadIcons");
        return i16;
    }

    public static void a(Map<cc, Boolean> map, List<cc> list, cc.a aVar) {
        for (cc ccVar : hq.a((List) new ArrayList(map.keySet()), (List) list)[3]) {
            if (ccVar.a(aVar)) {
                map.put(ccVar, Boolean.TRUE);
            }
        }
    }

    public static /* synthetic */ boolean a(rl rlVar, List list) {
        LogUtil.b(f32643k, "mergeNewImages ... :".concat(String.valueOf(list)));
        List[] listArrA = hq.a((List) new ArrayList(rlVar.f32648e.keySet()), list);
        LogUtil.b(f32643k, "diff :" + listArrA[0]);
        LogUtil.b(f32643k, "same :" + listArrA[1]);
        LogUtil.b(f32643k, "insert :" + listArrA[2]);
        LogUtil.b(f32643k, "merge :" + listArrA[3]);
        Iterator it = listArrA[3].iterator();
        while (it.hasNext()) {
            rlVar.f32648e.put((cc) it.next(), Boolean.TRUE);
        }
        if (listArrA[1].size() > 0) {
            a(rlVar.f32650g, (List<cc>) listArrA[1], cc.a.WILL_UPDATE);
        }
        if (listArrA[2].size() > 0) {
            a(rlVar.f32651h, (List<cc>) listArrA[2], cc.a.WILL_ADD);
        }
        return listArrA[1].size() > 0 || listArrA[2].size() > 0;
    }
}
