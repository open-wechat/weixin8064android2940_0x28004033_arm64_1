package com.tencent.plugin.finder.detector.api.detect;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.x;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveErrorReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import oh5.f0;
import sb5.f;
import ub5.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/plugin/finder/detector/api/detect/BaseEventDetector;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/x;", "<init>", "()V", "plugin-finder-detector_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public abstract class BaseEventDetector<T> implements x {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f201843d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final String f201844e = "Detector_" + hashCode() + '_' + g();

    /* JADX WARN: Removed duplicated region for block: B:33:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object b(com.tencent.plugin.finder.detector.api.detect.BaseEventDetector r13, ub5.a r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.plugin.finder.detector.api.detect.BaseEventDetector.b(com.tencent.plugin.finder.detector.api.detect.BaseEventDetector, ub5.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void a(FinderLiveErrorReportStruct struct, f event, a detectParams) {
        o.g(struct, "struct");
        o.g(event, "event");
        o.g(detectParams, "detectParams");
    }

    public final Map c(Map map, Map map2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (map2.containsKey(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public final void d(f event) {
        o.g(event, "event");
        ConcurrentHashMap concurrentHashMap = this.f201843d;
        concurrentHashMap.remove(event.b());
        m2.j(this.f201844e, "eventEnd getEventKey " + event.b() + " size: " + concurrentHashMap.size(), null);
    }

    public final void e(f event) {
        o.g(event, "event");
        ConcurrentHashMap concurrentHashMap = this.f201843d;
        concurrentHashMap.put(event.b(), event);
        m2.j(this.f201844e, "eventStart getEventKey " + event.b() + " size: " + concurrentHashMap.size() + " extra: " + event.f354651c + ' ', null);
    }

    public final Activity f(View view) {
        if (view == null) {
            return null;
        }
        if (!(view.getContext() instanceof Activity)) {
            ViewParent parent = view.getParent();
            return f(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        Context context = view.getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        return (Activity) context;
    }

    public abstract String g();

    public abstract long h();

    public abstract Map i(String str);

    public abstract int j();

    public abstract String k(f fVar, a aVar);

    public abstract void l(f fVar);

    public abstract boolean m();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n(java.util.Map r7, ub5.a r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof tb5.b
            if (r0 == 0) goto L13
            r0 = r9
            tb5.b r0 = (tb5.b) r0
            int r1 = r0.f363388h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f363388h = r1
            goto L18
        L13:
            tb5.b r0 = new tb5.b
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f363386f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f363388h
            r3 = 1
            oh5.f0 r4 = oh5.f0.f319900a
            r5 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.f363385e
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r8 = r0.f363384d
            com.tencent.plugin.finder.detector.api.detect.BaseEventDetector r8 = (com.tencent.plugin.finder.detector.api.detect.BaseEventDetector) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L64
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = r7.isEmpty()
            if (r9 == 0) goto L4b
            java.lang.String r7 = r6.f201844e
            java.lang.String r8 = "leakReport data size = 0 , return"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r5)
            return r4
        L4b:
            r0.f363384d = r6
            r0.f363385e = r7
            r0.f363388h = r3
            kotlinx.coroutines.o0 r9 = kotlinx.coroutines.p1.f293216c
            tb5.c r2 = new tb5.c
            r2.<init>(r7, r6, r8, r5)
            java.lang.Object r8 = kotlinx.coroutines.l.g(r9, r2, r0)
            if (r8 != r1) goto L5f
            goto L60
        L5f:
            r8 = r4
        L60:
            if (r8 != r1) goto L63
            return r1
        L63:
            r8 = r6
        L64:
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L6c:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto Lb6
            java.lang.Object r9 = r7.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.util.concurrent.ConcurrentHashMap r0 = r8.f201843d
            java.lang.Object r1 = r9.getKey()
            r0.remove(r1)
            boolean r0 = r8.m()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "leakReport isNeedAutoRecover: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r2 = " \n data = "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r2 = " dataEventMap: "
            r1.append(r2)
            java.util.concurrent.ConcurrentHashMap r2 = r8.f201843d
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = r8.f201844e
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r5)
            if (r0 == 0) goto L6c
            java.lang.Object r9 = r9.getValue()
            sb5.f r9 = (sb5.f) r9
            r8.l(r9)
            goto L6c
        Lb6:
            java.lang.String r7 = r8.f201844e
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "leakReport after dataEventMap: "
            r9.<init>(r0)
            java.util.concurrent.ConcurrentHashMap r8 = r8.f201843d
            int r8 = r8.size()
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.plugin.finder.detector.api.detect.BaseEventDetector.n(java.util.Map, ub5.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void o(Map leaks) {
        o.g(leaks, "leaks");
    }

    public final String p(Map map) {
        StringBuilder sb6 = new StringBuilder("{ ");
        int i16 = 0;
        for (Map.Entry entry : map.entrySet()) {
            if (i16 != 0) {
                sb6.append(" ; ");
            }
            i16++;
            sb6.append("eventName: " + ((f) entry.getValue()).b());
        }
        sb6.append(" }");
        String string = sb6.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public Object q(a aVar, Map.Entry entry, FinderLiveErrorReportStruct finderLiveErrorReportStruct, Continuation continuation) {
        return f0.f319900a;
    }
}
