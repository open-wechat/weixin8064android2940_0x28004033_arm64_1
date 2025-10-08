package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes6.dex */
public class n0 extends k3 {

    /* renamed from: a, reason: collision with root package name */
    public final bs.w f179083a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f179084b;

    /* renamed from: c, reason: collision with root package name */
    public final p3 f179085c = new p3();

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public n0(android.os.Bundle r6) {
        /*
            r5 = this;
            r5.<init>()
            com.tencent.mm.pluginsdk.model.p3 r0 = new com.tencent.mm.pluginsdk.model.p3
            r0.<init>()
            r5.f179085c = r0
            r0 = 0
            java.lang.String r1 = "key_target_intent"
            bs.w r2 = bs.w.TencentMap
            if (r6 == 0) goto L49
            android.os.Parcelable r3 = r6.getParcelable(r1)
            if (r3 != 0) goto L18
            goto L49
        L18:
            java.lang.String r3 = "key_map_app"
            r4 = 0
            int r3 = r6.getInt(r3, r4)
            if (r3 == 0) goto L3a
            r4 = 1
            if (r3 == r4) goto L37
            r4 = 2
            if (r3 == r4) goto L34
            r4 = 3
            if (r3 == r4) goto L31
            r4 = 4
            if (r3 == r4) goto L2e
            goto L3a
        L2e:
            bs.w r3 = bs.w.AutonaviMap
            goto L3b
        L31:
            bs.w r3 = bs.w.BaiduMap
            goto L3b
        L34:
            bs.w r3 = bs.w.SogouMap
            goto L3b
        L37:
            bs.w r3 = bs.w.GoogleMap
            goto L3b
        L3a:
            r3 = r2
        L3b:
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.pm.ResolveInfo r4 = j(r4, r3, r0)
            if (r4 != 0) goto L46
            r5.f179083a = r2
            goto L4b
        L46:
            r5.f179083a = r3
            goto L4b
        L49:
            r5.f179083a = r2
        L4b:
            bs.w r3 = r5.f179083a
            if (r3 != r2) goto L52
            r5.f179084b = r0
            goto L5a
        L52:
            android.os.Parcelable r6 = r6.getParcelable(r1)
            android.content.Intent r6 = (android.content.Intent) r6
            r5.f179084b = r6
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.n0.<init>(android.os.Bundle):void");
    }

    public static ResolveInfo j(Context context, bs.w wVar, Intent intent) {
        if (intent == null) {
            intent = new Intent("android.intent.action.VIEW", Uri.parse(String.format("geo:%f,%f", Float.valueOf(0.0f), Float.valueOf(0.0f))));
        }
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (x8.L0(listQueryIntentActivities)) {
            return null;
        }
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            if (resolveInfo != null && resolveInfo.activityInfo != null && wVar.h().equals(resolveInfo.activityInfo.packageName)) {
                return resolveInfo;
            }
        }
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String a(Context context, ResolveInfo resolveInfo) {
        return this.f179085c.a(context, resolveInfo);
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public bs.u b() {
        bs.w wVar = bs.w.TencentMap;
        bs.w wVar2 = this.f179083a;
        if (wVar2 == wVar) {
            return this.f179085c.b();
        }
        bs.u uVar = new bs.u();
        uVar.f17570d = -1;
        uVar.f17567a = -1;
        ResolveInfo resolveInfoJ = j(com.tencent.mm.sdk.platformtools.a3.f181960a, wVar2, this.f179084b);
        if (resolveInfoJ != null) {
            uVar.f17571e = a(com.tencent.mm.sdk.platformtools.a3.f181960a, resolveInfoJ);
        }
        return uVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String c() {
        if (this.f179083a != bs.w.TencentMap) {
            return null;
        }
        this.f179085c.getClass();
        return "TencentMap.apk";
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String d() {
        if (this.f179083a != bs.w.TencentMap) {
            return null;
        }
        this.f179085c.getClass();
        return "http://softroute.map.qq.com/downloadfile?cid=00008&referer=wx_client";
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String e() {
        return "com.tencent.map";
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String f() {
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public boolean g(Context context) {
        bs.w wVar = bs.w.TencentMap;
        bs.w wVar2 = this.f179083a;
        return wVar2 == wVar ? this.f179085c.g(context) : j(context, wVar2, this.f179084b) != null;
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public boolean h(String str) {
        return this.f179083a.h().equals(str);
    }
}
