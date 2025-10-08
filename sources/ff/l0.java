package ff;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class l0 implements gf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f228555a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f228556b;

    public l0(i0 i0Var, JSONObject jSONObject) {
        this.f228556b = i0Var;
        this.f228555a = jSONObject;
    }

    @Override // gf.b
    public void b(final String str, String str2) throws JSONException {
        final JSONObject jSONObject = this.f228555a;
        boolean zK0 = x8.K0(str2);
        i0 i0Var = this.f228556b;
        if (!zK0) {
            m2.j(i0Var.x(), "operatePlayBgm, local file path:%s", str2);
            try {
                jSONObject.put("BGMFilePath", str2);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.LivePusherPluginHandler", "operatePlayBgm, set param fail", e16);
            }
            i0Var.G(new Runnable() { // from class: ff.l0$$a
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    i0 i0Var2 = this.f228557d.f228556b;
                    o oVar = i0Var2.f228509i;
                    if (oVar == null || oVar.g("playBGM", jSONObject).f316580a == 0) {
                        return;
                    }
                    String str3 = str;
                    m2.e("MicroMsg.SameLayer.LivePusherPluginHandler", "operatePlayBgm, play bgm fail, url:%s", str3);
                    if (i0Var2.f228511n != null) {
                        HashMap map = new HashMap();
                        map.put("url", str3);
                        ((p81.q) i0Var2.f228511n).b(i0Var2.f298014d, f51.g.f225974m, CodecError.CONFIG_SURFACE_NULL, "play bgm fail", map);
                    }
                }
            });
            return;
        }
        m2.e("MicroMsg.SameLayer.LivePusherPluginHandler", "operatePlayBgm, download file fail, url:%s", str);
        if (i0Var.f228511n != null) {
            HashMap map = new HashMap();
            map.put("url", str);
            ((p81.q) i0Var.f228511n).b(i0Var.f298014d, f51.g.f225974m, CodecError.CONFIG_SURFACE_NULL, "download file fail", map);
        }
    }
}
