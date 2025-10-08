package com.tencent.mm.plugin.sns.ui.monitor;

import android.os.Looper;
import b04.a;
import com.tencent.mm.sdk.platformtools.m2;
import i04.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.n0;
import rd5.t0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007J\b\u0010\b\u001a\u00020\u0005H\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\f\u0010\rR0\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000ej\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f`\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/monitor/SnsMethodCalculate;", "", "", "methodName", "className", "Loh5/f0;", "markStartTimeMs", "markEndTimeMs", "frameClear", "TAG", "Ljava/lang/String;", "", "LIMIT", "I", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "methodStartTimeMap", "Ljava/util/HashMap;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SnsMethodCalculate {
    private static final int LIMIT = 5000;
    private static final String TAG = "MicroMsg.SnsMethodCalculate";
    public static final SnsMethodCalculate INSTANCE = new SnsMethodCalculate();
    private static final HashMap<String, Long> methodStartTimeMap = new HashMap<>();

    private SnsMethodCalculate() {
    }

    public static final void frameClear() {
        methodStartTimeMap.clear();
    }

    public static final void markEndTimeMs(String methodName, String className) {
        o.g(methodName, "methodName");
        o.g(className, "className");
        if (a.f10578b && o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            HashMap<String, Long> map = methodStartTimeMap;
            Long lRemove = map.remove(methodName + '#' + className);
            if (lRemove == null) {
                return;
            }
            long jLongValue = lRemove.longValue();
            ArrayList arrayList = new ArrayList();
            Set<String> setKeySet = map.keySet();
            o.f(setKeySet, "<get-keys>(...)");
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            if (!(!setKeySet.isEmpty()) || jCurrentTimeMillis <= 1) {
                return;
            }
            arrayList.addAll(setKeySet);
            String strE0 = n0.e0(arrayList, "->", null, null, 0, null, null, 62, null);
            m2.j(TAG, strE0 + " name:" + methodName + '#' + className + " cost:" + jCurrentTimeMillis, null);
            ((t0) t0.f344539d).g(new e(className, methodName, jCurrentTimeMillis, strE0));
        }
    }

    public static final void markStartTimeMs(String methodName, String className) {
        o.g(methodName, "methodName");
        o.g(className, "className");
        if (a.f10578b && o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            HashMap<String, Long> map = methodStartTimeMap;
            if (map.size() > 5000) {
                return;
            }
            map.put(methodName + '#' + className, Long.valueOf(System.currentTimeMillis()));
        }
    }
}
