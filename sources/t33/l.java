package t33;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import j23.n0;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class l implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f360598a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n0 f360599b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f360600c;

    public l(m mVar, String str, n0 n0Var) {
        this.f360600c = mVar;
        this.f360598a = str;
        this.f360599b = n0Var;
    }

    @Override // t33.e
    public void a(JSONObject jSONObject, int i16) {
    }

    @Override // t33.e
    public void b(String str, String str2, String str3, int i16, long j16, Map map) {
        this.f360600c.e(this.f360598a);
        HashMap map2 = new HashMap();
        map2.put("mimeType", str2);
        map2.put(FFmpegMetadataRetriever.METADATA_KEY_FILENAME, str);
        map2.put("dataLength", Long.valueOf(j16));
        this.f360599b.a(0, "ok", null, null, map2, map, null);
        m2.j("MicroMsg.MagicBrushNetworkCDNDownload", "download success! filename %s, url %s", str, str3);
    }

    @Override // t33.e
    public void c(String str, String str2) {
        m2.j("MicroMsg.MagicBrushNetworkCDNDownload", "download start! filename %s, url %s", str, str2);
    }

    @Override // t33.e
    public void d(String str, String str2, String str3, int i16) {
        m2.e("MicroMsg.MagicBrushNetworkCDNDownload", "download error! errorMessage:%s, filename %s, url %s", str3, str, str2);
        this.f360600c.e(this.f360598a);
        this.f360599b.c(i16, str3, null, null);
    }

    @Override // t33.e
    public void e(String str) {
        this.f360600c.f360603c.remove(str);
    }

    @Override // t33.e
    public void f(String str, String str2, int i16, long j16, long j17) {
    }
}
