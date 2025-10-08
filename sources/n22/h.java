package n22;

import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f308283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(WeakReference weakReference) {
        super(2);
        this.f308283d = weakReference;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
        /*
            r3 = this;
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "doRequestPoiStream: onSucceed latitude="
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r1 = ", longitude="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.FinderFlutterPOIActivity"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            java.lang.ref.WeakReference r0 = r3.f308283d
            java.lang.Object r0 = r0.get()
            com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity r0 = (com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity) r0
            if (r0 != 0) goto L33
            goto L84
        L33:
            di5.p r1 = r0.f96069J
            if (r1 == 0) goto L45
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            java.lang.Object r4 = r1.invoke(r4, r5)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
        L45:
            n22.l0 r4 = r0.f96077s
            r5 = 0
            if (r4 == 0) goto L82
            java.util.Map r4 = r4.f308311p
            boolean r1 = r4.isEmpty()
            r2 = 1
            if (r1 == 0) goto L54
            goto L7d
        L54:
            java.util.LinkedHashMap r4 = (java.util.LinkedHashMap) r4
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L5e:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L7d
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader r1 = (com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader) r1
            com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r1 = r1.getDataList()
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r2
            if (r1 == 0) goto L5e
            r4 = r2
            goto L7e
        L7d:
            r4 = r5
        L7e:
            r4 = r4 ^ r2
            if (r4 != r2) goto L82
            r5 = r2
        L82:
            r0.T = r5
        L84:
            oh5.f0 r4 = oh5.f0.f319900a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: n22.h.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
