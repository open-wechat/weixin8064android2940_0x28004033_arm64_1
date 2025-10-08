package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public class w7 implements h1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f154992a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f154993b = new ConcurrentHashMap();

    public static /* synthetic */ ConcurrentHashMap a() {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
        ConcurrentHashMap concurrentHashMap = f154992a;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
        return concurrentHashMap;
    }

    public static v7 b(String str) {
        v7 v7Var;
        SnsMethodCalculate.markStartTimeMs("getMediaToInfo", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
        WeakReference weakReference = (WeakReference) f154993b.get(str);
        if (weakReference == null || (v7Var = (v7) weakReference.get()) == null) {
            SnsMethodCalculate.markEndTimeMs("getMediaToInfo", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
            return null;
        }
        SnsMethodCalculate.markEndTimeMs("getMediaToInfo", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
        return v7Var;
    }

    public static void e(String str, int i16) {
        v7 v7Var;
        HashMap map;
        u7 u7Var;
        SnsMethodCalculate.markStartTimeMs("recordEndLoadSmallPic", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
        boolean z16 = yy0.o1.f440449a;
        WeakReference weakReference = (WeakReference) f154993b.get(str);
        if (weakReference == null || (v7Var = (v7) weakReference.get()) == null) {
            SnsMethodCalculate.markEndTimeMs("recordEndLoadSmallPic", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
            return;
        }
        if (v7Var.f154964b == -1 && (map = v7Var.f154972j) != null && map.containsKey(str) && (u7Var = (u7) map.get(str)) != null && u7Var.f154948a == -1) {
            u7Var.f154948a = 1L;
            u7Var.f154951d = i16;
            v7Var.f154967e++;
        }
        SnsMethodCalculate.markEndTimeMs("recordEndLoadSmallPic", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
    }

    public static void f(String str) {
        SnsMethodCalculate.markStartTimeMs("recordStartLoadSmallPic", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
        boolean z16 = yy0.o1.f440449a;
        v7 v7VarB = b(str);
        if (v7VarB != null) {
            v7VarB.f154971i = true;
        }
        SnsMethodCalculate.markEndTimeMs("recordStartLoadSmallPic", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
    }

    public void c(int i16, String str, TimeLineObject timeLineObject) {
        r50 r50Var;
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("onItemAdd", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
        ConcurrentHashMap concurrentHashMap = f154992a;
        if (!concurrentHashMap.containsKey(str)) {
            boolean z16 = yy0.o1.f440449a;
            if (timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null || !SnsInfo.isPhotoType(r50Var.f408747e) || (linkedList = timeLineObject.ContentObj.f408750h) == null || linkedList.size() <= 0) {
                boolean z17 = yy0.o1.f440449a;
            } else {
                v7 v7Var = new v7(this);
                v7Var.f154966d = timeLineObject.ContentObj.f408750h.size();
                v7Var.f154967e = 0;
                v7Var.f154968f = pw3.x0.E0(timeLineObject.Id);
                v7Var.f154972j = new HashMap();
                Iterator it = timeLineObject.ContentObj.f408750h.iterator();
                while (it.hasNext()) {
                    q84 q84Var = (q84) it.next();
                    u7 u7Var = new u7(this);
                    String str2 = q84Var.f408099d;
                    u7Var.f154949b = q84Var.f408109p;
                    u7Var.f154950c = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var);
                    v7Var.f154970h.add(q84Var.f408099d);
                    v7Var.f154972j.put(q84Var.f408099d, u7Var);
                    f154993b.put(q84Var.f408099d, new WeakReference(v7Var));
                }
                v7Var.f154963a = System.currentTimeMillis();
                concurrentHashMap.put(str, v7Var);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onItemAdd", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
    }

    public void d(int i16, String str, TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("onItemRemove", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
        ConcurrentHashMap concurrentHashMap = f154992a;
        if (concurrentHashMap.containsKey(str)) {
            boolean z16 = yy0.o1.f440449a;
            v7 v7Var = (v7) concurrentHashMap.get(str);
            if (v7Var != null && v7Var.f154963a != -1 && v7Var.f154964b == -1) {
                v7Var.f154965c = System.currentTimeMillis() - v7Var.f154963a;
                if (v7Var.f154967e == v7Var.f154966d) {
                    v7Var.f154964b = 1L;
                } else {
                    v7Var.f154964b = 2L;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onItemRemove", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
    }
}
