package t33;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import j23.n0;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class o implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f360608a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n0 f360609b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f360610c;

    public o(p pVar, String str, n0 n0Var) {
        this.f360610c = pVar;
        this.f360608a = str;
        this.f360609b = n0Var;
    }

    @Override // t33.e
    public void a(JSONObject jSONObject, int i16) {
        this.f360609b.b(jSONObject, i16);
    }

    @Override // t33.e
    public void b(String str, String str2, String str3, int i16, long j16, Map map) {
        this.f360610c.e(this.f360608a);
        HashMap map2 = new HashMap();
        map2.put("mimeType", str2 == null ? Platform.UNKNOWN : str2);
        map2.put(FFmpegMetadataRetriever.METADATA_KEY_FILENAME, str);
        map2.put("statusCode", Integer.valueOf(i16));
        map2.put("dataLength", Long.valueOf(j16));
        this.f360609b.a(0, "ok", null, null, map2, map, null);
        m2.j("MicroMsg.MagicBrushNetworkDownload", "download success! filename %s, url %s", str, str3);
    }

    @Override // t33.e
    public void c(String str, String str2) {
        m2.j("MicroMsg.MagicBrushNetworkDownload", "download start! filename %s, url %s", str, str2);
    }

    @Override // t33.e
    public void d(String str, String str2, String str3, int i16) {
        m2.e("MicroMsg.MagicBrushNetworkDownload", "download error! errorMessage:%s, filename %s, url %s", str3, str, str2);
        this.f360610c.e(this.f360608a);
        this.f360609b.c(i16, str3, null, null);
    }

    @Override // t33.e
    public void e(String str) {
        this.f360610c.f360615e.remove(str);
    }

    @Override // t33.e
    public void f(String str, String str2, int i16, long j16, long j17) {
        this.f360609b.d(i16, j16, j17);
    }
}
