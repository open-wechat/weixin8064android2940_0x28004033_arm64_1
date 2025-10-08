package o51;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.rtmp.TXLivePlayer;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class y0 implements TXLivePlayer.ITXSnapshotListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c41.n f316628a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f316629b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0 f316630c;

    public y0(z0 z0Var, c41.n nVar, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f316630c = z0Var;
        this.f316628a = nVar;
        this.f316629b = tVar;
    }

    @Override // com.tencent.rtmp.TXLivePlayer.ITXSnapshotListener
    public void onSnapshot(Bitmap bitmap) throws JSONException {
        String str;
        if (bitmap == null || bitmap.isRecycled()) {
            m2.e("MicroMsg.JsApiOperateLivePlayer", "onSnapshot: bitmap nil", null);
            c41.n nVar = this.f316628a;
            z0 z0Var = this.f316630c;
            z0Var.getClass();
            String str2 = TextUtils.isEmpty(null) ? "fail:take snapshot fail" : null;
            str = str2 != null ? str2 : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 1107004);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            nVar.a(z0Var.u(str, jSONObject));
            return;
        }
        String str4 = mt4.c.d() + String.format("%s%d.%s", "capture", Long.valueOf(System.currentTimeMillis()), "jpg");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 90, Bitmap.CompressFormat.JPEG, str4, true);
            zc1.e0 e0Var = new zc1.e0();
            if (this.f316629b.getFileSystem().createTempFileFrom(new r6(z7.a(str4)), "jpg", true, e0Var) != com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
                c41.n nVar2 = this.f316628a;
                z0 z0Var2 = this.f316630c;
                z0Var2.getClass();
                String str5 = TextUtils.isEmpty(null) ? "fail:save to temp file after take snapshot fail" : null;
                str = str5 != null ? str5 : "";
                String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 1107006);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                nVar2.a(z0Var2.u(str, jSONObject2));
                return;
            }
            this.f316630c.getClass();
            if (!bitmap.isRecycled()) {
                m2.j("MicroMsg.JsApiOperateLivePlayer", "bitmap recycle " + bitmap.toString(), null);
                bitmap.recycle();
            }
            m2.j("MicroMsg.JsApiOperateLivePlayer", "onSnapshot: actualPath:%s path:%s", str4, e0Var.f443487a);
            HashMap map = new HashMap();
            map.put("tempImagePath", e0Var.f443487a);
            map.put("width", Integer.valueOf(width));
            map.put("height", Integer.valueOf(height));
            c41.n nVar3 = this.f316628a;
            z0 z0Var3 = this.f316630c;
            z0Var3.getClass();
            String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            nVar3.a(z0Var3.t("ok", map));
        } catch (IOException e18) {
            m2.e("MicroMsg.JsApiOperateLivePlayer", "onSnapshot: exception %s", e18.getMessage());
            c41.n nVar4 = this.f316628a;
            z0 z0Var4 = this.f316630c;
            z0Var4.getClass();
            String str8 = TextUtils.isEmpty(null) ? "fail:save to album after take snapshot fail" : null;
            str = str8 != null ? str8 : "";
            String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 1107005);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            nVar4.a(z0Var4.u(str, jSONObject3));
        }
    }
}
