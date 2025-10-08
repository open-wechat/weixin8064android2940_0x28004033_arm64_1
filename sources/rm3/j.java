package rm3;

import ai5.o;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes9.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f347122d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f347123e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f347124f;

    public j(String str, String str2, l lVar) {
        this.f347122d = str;
        this.f347123e = str2;
        this.f347124f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        boolean z16;
        boolean z17;
        boolean zK = w6.k(this.f347122d);
        l lVar = this.f347124f;
        if (!zK || !w6.k(this.f347123e)) {
            r4.G().putString("patch_id", "");
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "file sign invalid. reset patchId", null);
            ((sm3.l) ((mm3.e) n0.c(mm3.e.class))).fa();
            lVar.e(-6);
            return;
        }
        lVar.getClass();
        JSONObject jSONObject = new JSONObject(o.c(new File(m.f347136a.b(l.f347127n, lVar.f347130e) + "/config.json"), wk5.c.f393260a));
        boolean z18 = true;
        try {
        } catch (Exception e16) {
            m2.m("safeGetInt", "", e16);
        }
        int i16 = jSONObject.has("tinker_id") ? jSONObject.getInt("tinker_id") : 0;
        String str = g.f347117a;
        if (65536 == i16) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "check tinker id success", null);
            z16 = true;
        } else {
            m2.e("MicroMsg.Rtos.SoResCheckProcessor", "check so tinker fail APK tinkerId:65536 Patch tinkerId:" + i16, null);
            z16 = false;
        }
        if (z16) {
            lVar.getClass();
            m mVar = m.f347136a;
            String str2 = lVar.f347130e;
            String str3 = l.f347127n;
            String strA = mVar.a(str3, str2);
            File file = new File(mVar.b(str3, lVar.f347130e) + "/config.json");
            Charset charset = wk5.c.f393260a;
            if (i0.n(rj.k.e(strA), new JSONObject(o.c(file, charset)).getString("so_md5"), true)) {
                m2.j("MicroMsg.Rtos.SoResCheckProcessor", "check so md5 success", null);
                z17 = true;
            } else {
                m2.e("MicroMsg.Rtos.SoResCheckProcessor", "check so md5 fail", null);
                z17 = false;
            }
            if (z17) {
                lVar.getClass();
                String string = new JSONObject(o.c(new File(mVar.b(str3, lVar.f347130e) + "/config.json"), charset)).getString("abi");
                if (z.f182626k && i0.n(string, "arm64-v8a", true)) {
                    m2.j("MicroMsg.Rtos.SoResCheckProcessor", "check so abi success", null);
                } else if (z.f182626k || !i0.n(string, "armeabi-v7a", true)) {
                    m2.e("MicroMsg.Rtos.SoResCheckProcessor", "check so abi fail IS_ARM64:" + z.f182626k + " SO abi:" + string, null);
                    z18 = false;
                } else {
                    m2.j("MicroMsg.Rtos.SoResCheckProcessor", "check so abi success", null);
                }
                if (z18) {
                    lVar.e(0);
                    return;
                }
            }
        }
        r4.G().putString("patch_id", "");
        m2.j("MicroMsg.Rtos.SoResCheckProcessor", "file sign invalid. reset patchId", null);
        ((sm3.l) ((mm3.e) n0.c(mm3.e.class))).fa();
        lVar.e(-5);
    }
}
