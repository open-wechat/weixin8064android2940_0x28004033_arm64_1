package q52;

import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class z0 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(android.content.Context r13, q52.y0 r14) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q52.z0.a(android.content.Context, q52.y0):boolean");
    }

    public final y0 b(String path) {
        boolean z16;
        String str;
        String string;
        int i16;
        kotlin.jvm.internal.o.g(path, "path");
        String str2 = "";
        boolean z17 = true;
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_album_device_configuration, "", true);
        if (TextUtils.isEmpty(strFa)) {
            z16 = false;
        } else {
            m2.j("LogPost.FinderSharePostHelper", "devices configuration: %s", strFa);
            m2.j("LogPost.FinderSharePostHelper", "android version: %s, manufacturer: %s, brand: %s, model: %s", Integer.valueOf(Build.VERSION.SDK_INT), Build.MANUFACTURER, Build.BRAND, vn.w0.m());
            try {
                JSONObject jSONObject = new JSONObject(strFa);
                String strOptString = jSONObject.optString("devices");
                int iOptInt = jSONObject.optInt("maxsize");
                JSONArray jSONArray = new JSONArray(strOptString);
                int length = jSONArray.length();
                int i17 = 0;
                while (true) {
                    if (i17 >= length) {
                        break;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i17);
                    String str3 = Build.MANUFACTURER;
                    if (wk5.i0.n(str3, jSONObjectOptJSONObject.optString("brand"), z17) && wk5.i0.n(vn.w0.m(), jSONObjectOptJSONObject.optString("model"), z17)) {
                        long jL = w6.l(path);
                        if (iOptInt != 0 && jL > iOptInt * 1024 * 1024) {
                            m2.j("LogPost.FinderSharePostHelper", "hit devices but it is too big, fileSize: %s, maxSize: %s, filePath: %s", Long.valueOf(jL), Integer.valueOf(iOptInt), path);
                            break;
                        }
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("androidVersion");
                        if (-1 == iOptInt2) {
                            m2.j("LogPost.FinderSharePostHelper", "hit devices all version, manufacturer: %s, brand: %s, model: %s", str3, Build.BRAND, vn.w0.m());
                            break;
                        }
                        int i18 = Build.VERSION.SDK_INT;
                        if (i18 == iOptInt2) {
                            m2.j("LogPost.FinderSharePostHelper", "hit devices, version: %s, manufacturer: %s, brand: %s, model: %s", Integer.valueOf(i18), str3, Build.BRAND, vn.w0.m());
                            break;
                        }
                    }
                    i17++;
                    z17 = true;
                }
                z16 = true;
            } catch (JSONException e16) {
                m2.n("LogPost.FinderSharePostHelper", e16, "parse json error", new Object[0]);
            }
        }
        if (z16) {
            return c(path);
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_album_get_video_info, 0) == 1) {
            return c(path);
        }
        fo.c cVar = new fo.c();
        try {
            try {
                cVar.k(path);
                int iD = cVar.d();
                int i19 = 0;
                MediaFormat mediaFormat = null;
                MediaFormat mediaFormat2 = null;
                while (true) {
                    if (i19 >= iD) {
                        str = str2;
                        break;
                    }
                    MediaFormat mediaFormatE = cVar.e(i19);
                    str = str2;
                    kotlin.jvm.internal.o.f(mediaFormatE, "getTrackFormat(...)");
                    if (mediaFormatE.containsKey("mime") && (string = mediaFormatE.getString("mime")) != null) {
                        i16 = iD;
                        if (wk5.i0.w(string, "video/", false)) {
                            if (mediaFormat == null) {
                                mediaFormat = mediaFormatE;
                            }
                        } else if (wk5.i0.w(string, "audio/", false) && mediaFormat2 == null) {
                            mediaFormat2 = mediaFormatE;
                        }
                        if (mediaFormat2 != null && mediaFormat != null) {
                            break;
                        }
                    } else {
                        i16 = iD;
                    }
                    i19++;
                    str2 = str;
                    iD = i16;
                }
                y0 y0Var = new y0();
                y0Var.f333314a = path;
                if (mediaFormat != null) {
                    if (mediaFormat.containsKey("durationUs")) {
                        long j16 = mediaFormat.getLong("durationUs") / 1000;
                    }
                    y0Var.f333317d = !mediaFormat.containsKey("height") ? 0 : mediaFormat.getInteger("height");
                    y0Var.f333318e = !mediaFormat.containsKey("width") ? 0 : mediaFormat.getInteger("width");
                    y0Var.f333315b = !mediaFormat.containsKey("mime") ? str : mediaFormat.getString("mime");
                    if (mediaFormat.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE)) {
                        mediaFormat.getInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE);
                    }
                    if (mediaFormat.containsKey("i-frame-interval")) {
                        mediaFormat.getInteger("i-frame-interval");
                    }
                    if (mediaFormat.containsKey("frame-rate")) {
                        mediaFormat.getInteger("frame-rate");
                    }
                    ((ISightJNIService) bv4.n0.c(ISightJNIService.class)).getMp4RotateVFS(path);
                }
                if (mediaFormat2 != null) {
                    y0Var.f333316c = !mediaFormat2.containsKey("mime") ? str : mediaFormat2.getString("mime");
                }
                m2.j("LogPost.FinderSharePostHelper", "loadItemFromExtractor mediaItem: %s", y0Var);
                m2.j("LogPost.FinderSharePostHelper", "mediaItem format:%s, videoPath:%s", mediaFormat, path);
                return y0Var;
            } catch (Exception e17) {
                m2.j("LogPost.FinderSharePostHelper", "Video extractor init failed. video path = [%s] e = [%s]", path, e17.getMessage());
                cVar.g();
                return null;
            }
        } finally {
            cVar.g();
        }
    }

    public final y0 c(String str) throws JSONException {
        try {
            String simpleMp4InfoVFS = ((ISightJNIService) bv4.n0.c(ISightJNIService.class)).getSimpleMp4InfoVFS(str);
            m2.j("LogPost.FinderSharePostHelper", "get simple mp4 info %s", simpleMp4InfoVFS);
            JSONObject jSONObject = new JSONObject(simpleMp4InfoVFS);
            y0 y0Var = new y0();
            kotlin.jvm.internal.o.g(str, "<set-?>");
            y0Var.f333314a = str;
            jSONObject.getInt("videoDuration");
            y0Var.f333317d = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
            y0Var.f333318e = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
            jSONObject.getInt("videoBitrate");
            jSONObject.getInt("videoFPS");
            ((ISightJNIService) bv4.n0.c(ISightJNIService.class)).getMp4RotateVFS(str);
            y0Var.f333315b = st2.n.a(jSONObject.getString("videoType"));
            y0Var.f333316c = st2.n.a(jSONObject.getString("audioType"));
            return y0Var;
        } catch (Exception e16) {
            m2.n("LogPost.FinderSharePostHelper", e16, "loadItemFromSimpleMP4Info fail", new Object[0]);
            return null;
        }
    }
}
