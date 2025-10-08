package com.tencent.mm.plugin.sns.model;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes4.dex */
public class w5 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f154985a;

    /* renamed from: b, reason: collision with root package name */
    public final int f154986b;

    /* renamed from: c, reason: collision with root package name */
    public final u5 f154987c;

    public w5(int i16, u5 u5Var) {
        this.f154985a = null;
        this.f154987c = null;
        this.f154986b = i16;
        this.f154985a = new HashMap();
        this.f154987c = u5Var;
    }

    public void a() {
        String str;
        Iterator it;
        boolean z16;
        boolean z17;
        Bitmap bitmap;
        ConcurrentHashMap concurrentHashMap;
        w5 w5Var = this;
        String str2 = "tryToRecycle";
        SnsMethodCalculate.markStartTimeMs("tryToRecycle", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
        HashMap map = (HashMap) w5Var.f154985a;
        int size = map.size();
        int i16 = w5Var.f154986b;
        if (size > i16) {
            ArrayList arrayList = new ArrayList(map.entrySet());
            Collections.sort(arrayList, new t5(w5Var));
            int size2 = map.size() - i16;
            if (size2 <= 0) {
                SnsMethodCalculate.markEndTimeMs("tryToRecycle", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
                return;
            }
            Iterator it5 = arrayList.iterator();
            int i17 = size2;
            while (it5.hasNext()) {
                Map.Entry entry = (Map.Entry) it5.next();
                Object key = entry.getKey();
                SnsMethodCalculate.markStartTimeMs("remove", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
                r1 r1Var = (r1) w5Var.f154987c;
                r1Var.getClass();
                SnsMethodCalculate.markStartTimeMs("removeObj", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$3");
                String str3 = (String) key;
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                i1 i1Var = r1Var.f154865a;
                i1Var.getClass();
                SnsMethodCalculate.markStartTimeMs("checkRecycle", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                CopyOnWriteArraySet copyOnWriteArraySet = i1Var.f154491i;
                if (copyOnWriteArraySet == null || copyOnWriteArraySet.size() == 0) {
                    it = it5;
                    SnsMethodCalculate.markEndTimeMs("checkRecycle", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                } else {
                    ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) i1Var.f154487e;
                    Iterator it6 = concurrentHashMap2.keySet().iterator();
                    while (it6.hasNext()) {
                        int iIntValue = ((Integer) it6.next()).intValue();
                        Iterator it7 = it5;
                        if (((WeakReference) concurrentHashMap2.get(Integer.valueOf(iIntValue))).get() == null) {
                            Iterator it8 = copyOnWriteArraySet.iterator();
                            while (it8.hasNext()) {
                                Iterator it9 = it8;
                                b2 b2Var = (b2) it8.next();
                                concurrentHashMap = concurrentHashMap2;
                                if (b2Var.f154277b == iIntValue) {
                                    copyOnWriteArraySet.remove(b2Var);
                                    break;
                                } else {
                                    concurrentHashMap2 = concurrentHashMap;
                                    it8 = it9;
                                }
                            }
                            concurrentHashMap = concurrentHashMap2;
                        } else {
                            concurrentHashMap = concurrentHashMap2;
                        }
                        it5 = it7;
                        concurrentHashMap2 = concurrentHashMap;
                    }
                    it = it5;
                    Iterator it10 = copyOnWriteArraySet.iterator();
                    while (it10.hasNext()) {
                        b2 b2Var2 = (b2) it10.next();
                        if (str3 != null) {
                            b2Var2.getClass();
                            Iterator it11 = it10;
                            SnsMethodCalculate.markStartTimeMs("getId", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
                            SnsMethodCalculate.markEndTimeMs("getId", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$MMPair");
                            if (str3.equals(b2Var2.f154276a)) {
                                SnsMethodCalculate.markEndTimeMs("checkRecycle", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                                z16 = false;
                                break;
                            }
                            it10 = it11;
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("checkRecycle", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                }
                z16 = true;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                if (z16) {
                    Map map2 = i1.a(i1Var).f154985a;
                    SnsMethodCalculate.markStartTimeMs("forceRemove", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
                    try {
                        Object obj = ((v5) ((HashMap) map2).get(str3)).f154960a;
                        if (obj instanceof Bitmap) {
                            bitmap = (Bitmap) obj;
                        } else {
                            WeakReference weakReference = (WeakReference) ((v5) ((HashMap) map2).get(str3)).f154960a;
                            bitmap = weakReference != null ? (Bitmap) weakReference.get() : null;
                        }
                        if (bitmap != null && !bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        str = str2;
                    } catch (Exception e16) {
                        str = str2;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsLRUMap", e16, "", new Object[0]);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsLRUMap", "can not recycled forceRemove ", null);
                    }
                    HashMap map3 = (HashMap) map2;
                    map3.size();
                    map3.remove(str3);
                    map3.size();
                    SnsMethodCalculate.markEndTimeMs("forceRemove", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
                    StringBuilder sb6 = new StringBuilder("keys ");
                    sb6.append(str3);
                    sb6.append(" deRef ok  Big:size:");
                    w5 w5VarA = i1.a(i1Var);
                    w5VarA.getClass();
                    SnsMethodCalculate.markStartTimeMs("getSize", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
                    int size3 = ((HashMap) w5VarA.f154985a).size();
                    SnsMethodCalculate.markEndTimeMs("getSize", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
                    sb6.append(size3);
                    sb6.append(" listPaitSize:");
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    sb6.append(copyOnWriteArraySet.size());
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", sb6.toString(), null);
                    SnsMethodCalculate.markEndTimeMs("removeObj", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$3");
                    z17 = true;
                } else {
                    str = str2;
                    z17 = false;
                    SnsMethodCalculate.markEndTimeMs("removeObj", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$3");
                }
                SnsMethodCalculate.markEndTimeMs("remove", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
                if (z17) {
                    Objects.toString(entry.getKey());
                    i17--;
                }
                if (i17 <= 0) {
                    break;
                }
                w5Var = this;
                str2 = str;
                it5 = it;
            }
            str = str2;
        } else {
            str = str2;
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.model.SnsLRUMap");
    }

    public void b(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
        Map map = this.f154985a;
        if (((v5) ((HashMap) map).get(obj)) == null) {
            SnsMethodCalculate.markStartTimeMs("insert", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
            ((HashMap) map).put(obj, new v5(this, obj2));
            a();
            SnsMethodCalculate.markEndTimeMs("insert", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
        } else {
            ((v5) ((HashMap) map).get(obj)).a();
            ((v5) ((HashMap) map).get(obj)).f154960a = obj2;
        }
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.model.SnsLRUMap");
    }
}
