package ws1;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.plugin.downloader_app.search.DownloadSearchUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import me1.n;
import org.json.JSONException;
import org.json.JSONObject;
import ss1.q;
import ts1.s;

/* loaded from: classes9.dex */
public class j implements n {

    /* renamed from: a */
    public final /* synthetic */ DownloadSearchUI f416876a;

    public j(DownloadSearchUI downloadSearchUI) {
        this.f416876a = downloadSearchUI;
    }

    @Override // me1.n
    public void a(RecyclerView recyclerView, View view, int i16, long j16) throws JSONException, UnsupportedEncodingException {
        String strEncode;
        DownloadSearchUI downloadSearchUI = this.f416876a;
        ArrayList arrayList = downloadSearchUI.f91971e.Z1.f416874f;
        l lVar = (arrayList == null || i16 < 0 || i16 >= arrayList.size()) ? null : (l) arrayList.get(i16);
        if (lVar == null) {
            return;
        }
        int i17 = lVar.f416879a;
        if (i17 != 2) {
            if (i17 == 3) {
                downloadSearchUI.f91971e.j1(downloadSearchUI.f91974h.g());
                if (!x8.K0(lVar.f416887i)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("rawUrl", lVar.f416887i);
                    ((q) ((s) n0.c(s.class))).fa(downloadSearchUI.getContext(), bundle);
                }
                vs1.a.b(13, 1303, lVar.f416888j, 40, lVar.f416882d, "", "");
                return;
            }
            return;
        }
        downloadSearchUI.f91971e.j1(lVar.f416880b);
        downloadSearchUI.f91974h.r(lVar.f416880b);
        int i18 = lVar.f416888j;
        String str = lVar.f416880b;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_key_word", str);
        } catch (JSONException unused) {
        }
        try {
            strEncode = URLEncoder.encode(jSONObject.toString(), ProtocolPackage.ServerEncoding);
        } catch (UnsupportedEncodingException unused2) {
            strEncode = "";
        }
        vs1.a.b(13, com.tencent.mm.plugin.appbrand.jsapi.finder.s.CTRL_INDEX, i18, 2, "", "", strEncode);
    }
}
