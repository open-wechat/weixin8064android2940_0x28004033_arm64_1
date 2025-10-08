package lo0;

import android.media.MediaFormat;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.mm.maas_api.MJMediaItem;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import java.io.IOException;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes6.dex */
public abstract class g {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        kotlin.Result.m311constructorimpl(oh5.f0.f319900a);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(com.tencent.mm.maas_api.MJMediaItem r11) {
        /*
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r1 = iw1.d0.clicfg_album_device_configuration
            oy1.e r0 = (oy1.e) r0
            java.lang.String r2 = ""
            r3 = 1
            java.lang.String r0 = r0.Fa(r1, r2, r3)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            if (r1 == 0) goto L1d
        L1a:
            r3 = r2
            goto L93
        L1d:
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L88
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L88
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L88
            java.lang.String r0 = "devices"
            java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Throwable -> L88
            java.lang.String r4 = "maxsize"
            int r1 = r1.optInt(r4)     // Catch: java.lang.Throwable -> L88
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L88
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L88
            int r0 = r4.length()     // Catch: java.lang.Throwable -> L88
            r5 = r2
        L3a:
            if (r5 >= r0) goto L82
            org.json.JSONObject r6 = r4.optJSONObject(r5)     // Catch: java.lang.Throwable -> L88
            java.lang.String r7 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L88
            java.lang.String r8 = "brand"
            java.lang.String r8 = r6.optString(r8)     // Catch: java.lang.Throwable -> L88
            boolean r7 = wk5.i0.n(r7, r8, r3)     // Catch: java.lang.Throwable -> L88
            if (r7 == 0) goto L7f
            java.lang.String r7 = vn.w0.m()     // Catch: java.lang.Throwable -> L88
            java.lang.String r8 = "model"
            java.lang.String r8 = r6.optString(r8)     // Catch: java.lang.Throwable -> L88
            boolean r7 = wk5.i0.n(r7, r8, r3)     // Catch: java.lang.Throwable -> L88
            if (r7 == 0) goto L7f
            java.lang.String r7 = r11.f64642f     // Catch: java.lang.Throwable -> L88
            long r7 = com.tencent.mm.vfs.w6.l(r7)     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto L70
            int r9 = r1 * 1024
            int r9 = r9 * 1024
            long r9 = (long) r9     // Catch: java.lang.Throwable -> L88
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto L70
            goto L1a
        L70:
            java.lang.String r7 = "androidVersion"
            int r6 = r6.optInt(r7)     // Catch: java.lang.Throwable -> L88
            r7 = -1
            if (r7 != r6) goto L7a
            goto L93
        L7a:
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L88
            if (r7 != r6) goto L7f
            goto L93
        L7f:
            int r5 = r5 + 1
            goto L3a
        L82:
            oh5.f0 r11 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L88
            kotlin.Result.m311constructorimpl(r11)     // Catch: java.lang.Throwable -> L88
            goto L1a
        L88:
            r11 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)
            kotlin.Result.m311constructorimpl(r11)
            goto L1a
        L93:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: lo0.g.a(com.tencent.mm.maas_api.MJMediaItem):boolean");
    }

    public static final a b(MJMediaItem mJMediaItem, int i16, int i17, xf.c cVar, boolean z16) {
        if (i16 <= 0 || i17 <= 0) {
            return null;
        }
        xf.a aVar = xf.a.Filepath;
        return z16 ? new a(new MJAssetInfo(aVar, mJMediaItem.f64641e, cVar), i17, i16) : new a(new MJAssetInfo(aVar, mJMediaItem.f64641e, cVar), i16, i17);
    }

    public static final void c(MJMediaItem mJMediaItem) throws IOException {
        String string;
        fo.c cVar = new fo.c();
        cVar.k(mJMediaItem.f64642f);
        int iD = cVar.d();
        MediaFormat mediaFormat = null;
        MediaFormat mediaFormat2 = null;
        for (int i16 = 0; i16 < iD; i16++) {
            MediaFormat mediaFormatE = cVar.e(i16);
            o.f(mediaFormatE, "getTrackFormat(...)");
            if (mediaFormatE.containsKey("mime") && (string = mediaFormatE.getString("mime")) != null) {
                if (i0.w(string, "video/", false)) {
                    if (mediaFormat == null) {
                        mediaFormat = mediaFormatE;
                    }
                } else if (i0.w(string, "audio/", false) && mediaFormat2 == null) {
                    mediaFormat2 = mediaFormatE;
                }
                if (mediaFormat2 != null && mediaFormat != null) {
                    break;
                }
            }
        }
        if (mediaFormat != null) {
            mJMediaItem.f64644h = !mediaFormat.containsKey("height") ? 0 : mediaFormat.getInteger("height");
            mJMediaItem.f64643g = mediaFormat.containsKey("width") ? mediaFormat.getInteger("width") : 0;
            mJMediaItem.f64645i = SightVideoJNI.getMp4RotateVFS(mJMediaItem.f64642f);
        }
        cVar.g();
    }

    public static final void d(MJMediaItem mJMediaItem) {
        String str = mJMediaItem.f64642f;
        JSONObject jSONObject = new JSONObject(SightVideoJNI.getSimpleMp4InfoVFS(str));
        mJMediaItem.f64644h = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
        mJMediaItem.f64643g = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
        mJMediaItem.f64645i = SightVideoJNI.getMp4RotateVFS(str);
    }
}
