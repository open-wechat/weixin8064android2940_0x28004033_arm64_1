package cm3;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final r64.a a(r64.a aVar, String json) throws JSONException {
        o.g(aVar, "<this>");
        o.g(json, "json");
        r64.a aVar2 = new r64.a();
        try {
            lf0.g gVar = new lf0.g(json);
            String string = null;
            boolean z16 = false;
            boolean z17 = true;
            try {
            } catch (Exception e16) {
                m2.m("safeGetString", "", e16);
            }
            String string2 = gVar.has("mediaId") ? gVar.getString("mediaId") : null;
            aVar2.f342883s = string2;
            try {
            } catch (Exception e17) {
                m2.m("safeGetString", "", e17);
            }
            String string3 = gVar.has(ConstantsKinda.INTENT_LITEAPP_PATH) ? gVar.getString(ConstantsKinda.INTENT_LITEAPP_PATH) : null;
            aVar2.f342884t = string3;
            try {
            } catch (Exception e18) {
                m2.m("safeGetString", "", e18);
            }
            String string4 = gVar.has("url") ? gVar.getString("url") : null;
            aVar2.f342885u = string4;
            try {
            } catch (Exception e19) {
                m2.m("safeGetString", "", e19);
            }
            String string5 = gVar.has("urlToken") ? gVar.getString("urlToken") : null;
            aVar2.f342867c = string5;
            try {
            } catch (Exception e26) {
                m2.m("safeGetInt", "", e26);
            }
            int i16 = gVar.has("width") ? gVar.getInt("width") : 0;
            aVar2.f342886v = i16;
            try {
            } catch (Exception e27) {
                m2.m("safeGetInt", "", e27);
            }
            int i17 = gVar.has("height") ? gVar.getInt("height") : 0;
            aVar2.f342887w = i17;
            try {
                if (gVar.has("decodeKey")) {
                    string = gVar.getString("decodeKey");
                }
            } catch (Exception e28) {
                m2.m("safeGetString", "", e28);
            }
            aVar2.f342868d = string;
            try {
            } catch (Exception e29) {
                m2.m("safeGetBoolean", "", e29);
            }
            boolean z18 = gVar.has("isLocal") ? gVar.getBoolean("isLocal") : false;
            aVar2.f342869e = z18;
            long j16 = 0;
            try {
                if (gVar.has("videoDuration")) {
                    j16 = gVar.getLong("videoDuration");
                }
            } catch (Exception e36) {
                m2.m("safeGetInt", "", e36);
            }
            aVar2.f342871g = j16;
            try {
            } catch (Exception e37) {
                m2.m("safeGetInt", "", e37);
            }
            int i18 = gVar.has(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION) ? gVar.getInt(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION) : 0;
            aVar2.f342875k = i18;
            try {
                if (!gVar.has("loop")) {
                    z17 = false;
                }
                if (z17) {
                    z16 = gVar.getBoolean("loop");
                }
            } catch (Exception e38) {
                m2.m("safeGetBoolean", "", e38);
            }
            aVar2.f342876l = z16;
        } catch (Exception unused) {
        }
        return aVar2;
    }

    public final String b(r64.a aVar) {
        if (aVar == null) {
            return "{}";
        }
        lf0.g gVar = new lf0.g();
        gVar.h("mediaId", aVar.f342883s);
        gVar.h(ConstantsKinda.INTENT_LITEAPP_PATH, aVar.f342884t);
        gVar.h("url", aVar.f342885u);
        gVar.h("urlToken", aVar.f342867c);
        gVar.o("width", aVar.f342886v);
        gVar.o("height", aVar.f342887w);
        gVar.h("decodeKey", aVar.f342868d);
        gVar.r("isLocal", aVar.f342869e);
        gVar.p("videoDuration", aVar.f342871g);
        gVar.o(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, aVar.f342875k);
        gVar.r("loop", aVar.f342876l);
        String string = gVar.toString();
        o.f(string, "toString(...)");
        return string;
    }
}
