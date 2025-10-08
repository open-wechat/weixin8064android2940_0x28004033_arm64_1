package u61;

import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import org.json.JSONException;
import org.json.JSONObject;
import p31.t0;
import zc1.e0;

/* loaded from: classes6.dex */
public class m implements t0 {

    /* renamed from: a */
    public final /* synthetic */ j f370243a;

    /* renamed from: b */
    public final /* synthetic */ c0 f370244b;

    /* renamed from: c */
    public final /* synthetic */ String f370245c;

    /* renamed from: d */
    public final /* synthetic */ int f370246d;

    /* renamed from: e */
    public final /* synthetic */ String f370247e;

    /* renamed from: f */
    public final /* synthetic */ o f370248f;

    public m(o oVar, j jVar, c0 c0Var, String str, int i16, String str2) {
        this.f370248f = oVar;
        this.f370243a = jVar;
        this.f370244b = c0Var;
        this.f370245c = str;
        this.f370246d = i16;
        this.f370247e = str2;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("errCode", i17);
            jSONObject.put("errMsg", this.f370248f.k() + ":" + str);
            if (i17 == 0) {
                e0 e0Var = new e0();
                r6 r6Var = new r6(this.f370243a.f370238a);
                if (this.f370244b.getFileSystem().createTempFileFrom(r6Var, this.f370245c, true, e0Var) != i1.OK) {
                    this.f370244b.a(this.f370246d, this.f370248f.o(String.format("fail: createTempFileFrom fail %s", this.f370247e)));
                    return;
                } else {
                    jSONObject.put("tempFilePath", e0Var.f443487a);
                    m2.j("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaContainer", "exportMediaContainer, fileName: %s, tempFile: [%s %s %s]", this.f370247e, e0Var.f443487a, r6Var.t(), r6Var.o());
                }
            } else {
                w6.h(this.f370243a.f370238a);
            }
            m2.j("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaContainer", "exportMediaContainer result: %s", jSONObject.toString());
        } catch (JSONException unused) {
        }
        this.f370244b.a(this.f370246d, jSONObject.toString());
    }
}
