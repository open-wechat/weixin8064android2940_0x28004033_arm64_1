package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class y2 extends f {
    public static final int CTRL_INDEX = 800;
    public static final String NAME = "addToFavorites";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString2 = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        String strOptString3 = jSONObject.optString("imageUrl");
        boolean zOptBoolean = jSONObject.optBoolean("disableForward", false);
        int iOptInt = jSONObject.optInt("cardSubType", 0);
        final com.tencent.mm.plugin.appbrand.page.h7 h7VarL0 = c0Var.l0();
        final com.tencent.mm.plugin.appbrand.utils.c0 a3Var = new a3(this, h7VarL0, strOptString2, strOptString, zOptBoolean, iOptInt, nb1.m.b(c0Var.C.getOrientationHandler().a()), i16);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString3)) {
            com.tencent.mm.plugin.appbrand.utils.d0.c(h7VarL0, strOptString3, null, a3Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddToFavorites", "loadThumbFromSnapShot", null);
        com.tencent.mm.vfs.r6 r6VarAllocTempFile = h7VarL0.getFileSystem().allocTempFile("addFavoriteSnapShot_" + System.currentTimeMillis());
        if (r6VarAllocTempFile == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddToFavorites", "loadThumbFromSnapShot failed for allocTempFile", null);
            a3Var.a(null);
            return;
        }
        final String strO = r6VarAllocTempFile.o();
        jd.g gVar = (jd.g) h7VarL0.P0(jd.g.class);
        if (gVar == null) {
            com.tencent.mm.plugin.appbrand.utils.s4.b(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsapi.y2$$a
                @Override // java.lang.Runnable
                public final void run() {
                    y2 y2Var = this.f79005d;
                    y2Var.getClass();
                    com.tencent.mm.plugin.appbrand.page.h7 h7Var = h7VarL0;
                    y2Var.C(a3Var, h7Var, h7Var.Z0(), strO);
                }
            });
            return;
        }
        try {
            C(a3Var, h7VarL0, ((jd.o) gVar).f279266g.getMagicBrush().f30030n.a(((jd.o) gVar).f279266g.getVirtualElementId(), -1, true), strO);
        } catch (NullPointerException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiAddToFavorites", e16, "hy: can not get snapshot!", new Object[0]);
            a3Var.a("");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0044 A[Catch: all -> 0x0042, Exception -> 0x005a, TRY_LEAVE, TryCatch #1 {Exception -> 0x005a, blocks: (B:37:0x0006, B:39:0x000c, B:42:0x0044), top: B:60:0x0006, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(com.tencent.mm.plugin.appbrand.utils.c0 r10, com.tencent.mm.plugin.appbrand.page.p5 r11, android.graphics.Bitmap r12, java.lang.String r13) {
        /*
            r9 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "MicroMsg.JsApiAddToFavorites"
            if (r12 == 0) goto L44
            boolean r2 = r12.isRecycled()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            if (r2 != 0) goto L44
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            r5 = 1
            r6 = 100
            com.tencent.mm.sdk.platformtools.x.z0(r12, r6, r4, r13, r5)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            java.lang.String r4 = "saveFile(appId : %s, pageView : %s, saveFileCost : %sms)"
            r6 = 3
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            java.lang.String r7 = r11.getAppId()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            r8 = 0
            r6[r8] = r7     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            int r11 = r11.hashCode()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            r6[r5] = r11     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            long r7 = r7 - r2
            java.lang.Long r11 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            r2 = 2
            r6[r2] = r11     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r6)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            r10.a(r13)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            goto L4e
        L42:
            r10 = move-exception
            goto L72
        L44:
            java.lang.String r11 = "snapshot can not be taken"
            r13 = 0
            com.tencent.mm.sdk.platformtools.m2.s(r1, r11, r13)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
            r10.a(r0)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L5a
        L4e:
            if (r12 == 0) goto L71
            boolean r10 = r12.isRecycled()
            if (r10 != 0) goto L71
        L56:
            r12.recycle()
            goto L71
        L5a:
            r11 = move-exception
            java.lang.String r13 = "save temp bitmap to file failed, . exception : %s"
            java.lang.Object[] r11 = new java.lang.Object[]{r11}     // Catch: java.lang.Throwable -> L42
            com.tencent.mm.sdk.platformtools.m2.s(r1, r13, r11)     // Catch: java.lang.Throwable -> L42
            r10.a(r0)     // Catch: java.lang.Throwable -> L42
            if (r12 == 0) goto L71
            boolean r10 = r12.isRecycled()
            if (r10 != 0) goto L71
            goto L56
        L71:
            return
        L72:
            if (r12 == 0) goto L7d
            boolean r11 = r12.isRecycled()
            if (r11 != 0) goto L7d
            r12.recycle()
        L7d:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.y2.C(com.tencent.mm.plugin.appbrand.utils.c0, com.tencent.mm.plugin.appbrand.page.p5, android.graphics.Bitmap, java.lang.String):void");
    }
}
