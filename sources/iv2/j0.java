package iv2;

import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gamesharecard.GameShareCardInfo;
import com.tencent.mm.plugin.gamesharecard.LiteAppBizDataInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.e1;

/* loaded from: classes7.dex */
public class j0 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public String f272661g;

    /* renamed from: h, reason: collision with root package name */
    public JSONObject f272662h;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0156  */
    @Override // qc.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r19, org.json.JSONObject r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iv2.j0.a(java.lang.String, org.json.JSONObject, boolean):void");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void v(int i16, int i17, Intent intent) throws JSONException {
        if (i16 != 1) {
            this.f134947f.a("");
            return;
        }
        if (i17 != -1) {
            if (i17 == 0 || i17 == 1) {
                this.f134947f.a("cancel");
                return;
            } else {
                this.f134947f.a("");
                return;
            }
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames");
        if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
            this.f134947f.b();
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        if (stringExtra == null) {
            return;
        }
        String strOptString = this.f272662h.optString("thumbUrl");
        byte[] byteArray = null;
        Bitmap bitmapFa = !x8.K0(strOptString) ? strOptString.startsWith("http") ? ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(strOptString) : com.tencent.mm.graphics.e.c(this.f272662h.optString("thumbUrl")) : null;
        if (bitmapFa != null && !bitmapFa.isRecycled()) {
            m2.j("LiteAppJsApiSendGameShareCard", "thumb image is not null", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapFa.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
        }
        ((uw2.h) ((vw2.g) bv4.n0.c(vw2.g.class))).da(new GameShareCardInfo(new LiteAppBizDataInfo(this.f272661g, this.f272662h.optString(ConstantsKinda.INTENT_LITEAPP_PATH), this.f272662h.optString("query"), this.f272662h.optString("bizData"), Integer.valueOf(this.f272662h.optInt(oa.b.SOURCE)), this.f272662h.optInt(DownloadInfo.PRIORITY)), this.f272662h.optString("gameShareId"), this.f272662h.optString("gameShareData"), this.f272662h.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE), this.f272662h.optInt("isVideo"), this.f272662h.optInt("duration"), this.f272662h.optString("srcId"), this.f272662h.optString("desc")), byteArray, stringExtra);
        e1.S(c(), c().getResources().getString(R.string.fw6));
        this.f134947f.b();
    }
}
