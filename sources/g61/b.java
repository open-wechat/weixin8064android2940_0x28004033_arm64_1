package g61;

import android.os.Bundle;
import com.tencent.mapsdk.internal.ep;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Collection;
import java.util.HashMap;
import java.util.Vector;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class b implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f236180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f236181e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f236182f;

    public b(c cVar, l lVar, int i16) {
        this.f236182f = cVar;
        this.f236180d = lVar;
        this.f236181e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        HashMap map = new HashMap();
        String string = bundle.getString("idsStr", "");
        if (!x8.K0(string)) {
            Vector vector = new Vector();
            String[] strArrSplit = string.split(",");
            Vector vector2 = new Vector();
            Vector vector3 = new Vector();
            for (String str : strArrSplit) {
                vector.add(str);
                if (x8.D0(str, "0")) {
                    e.b();
                    String string2 = e.a().getString(str, "");
                    m2.j("MicroMsg.OfflineVoice.JsApiLoadPaySpeechDialectConfig", "resPath:%s", string2);
                    if (x8.K0(string2) || !w6.k(string2)) {
                        e.b();
                        vector2.add(e.c(str));
                        vector3.add("");
                    } else {
                        e.b();
                        vector2.add(e.c("0-1"));
                        e.b();
                        vector3.add(e.a().getString("0-1_version", ""));
                    }
                } else {
                    e.b();
                    vector2.add(e.c(str));
                    e.b();
                    vector3.add(e.a().getString(str + ep.f30813t, ""));
                }
            }
            if (vector.size() > 0) {
                map.put("downloadedPackId", new JSONArray((Collection) vector));
                map.put("downloadedPackMD5", new JSONArray((Collection) vector2));
                map.put("downloadedPackVersions", new JSONArray((Collection) vector3));
                m2.j("MicroMsg.OfflineVoice.JsApiLoadPaySpeechDialectConfig", "downloadedPackId:%s  \uff0cdownloadedPackMD5\uff1a%s, downloadedPackVersions:%s", new JSONArray((Collection) vector).toString(), new JSONArray((Collection) vector2).toString(), new JSONArray((Collection) vector3).toString());
            }
        }
        String string3 = bundle.getString("resId", "");
        m2.j("MicroMsg.OfflineVoice.JsApiLoadPaySpeechDialectConfig", "resId:%s", string3);
        map.put("dialectPackId", string3);
        this.f236180d.a(this.f236181e, this.f236182f.r("ok", map));
    }
}
