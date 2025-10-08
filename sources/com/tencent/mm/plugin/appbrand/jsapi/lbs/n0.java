package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.plugin.appbrand.t8;
import tw4.o4;

/* loaded from: classes6.dex */
public class n0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f76650d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f76651e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f76652f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f76653g;

    public n0(r0 r0Var, t8 t8Var, double d16, double d17) {
        this.f76653g = r0Var;
        this.f76650d = t8Var;
        this.f76651e = d16;
        this.f76652f = d17;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a9  */
    @Override // tw4.o4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreateMMMenu(tw4.g4 r10) {
        /*
            r9 = this;
            com.tencent.mm.plugin.appbrand.t8 r0 = r9.f76650d
            android.app.Activity r0 = r0.p0()
            com.tencent.mm.plugin.appbrand.jsapi.lbs.r0 r1 = r9.f76653g
            r1.getClass()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r3 = "com.tencent.map"
            r2.add(r3)
            java.lang.String r4 = "com.google.android.apps.maps"
            r2.add(r4)
            java.lang.String r4 = "com.baidu.BaiduMap"
            r2.add(r4)
            java.lang.String r4 = "com.autonavi.minimap"
            r2.add(r4)
            java.lang.String r4 = "com.sogou.map.android.maps"
            r2.add(r4)
            double r4 = r9.f76651e
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            double r5 = r9.f76652f
            java.lang.Double r5 = java.lang.Double.valueOf(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            java.lang.String r5 = "geo:%f,%f"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            android.net.Uri r4 = android.net.Uri.parse(r4)
            android.content.Intent r5 = new android.content.Intent
            java.lang.String r6 = "android.intent.action.VIEW"
            r5.<init>(r6, r4)
            android.content.pm.PackageManager r4 = r0.getPackageManager()
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r7 = 65536(0x10000, float:9.1835E-41)
            java.util.List r4 = r4.queryIntentActivities(r5, r7)
            java.util.Iterator r4 = r4.iterator()
        L5d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L87
            java.lang.Object r5 = r4.next()
            android.content.pm.ResolveInfo r5 = (android.content.pm.ResolveInfo) r5
            android.content.pm.ActivityInfo r7 = r5.activityInfo
            java.lang.String r7 = r7.packageName
            boolean r7 = r2.contains(r7)
            if (r7 == 0) goto L5d
            android.content.pm.ActivityInfo r5 = r5.activityInfo
            java.lang.String r7 = r5.packageName
            android.content.pm.PackageManager r8 = r0.getPackageManager()
            java.lang.CharSequence r5 = r5.loadLabel(r8)
            java.lang.String r5 = r5.toString()
            r6.put(r7, r5)
            goto L5d
        L87:
            r1.f76665h = r6
            boolean r0 = com.tencent.mm.sdk.platformtools.a0.c()
            r2 = 1
            r0 = r0 ^ r2
            if (r0 != 0) goto La9
            java.util.Map r4 = r1.f76665h
            boolean r4 = r4.containsKey(r3)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "MicroMsg.JsApiOpenMapApp"
            java.lang.String r7 = "install tencent map: %s."
            com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r5)
            if (r4 == 0) goto La9
            goto Laa
        La9:
            r2 = r0
        Laa:
            r0 = 0
            if (r2 == 0) goto Lb4
            r2 = 2
            r4 = 2131778028(0x7f1059ec, float:1.9187573E38)
            r10.b(r2, r4, r0)
        Lb4:
            java.util.Map r1 = r1.f76665h
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r2 = 3
        Lbf:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Le3
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = r5.equals(r3)
            if (r5 != 0) goto Le0
            java.lang.Object r4 = r4.getValue()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10.g(r2, r4, r0)
        Le0:
            int r2 = r2 + 1
            goto Lbf
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.lbs.n0.onCreateMMMenu(tw4.g4):void");
    }
}
