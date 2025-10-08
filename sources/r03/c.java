package r03;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f341291d;

    /* renamed from: e */
    public final /* synthetic */ d f341292e;

    public c(String str, d dVar) {
        this.f341291d = str;
        this.f341292e = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(this.f341291d, null);
        d dVar = this.f341292e;
        String str = dVar.f341288b;
        StringBuilder sb6 = new StringBuilder("null ");
        sb6.append(wxaLiteAppInfoX != null);
        m2.j(str, sb6.toString(), null);
        if (wxaLiteAppInfoX != null) {
            z0.r().J(wxaLiteAppInfoX);
        }
        n.f341303a.c(dVar.f341287a, true, "");
    }
}
