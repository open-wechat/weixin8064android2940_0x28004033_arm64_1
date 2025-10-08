package wn0;

import android.text.TextUtils;
import com.tencent.mm.patchligthdiff.hdiff.HPatch;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.r6;
import java.util.HashMap;
import java.util.Map;
import oh5.l;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.b1;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r6 f393994d;

    /* renamed from: e */
    public final /* synthetic */ r6 f393995e;

    /* renamed from: f */
    public final /* synthetic */ r6 f393996f;

    /* renamed from: g */
    public final /* synthetic */ c0 f393997g;

    /* renamed from: h */
    public final /* synthetic */ int f393998h;

    /* renamed from: i */
    public final /* synthetic */ b f393999i;

    public a(r6 r6Var, r6 r6Var2, r6 r6Var3, c0 c0Var, int i16, b bVar) {
        this.f393994d = r6Var;
        this.f393995e = r6Var2;
        this.f393996f = r6Var3;
        this.f393997g = c0Var;
        this.f393998h = i16;
        this.f393999i = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        m2.j("AppBrand.WVA.JsApiApplyHPatch", "HPatch in threadpool", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iPatch = HPatch.patch(this.f393994d.o(), this.f393995e.o(), this.f393996f.o(), 262144L);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        b bVar = this.f393999i;
        int i16 = this.f393998h;
        c0 c0Var = this.f393997g;
        if (iPatch != 0) {
            m2.e("AppBrand.WVA.JsApiApplyHPatch", "HPatch applied failed, cost:" + jCurrentTimeMillis2, null);
            Map mapD = b1.d(new l("ret", Integer.valueOf(iPatch)));
            bVar.getClass();
            String str = z.f182616a;
            if (!(mapD instanceof HashMap)) {
                mapD = new HashMap(mapD);
            }
            mapD.put("errno", 4);
            c0Var.a(i16, bVar.t("fail:internal error", mapD));
            return;
        }
        m2.j("AppBrand.WVA.JsApiApplyHPatch", "HPatch applied success, cost:" + jCurrentTimeMillis2, null);
        bVar.getClass();
        String str2 = TextUtils.isEmpty(null) ? "ok" : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(i16, bVar.u(str2, jSONObject));
    }
}
