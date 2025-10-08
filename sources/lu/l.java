package lu;

import com.tencent.mm.feature.brandecs.flutter.FlutterBrsFinderLivePlayerPlugin;
import com.tencent.pigeon.biz_base.FinderLivePlayInfo;
import xh0.w;

/* loaded from: classes12.dex */
public final class l implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ FlutterBrsFinderLivePlayerPlugin f300542a;

    /* renamed from: b */
    public final /* synthetic */ long f300543b;

    /* renamed from: c */
    public final /* synthetic */ FinderLivePlayInfo f300544c;

    /* renamed from: d */
    public final /* synthetic */ w f300545d;

    public l(FlutterBrsFinderLivePlayerPlugin flutterBrsFinderLivePlayerPlugin, long j16, FinderLivePlayInfo finderLivePlayInfo, w wVar) {
        this.f300542a = flutterBrsFinderLivePlayerPlugin;
        this.f300543b = j16;
        this.f300544c = finderLivePlayInfo;
        this.f300545d = wVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0044  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r9) {
        /*
            r8 = this;
            com.tencent.mm.modelbase.f r9 = (com.tencent.mm.modelbase.f) r9
            com.tencent.mm.protobuf.f r0 = r9.f66523d
            wq4.wz0 r0 = (wq4.wz0) r0
            r1 = 2
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r1)
            com.tencent.mm.protocal.protobuf.FinderObject r0 = (com.tencent.mm.protocal.protobuf.FinderObject) r0
            int r2 = r9.f66520a
            if (r2 != 0) goto Lc3
            int r2 = r9.f66521b
            if (r2 != 0) goto Lc3
            if (r0 == 0) goto Lc3
            wq4.jp1 r2 = r0.getLiveInfo()
            if (r2 == 0) goto Lc3
            com.tencent.mm.feature.brandecs.flutter.FlutterBrsFinderLivePlayerPlugin r2 = r8.f300542a
            java.util.Map r3 = r2.f62116n
            long r4 = r8.f300543b
            java.lang.Long r6 = java.lang.Long.valueOf(r4)
            java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3
            boolean r3 = r3.containsKey(r6)
            java.util.Map r6 = r2.f62116n
            if (r3 == 0) goto L44
            java.lang.Long r3 = java.lang.Long.valueOf(r4)
            r7 = r6
            java.util.concurrent.ConcurrentHashMap r7 = (java.util.concurrent.ConcurrentHashMap) r7
            java.lang.Object r3 = r7.get(r3)
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.o.b(r3, r7)
            if (r3 != 0) goto Lc3
        L44:
            java.util.Set r3 = r2.f62117o
            java.lang.Long r7 = java.lang.Long.valueOf(r4)
            java.util.HashSet r3 = (java.util.HashSet) r3
            boolean r7 = r3.contains(r7)
            if (r7 != 0) goto L68
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "try start play after stop or destroy has been called, playerId: "
            r9.<init>(r0)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            r0 = 0
            java.lang.String r1 = r2.f62109d
            com.tencent.mm.sdk.platformtools.m2.s(r1, r9, r0)
            goto Lc3
        L68:
            java.lang.Long r7 = java.lang.Long.valueOf(r4)
            r3.remove(r7)
            com.tencent.mm.protobuf.f r9 = r9.f66523d
            wq4.wz0 r9 = (wq4.wz0) r9
            com.tencent.mm.protobuf.f r9 = r9.getCustom(r1)
            com.tencent.mm.protocal.protobuf.FinderObject r9 = (com.tencent.mm.protocal.protobuf.FinderObject) r9
            if (r9 == 0) goto La2
            wq4.jp1 r9 = r9.getLiveInfo()
            if (r9 == 0) goto La2
            wq4.b02 r1 = new wq4.b02
            r1.<init>()
            gf5.md0 r2 = r2.f62119q
            java.lang.String r2 = r2.toString()
            r3 = 0
            r1.set(r3, r2)
            xh0.w r2 = r8.f300545d
            xh0.t r2 = (xh0.t) r2
            r2.N(r9, r1)
            java.lang.Long r9 = java.lang.Long.valueOf(r4)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.util.concurrent.ConcurrentHashMap r6 = (java.util.concurrent.ConcurrentHashMap) r6
            r6.put(r9, r1)
        La2:
            com.tencent.pigeon.biz_base.FinderLivePlayInfo r9 = r8.f300544c
            java.lang.String r9 = r9.getFinder_export_id()
            java.lang.String r1 = ""
            if (r9 != 0) goto Lad
            r9 = r1
        Lad:
            boolean r1 = kotlin.jvm.internal.o.b(r9, r1)
            if (r1 != 0) goto Lc3
            java.lang.Class<av.r> r1 = av.r.class
            bv4.m r1 = bv4.n0.c(r1)
            av.r r1 = (av.r) r1
            r1.getClass()
            java.util.concurrent.ConcurrentHashMap r1 = r1.f9472d
            r1.put(r9, r0)
        Lc3:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: lu.l.call(java.lang.Object):java.lang.Object");
    }
}
