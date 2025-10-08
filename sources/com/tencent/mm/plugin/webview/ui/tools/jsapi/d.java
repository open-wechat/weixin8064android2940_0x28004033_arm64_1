package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public final class d implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f174922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f174923e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f174924f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f174925g;

    public d(boolean z16, y0 y0Var, int i16, boolean z17) {
        this.f174922d = z16;
        this.f174923e = y0Var;
        this.f174924f = i16;
        this.f174925g = z17;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    @Override // com.tencent.mm.ui.qc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mmOnActivityResult(int r7, int r8, android.content.Intent r9) {
        /*
            r6 = this;
            r0 = 219(0xdb, float:3.07E-43)
            if (r7 != r0) goto Lbe
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "chooseFromAlbum onActivityResult resultCode:"
            r7.<init>(r0)
            r7.append(r8)
            java.lang.String r0 = ", data:"
            r7.append(r0)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "MicroMsg.WebView.ChooseMediaFromSystemHelper"
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r1)
            int r7 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            r3 = -1
            r4 = 0
            if (r7 < r2) goto L73
            if (r3 != r8) goto L73
            if (r9 == 0) goto L73
            android.net.Uri r7 = r9.getData()
            if (r7 != 0) goto L73
            android.content.ClipData r7 = r9.getClipData()
            if (r7 == 0) goto L73
            android.content.ClipData r7 = r9.getClipData()
            kotlin.jvm.internal.o.d(r7)
            int r7 = r7.getItemCount()
            if (r7 <= 0) goto L73
            android.content.ClipData r7 = r9.getClipData()
            kotlin.jvm.internal.o.d(r7)
            int r7 = r7.getItemCount()
            android.net.Uri[] r7 = new android.net.Uri[r7]
            android.content.ClipData r8 = r9.getClipData()
            kotlin.jvm.internal.o.d(r8)
            int r8 = r8.getItemCount()
        L5d:
            if (r4 >= r8) goto Lac
            android.content.ClipData r0 = r9.getClipData()
            kotlin.jvm.internal.o.d(r0)
            android.content.ClipData$Item r0 = r0.getItemAt(r4)
            android.net.Uri r0 = r0.getUri()
            r7[r4] = r0
            int r4 = r4 + 1
            goto L5d
        L73:
            if (r3 != r8) goto L7a
            if (r9 != 0) goto L7a
            android.net.Uri[] r7 = new android.net.Uri[r4]
            goto Lac
        L7a:
            if (r3 != r8) goto Laa
            android.net.Uri r7 = r9.getData()     // Catch: java.lang.Exception -> L92
            if (r7 != 0) goto L90
            android.os.Bundle r7 = r9.getExtras()     // Catch: java.lang.Exception -> L92
            if (r7 == 0) goto La4
            java.lang.String r8 = "android.intent.extra.STREAM"
            android.os.Parcelable r7 = r7.getParcelable(r8)     // Catch: java.lang.Exception -> L92
            android.net.Uri r7 = (android.net.Uri) r7     // Catch: java.lang.Exception -> L92
        L90:
            r1 = r7
            goto La4
        L92:
            r7 = move-exception
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "chooseFromCamera onActivityResult extra uri get exception:"
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r7, r1)
        La4:
            r7 = 1
            android.net.Uri[] r7 = new android.net.Uri[r7]
            r7[r4] = r1
            goto Lac
        Laa:
            android.net.Uri[] r7 = new android.net.Uri[r4]
        Lac:
            r1 = r7
            com.tencent.mm.plugin.webview.ui.tools.jsapi.c r7 = new com.tencent.mm.plugin.webview.ui.tools.jsapi.c
            boolean r2 = r6.f174922d
            com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r3 = r6.f174923e
            int r4 = r6.f174924f
            boolean r5 = r6.f174925g
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            wi4.a.a(r7)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.d.mmOnActivityResult(int, int, android.content.Intent):void");
    }
}
