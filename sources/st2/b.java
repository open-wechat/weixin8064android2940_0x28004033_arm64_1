package st2;

import bv4.n0;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f358901a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f358902b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f358903c;

    static {
        HashMap map = new HashMap();
        f358902b = map;
        f358903c = new HashMap();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(".h264");
        jSONArray.put(".h26l");
        jSONArray.put(".264");
        jSONArray.put(".avc");
        jSONArray.put(".mov");
        jSONArray.put(".mp4");
        jSONArray.put(".m4a");
        jSONArray.put(".3gp");
        jSONArray.put(".3g2");
        jSONArray.put(".mj2");
        jSONArray.put(".m4v");
        jSONObject.put("suffix", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put("video/avc");
        jSONArray2.put("video/hevc");
        jSONArray2.put("video/dolby-vision");
        jSONObject.put("video-mime", jSONArray2);
        lf0.e eVar = new lf0.e();
        eVar.q("audio/mp4a-latm");
        eVar.q(MimeTypes.AUDIO_MPEG);
        jSONObject.put("audio-mime", eVar);
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_album_check_file_format, true)) {
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.put(MimeTypes.VIDEO_MP4);
            jSONArray3.put("mov,mp4,m4a,3gp,3g2,mj2");
            jSONObject.put("file-format", jSONArray3);
        }
        map.put(-1, jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("include_local_setting", true);
        jSONObject2.put("min-duration-ms", 1000);
        jSONObject2.put("max-duration-ms", 300000);
        map.put(31, jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("include_local_setting", true);
        jSONObject3.put("max-duration-ms", ho.a.f263459a.b());
        map.put(4, jSONObject3);
    }

    public final void a(ArrayList arrayList, JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        arrayList.add(jSONObject);
        if (!jSONObject.optBoolean("include_local_setting", false) || (jSONObject2 = (JSONObject) f358902b.get(-1)) == null) {
            return;
        }
        arrayList.add(jSONObject2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05bc A[LOOP:1: B:31:0x00ea->B:243:0x05bc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0284  */
    /* JADX WARN: Type inference failed for: r0v114 */
    /* JADX WARN: Type inference failed for: r0v118 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(int r30, com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem r31) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: st2.b.b(int, com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem):int");
    }
}
