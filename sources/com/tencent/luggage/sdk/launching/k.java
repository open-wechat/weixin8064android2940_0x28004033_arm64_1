package com.tencent.luggage.sdk.launching;

import android.os.Parcel;

/* loaded from: classes8.dex */
public abstract class k {
    public static final h a(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        OnWXAppResultEventBinder onWXAppResultEventBinder = (OnWXAppResultEventBinder) parcel.readParcelable(OnWXAppResultEventBinder.class.getClassLoader());
        if (onWXAppResultEventBinder == null) {
            return null;
        }
        return new f(onWXAppResultEventBinder.f29110d, onWXAppResultEventBinder.f29111e);
    }

    public static final void b(h hVar) {
        f fVar = hVar instanceof f ? (f) hVar : null;
        if (fVar == null || fVar.f29131g.getAndSet(true)) {
            return;
        }
        fVar.b(new OnWXAppResultXPCMessage(fVar.f29129e, 2, null, null, null, 24, null));
    }

    public static final void c(h hVar, Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        d(hVar, parcel, 0, 4, null);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: com.tencent.luggage.sdk.launching.OnWXAppResultXPCLeakFreeWrapper$writeToParcel$eventListener$1.<init>(int, com.tencent.luggage.sdk.launching.h, com.tencent.mm.app.b0):void, class status: GENERATED_AND_UNLOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    public static void d(com.tencent.luggage.sdk.launching.h r2, android.os.Parcel r3, int r4, int r5, java.lang.Object r6) {
        /*
            r5 = r5 & 4
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            java.lang.String r5 = "parcel"
            kotlin.jvm.internal.o.g(r3, r5)
            if (r2 != 0) goto Le
            r2 = 0
            goto L55
        Le:
            boolean r5 = r2 instanceof com.tencent.luggage.sdk.launching.f
            if (r5 == 0) goto L1f
            com.tencent.luggage.sdk.launching.OnWXAppResultEventBinder r5 = new com.tencent.luggage.sdk.launching.OnWXAppResultEventBinder
            com.tencent.luggage.sdk.launching.f r2 = (com.tencent.luggage.sdk.launching.f) r2
            java.lang.String r6 = r2.f29130f
            int r2 = r2.f29129e
            r5.<init>(r2, r6)
            r2 = r5
            goto L55
        L1f:
            int r5 = r2.hashCode()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            int r5 = java.util.Objects.hash(r5)
            com.tencent.mm.app.b0 r6 = com.tencent.mm.app.b0.f50648d
            com.tencent.luggage.sdk.launching.OnWXAppResultXPCLeakFreeWrapper$writeToParcel$eventListener$1 r0 = new com.tencent.luggage.sdk.launching.OnWXAppResultXPCLeakFreeWrapper$writeToParcel$eventListener$1
            r0.<init>(r6)
            r0.alive()
            com.tencent.luggage.sdk.launching.OnWXAppResultEventBinder r6 = new com.tencent.luggage.sdk.launching.OnWXAppResultEventBinder
            java.lang.String r1 = com.tencent.mm.app.z.f51272c
            r6.<init>(r5, r1)
            com.tencent.luggage.sdk.launching.j r5 = new com.tencent.luggage.sdk.launching.j
            r5.<init>(r0)
            java.util.Queue r2 = r2.f29133d
            java.util.concurrent.ConcurrentLinkedQueue r2 = (java.util.concurrent.ConcurrentLinkedQueue) r2
            r2.offer(r5)
            r2 = r6
        L55:
            r3.writeParcelable(r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.luggage.sdk.launching.k.d(com.tencent.luggage.sdk.launching.h, android.os.Parcel, int, int, java.lang.Object):void");
    }
}
