package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.List;

/* loaded from: classes10.dex */
public class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f77292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f77293e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f77294f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f77295g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b3 f77296h;

    public y2(b3 b3Var, List list, boolean z16, boolean z17, boolean z18) {
        this.f77296h = b3Var;
        this.f77292d = list;
        this.f77293e = z16;
        this.f77294f = z17;
        this.f77295g = z18;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.io.IOException {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r1 = r11.f77292d
            int r2 = r1.size()
            r0.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Le5
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = com.tencent.mm.sdk.platformtools.y1.c(r2)
            java.lang.String r4 = "MicroMsg.JsApiChooseImage"
            com.tencent.mm.plugin.appbrand.jsapi.media.b3 r5 = r11.f77296h
            r6 = 1
            boolean r7 = r11.f77293e
            if (r3 != 0) goto L79
            boolean r3 = r11.f77294f
            if (r3 == 0) goto L5d
            java.lang.String r3 = com.tencent.mm.plugin.appbrand.jsapi.media.l7.c(r2)
            if (r3 == 0) goto L82
            boolean r8 = r3.equals(r2)
            if (r8 != 0) goto L82
            qy1.d r7 = qy1.d.g()
            com.tencent.mm.repairer.config.webview.RepairerConfigMPKeepUserCommentInExifInfo r8 = new com.tencent.mm.repairer.config.webview.RepairerConfigMPKeepUserCommentInExifInfo
            r8.<init>()
            int r7 = r7.c(r8)
            if (r7 != r6) goto L4e
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.x.T(r2)
            com.tencent.mm.sdk.platformtools.x.H0(r7, r3)
        L4e:
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r7 = r5.f76891o
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L5b
            com.tencent.mm.vfs.w6.h(r2)
        L5b:
            r7 = r6
            goto L83
        L5d:
            boolean r3 = r11.f77295g
            if (r3 == 0) goto L82
            java.lang.String r3 = com.tencent.mm.plugin.appbrand.jsapi.media.l7.e(r2, r6)
            boolean r8 = r3.equals(r2)
            if (r8 != 0) goto L82
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r7 = r5.f76891o
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L5b
            com.tencent.mm.vfs.w6.h(r2)
            goto L5b
        L79:
            java.lang.String r3 = "path: %s is a GIF file"
            java.lang.Object[] r8 = new java.lang.Object[]{r2}
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r8)
        L82:
            r3 = r2
        L83:
            boolean r8 = r2.equals(r3)
            if (r8 == 0) goto L9a
            java.lang.String r8 = com.tencent.mm.plugin.appbrand.jsapi.media.l7.b(r3)
            boolean r9 = r2.equals(r8)
            if (r9 != 0) goto L9b
            if (r7 == 0) goto L98
            com.tencent.mm.vfs.w6.h(r2)
        L98:
            r7 = 0
            goto L9c
        L9a:
            r8 = r3
        L9b:
            r6 = r7
        L9c:
            com.tencent.mm.plugin.appbrand.jsapi.media.l7.a(r8)
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r9 = ".jpg"
            boolean r9 = r8.endsWith(r9)
            if (r9 != 0) goto Lac
            java.lang.String r9 = "jpg"
            goto Lad
        Lac:
            r9 = 0
        Lad:
            java.lang.String r10 = "originalPath:%s, path:%s"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r8}
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r2)
            com.tencent.mm.plugin.appbrand.jsapi.media.JsApiChooseImage$ChooseRequest r2 = r5.f76883d
            java.lang.String r2 = r2.f76795d
            com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject r2 = com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager.b(r2, r8, r9, r6)
            if (r2 == 0) goto Lda
            if (r7 == 0) goto Ld5
            java.lang.String r4 = "_data=?"
            com.tencent.mm.ui.MMActivity r5 = com.tencent.mm.plugin.appbrand.jsapi.media.b3.e(r5)     // Catch: java.lang.Exception -> Ld5
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch: java.lang.Exception -> Ld5
            android.net.Uri r6 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Exception -> Ld5
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Exception -> Ld5
            r5.delete(r6, r4, r3)     // Catch: java.lang.Exception -> Ld5
        Ld5:
            r0.add(r2)
            goto Lf
        Lda:
            java.lang.String r2 = "handle chosen list from gallery, get null obj from path: %s"
            java.lang.Object[] r3 = new java.lang.Object[]{r8}
            com.tencent.mm.sdk.platformtools.m2.e(r4, r2, r3)
            goto Lf
        Le5:
            com.tencent.mm.plugin.appbrand.jsapi.media.x2 r1 = new com.tencent.mm.plugin.appbrand.jsapi.media.x2
            r1.<init>(r11, r0)
            com.tencent.mm.sdk.platformtools.x3.h(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.media.y2.run():void");
    }
}
