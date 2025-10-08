package ac1;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.shortlink.WxaShortLinkRiskManager$UploadResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lac1/h0;", "Lcom/tencent/mm/ipcinvoker/i;", "Landroid/os/Bundle;", "Lcom/tencent/mm/plugin/appbrand/shortlink/WxaShortLinkRiskManager$UploadResult;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
public final class h0 implements com.tencent.mm.ipcinvoker.i<Bundle, WxaShortLinkRiskManager$UploadResult> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        byte[] bArrA;
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            if (rVar != null) {
                rVar.a(new WxaShortLinkRiskManager$UploadResult(false, null, 2, null));
                return;
            }
            return;
        }
        String string = bundle.getString("linkUrl");
        if (TextUtils.isEmpty(bundle.getString("data_mmkv_key", ""))) {
            bArrA = bundle.getByteArray("data");
        } else {
            v31.b bVar = v31.b.f377998a;
            String string2 = bundle.getString("data_mmkv_key");
            kotlin.jvm.internal.o.d(string2);
            bArrA = bVar.a(string2, true);
        }
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_WxaMpShortLinkScreenshot";
        lVar.field_fileType = 20304;
        lVar.field_bzScene = 2;
        lVar.field_appType = 302;
        lVar.field_mediaId = new rj.v(j1.b().h()).longValue() + '_' + System.currentTimeMillis() + '_' + z2.a(string);
        lVar.f214954m = bArrA;
        lVar.field_needStorage = false;
        lVar.f214949f = new g0(rVar);
        if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar)) {
            return;
        }
        if (rVar != null) {
            rVar.a(new WxaShortLinkRiskManager$UploadResult(false, null, 2, null));
        }
        m2.j("MicroMsg.WxaShortLinkRiskManager", "cdn upload add task fail", null);
    }
}
