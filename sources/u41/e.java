package u41;

import com.tencent.mm.plugin.appbrand.jsapi.chatbot.JsApiGenRedPackageCover;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.List;
import kotlin.jvm.internal.o;
import nt1.z;
import org.json.JSONException;
import ph5.b1;
import ph5.n0;
import qr.z0;
import qt1.u;

/* loaded from: classes6.dex */
public final class e implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JsApiGenRedPackageCover f369861a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f369862b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f369863c;

    public e(JsApiGenRedPackageCover jsApiGenRedPackageCover, l lVar, int i16) {
        this.f369861a = jsApiGenRedPackageCover;
        this.f369862b = lVar;
        this.f369863c = i16;
    }

    @Override // f4.a
    public void accept(Object obj) throws JSONException {
        List list = (List) obj;
        boolean zIsEmpty = list.isEmpty();
        f51.d dVar = JsApiGenRedPackageCover.f75751o;
        if (zIsEmpty) {
            JsApiGenRedPackageCover.H(this.f369861a, this.f369862b, this.f369863c, dVar, null, 8, null);
            return;
        }
        String strDa = ((z0) n0.V(list)).f339189c;
        if (!w6.k(strDa)) {
            m2.e("MicroMsg.JsApiGenRedPackageCover", "[-] img path '" + strDa + "' does not exist.", null);
            JsApiGenRedPackageCover.H(this.f369861a, this.f369862b, this.f369863c, dVar, null, 8, null);
            return;
        }
        if (y1.g(strDa)) {
            strDa = ((z) ((u) bv4.n0.c(u.class))).da(strDa, 11);
        }
        o.d(strDa);
        JsApiGenRedPackageCover jsApiGenRedPackageCover = this.f369861a;
        l lVar = this.f369862b;
        String strD = JsApiGenRedPackageCover.D(jsApiGenRedPackageCover, lVar, strDa);
        if (strD == null) {
            JsApiGenRedPackageCover.H(this.f369861a, this.f369862b, this.f369863c, dVar, null, 8, null);
        } else {
            JsApiGenRedPackageCover.E(jsApiGenRedPackageCover, lVar, this.f369863c, b1.d(new oh5.l(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, strD)));
        }
    }
}
