package rk4;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f346799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f346800e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f346801f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f346802g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f346803h;

    public f(WeakReference weakReference, String str, g gVar, String str2, String str3) {
        this.f346799d = weakReference;
        this.f346800e = str;
        this.f346801f = gVar;
        this.f346802g = str2;
        this.f346803h = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r11 = this;
            java.lang.ref.WeakReference r0 = r11.f346799d
            java.lang.Object r0 = r0.get()
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = (com.tencent.mm.plugin.webview.ui.tools.WebViewUI) r0
            if (r0 == 0) goto Le7
            java.lang.String r1 = ""
            java.lang.String r2 = r11.f346800e
            if (r2 != 0) goto L12
            r3 = r1
            goto L13
        L12:
            r3 = r2
        L13:
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r3 = r3.getHost()
            r4 = 1
            r5 = 0
            rk4.g r6 = r11.f346801f
            if (r3 == 0) goto L2d
            java.util.Set r7 = r6.f346806c
            java.util.HashSet r7 = (java.util.HashSet) r7
            boolean r7 = r7.contains(r3)
            if (r7 == 0) goto L30
            r7 = r4
            goto L31
        L2d:
            r6.getClass()
        L30:
            r7 = r5
        L31:
            java.lang.String r8 = r11.f346802g
            if (r8 != 0) goto L3f
            java.util.Map r8 = r6.f346808e
            java.util.HashMap r8 = (java.util.HashMap) r8
            java.lang.Object r8 = r8.get(r2)
            java.lang.String r8 = (java.lang.String) r8
        L3f:
            r9 = 0
            java.lang.String r10 = r11.f346803h
            if (r7 != 0) goto L9a
            org.json.JSONObject r6 = r6.f346805b
            if (r6 == 0) goto L4f
            java.lang.String r7 = "TencentHostList"
            org.json.JSONObject r6 = r6.optJSONObject(r7)
            goto L50
        L4f:
            r6 = r9
        L50:
            if (r6 == 0) goto L5d
            java.lang.String r6 = r6.optString(r3, r1)
            java.lang.String r7 = "optString(...)"
            kotlin.jvm.internal.o.f(r6, r7)
            goto L5e
        L5d:
            r6 = r1
        L5e:
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r7 != 0) goto L71
            r1 = 2131780565(0x7f1063d5, float:1.9192719E38)
            java.lang.Object[] r2 = new java.lang.Object[]{r6}
            java.lang.String r1 = r0.getString(r1, r2)
            r2 = 2
            goto L7e
        L71:
            java.lang.String r2 = qj4.b.c(r2)
            if (r2 != 0) goto L78
            goto L79
        L78:
            r1 = r2
        L79:
            java.lang.String r1 = java.net.URLDecoder.decode(r1)
            r2 = 3
        L7e:
            boolean r6 = vk4.i.p(r10)
            if (r6 == 0) goto L85
            goto L9b
        L85:
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r6 != 0) goto L98
            if (r1 == 0) goto L93
            int r6 = r1.length()
            if (r6 != 0) goto L94
        L93:
            r5 = r4
        L94:
            if (r5 != 0) goto L9b
            r9 = r1
            goto L9b
        L98:
            r8 = r1
            goto L9b
        L9a:
            r2 = r4
        L9b:
            r0.setMMTitle(r8)
            r0.setMMSubTitle(r9)
            r5 = 2131102556(0x7f060b5c, float:1.7817553E38)
            int r5 = r0.getColor(r5)
            r0.setMMSubTitleColor(r5)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r5 = "webview_display_type"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.put(r5, r4)
            java.lang.String r4 = "webview_statement"
            r0.put(r4, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.String r2 = "webview_url_type"
            r0.put(r2, r1)
            java.lang.String r1 = "webview_url_domain"
            r0.put(r1, r3)
            java.lang.String r1 = "webview_url"
            r0.put(r1, r10)
            java.lang.Class<lq1.v> r1 = lq1.v.class
            bv4.m r1 = bv4.n0.c(r1)
            lq1.v r1 = (lq1.v) r1
            kq1.a r1 = (kq1.a) r1
            java.lang.String r2 = "chat_webview_display_statement"
            r3 = 32337(0x7e51, float:4.5314E-41)
            r1.lc(r2, r0, r3)
        Le7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rk4.f.run():void");
    }
}
