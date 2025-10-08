package com.tencent.mm.plugin.sight.base;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.util.StringBuilderPrinter;
import aw0.s2;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.w6;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;
import tq4.lf;
import vn.q;

/* loaded from: classes13.dex */
public abstract class e {
    public static String a(String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.concat(".soundmp4");
    }

    public static String b() {
        String str;
        StringBuilder sb6 = new StringBuilder(512);
        StringBuilderPrinter stringBuilderPrinter = new StringBuilderPrinter(sb6);
        Context context = a3.f181960a;
        stringBuilderPrinter.println("#accinfo.revision=" + z.f182620e);
        stringBuilderPrinter.println("#accinfo.build=" + z.f182618c + ":" + z.f182617b + ":" + a0.f181947b);
        StringBuilder sb7 = new StringBuilder("#accinfo.env=");
        sb7.append(vs4.c.f385905a ? "f" : "b");
        sb7.append(":");
        sb7.append(Thread.currentThread().getName());
        sb7.append(":");
        sb7.append(vs4.c.f385906b);
        stringBuilderPrinter.println(sb7.toString());
        stringBuilderPrinter.println("#aacinfo.device_brand=" + lf.f366621b);
        stringBuilderPrinter.println("#aacinfo.device_model=" + lf.f366622c);
        stringBuilderPrinter.println("#aacinfo.os_type=" + q.f384896e);
        stringBuilderPrinter.println("#aacinfo.os_name=" + lf.f366624e);
        stringBuilderPrinter.println("#aacinfo.os_version=" + q.f384897f);
        stringBuilderPrinter.println("#aacinfo.device_name=" + lf.f366623d);
        try {
            String absolutePath = Environment.getDataDirectory().getAbsolutePath();
            StatFs statFs = new StatFs(absolutePath);
            StatFs statFs2 = new StatFs(vj0.b.f0());
            str = String.format("%dMB %s:%d:%d:%d %s:%d:%d:%d", Integer.valueOf(((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryClass()), absolutePath, Integer.valueOf(statFs.getBlockSize()), Integer.valueOf(statFs.getBlockCount()), Integer.valueOf(statFs.getAvailableBlocks()), vj0.b.f0(), Integer.valueOf(statFs2.getBlockSize()), Integer.valueOf(statFs2.getBlockCount()), Integer.valueOf(statFs2.getAvailableBlocks()));
        } catch (Exception e16) {
            m2.e("MicroMsg.SightUtil", "check data size failed :%s", e16.getMessage());
            str = "";
        }
        stringBuilderPrinter.println("#accinfo.data=" + str);
        Date date = new Date();
        stringBuilderPrinter.println("#accinfo.crashTime=" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSZ", Locale.getDefault()).format(date));
        stringBuilderPrinter.println("#crashContent=");
        return sb6.toString();
    }

    public static b c(String str, boolean z16) {
        if (x8.K0(str) || !w6.k(str)) {
            return null;
        }
        b bVar = new b();
        try {
            JSONObject jSONObject = new JSONObject(SightVideoJNI.getSimpleMp4InfoVFS(w6.i(str, false), z16));
            bVar.f152630a = (int) jSONObject.getDouble("videoDuration");
            bVar.f152632c = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
            bVar.f152633d = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
            bVar.f152634e = (int) jSONObject.getDouble("videoFPS");
            bVar.f152631b = jSONObject.getInt("videoBitrate");
            bVar.f152636g = jSONObject.getInt("audioBitrate");
            bVar.f152635f = jSONObject.getInt("audioChannel");
            bVar.f152638i = jSONObject.getInt("useABA");
            bVar.f152639j = jSONObject.getInt("useMinMaxQP");
            bVar.f152640k = jSONObject.getInt("bitrateAdaptiveUp");
            bVar.f152637h = jSONObject.getInt("aacSampleRate");
            bVar.f152641l = jSONObject.optInt("pixelFormat", -1);
            bVar.f152642m = jSONObject.getInt("hasH264") == 1;
            bVar.f152643n = jSONObject.optInt(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, -1);
            bVar.f152644o = jSONObject.optString("format_name", "");
            bVar.f152645p = jSONObject.optString("format_long_name", "");
            bVar.f152647r = jSONObject.optString("audioType", "");
            bVar.f152646q = jSONObject.optString("videoType", "");
            bVar.f152649t = jSONObject.optString("codec_tag_name", "");
            bVar.f152648s = jSONObject.optString("audio_codec_tag_name", "");
            bVar.f152652w = jSONObject.optInt("hasAudioTrack", 0) == 1;
            bVar.f152653x = jSONObject.optInt("hasVideoTrack", 0) == 1;
            bVar.f152651v = jSONObject.optString("codec_name", "");
            bVar.f152650u = jSONObject.optString("audio_codec_name", "");
        } catch (Exception e16) {
            m2.e("MicroMsg.SightUtil", "get media info error %s", e16.toString());
        }
        m2.j("MicroMsg.SightUtil", "get media %s", bVar);
        return bVar;
    }

    public static String d(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("extInfo: \n" + e(str, new PInt(), new PInt(), new PInt(), new PInt(), new PInt()));
        stringBuffer.append("size: " + x8.e0(w6.l(str)) + ":" + str + "\n");
        String mp4RecordInfo = SightVideoJNI.getMp4RecordInfo(str);
        if (!x8.K0(mp4RecordInfo)) {
            stringBuffer.append(mp4RecordInfo);
        }
        stringBuffer.append("isH265:");
        stringBuffer.append(s2.b(str));
        return stringBuffer.toString();
    }

    public static String e(String str, PInt pInt, PInt pInt2, PInt pInt3, PInt pInt4, PInt pInt5) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            String simpleMp4InfoVFS = SightVideoJNI.getSimpleMp4InfoVFS(str);
            m2.j("MicroMsg.SightUtil", "get simple mp4 info %s", simpleMp4InfoVFS);
            JSONObject jSONObject = new JSONObject(simpleMp4InfoVFS);
            if (pInt != null) {
                pInt.value = (int) jSONObject.getDouble("videoDuration");
            }
            if (pInt2 != null) {
                pInt2.value = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
            }
            if (pInt3 != null) {
                pInt3.value = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
            }
            if (pInt4 != null) {
                pInt4.value = (int) jSONObject.getDouble("videoFPS");
            }
            if (pInt5 != null) {
                pInt5.value = jSONObject.getInt("videoBitrate");
            }
            if (pInt5 != null && pInt != null && pInt2 != null && pInt3 != null && pInt4 != null) {
                stringBuffer.append("videoBitrate: ");
                stringBuffer.append(pInt5.value);
                stringBuffer.append("\n");
                stringBuffer.append("videoWidth,videoHeight: ");
                stringBuffer.append(pInt2.value);
                stringBuffer.append("*");
                stringBuffer.append(pInt3.value);
                stringBuffer.append(" ");
                stringBuffer.append(String.format("%.4f", Double.valueOf((pInt2.value * 1.0d) / pInt3.value)));
                stringBuffer.append("\n");
                stringBuffer.append("videoDuration: ");
                stringBuffer.append(pInt.value);
                stringBuffer.append("\n");
                stringBuffer.append("videoFPS: ");
                stringBuffer.append(pInt4.value);
                stringBuffer.append("\n");
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SightUtil", e16, "get media info error", new Object[0]);
        }
        return stringBuffer.toString();
    }
}
