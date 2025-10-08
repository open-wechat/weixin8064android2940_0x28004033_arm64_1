package fu0;

import android.app.Activity;
import android.util.Base64;
import bu0.e1;
import bu0.f1;
import bu0.m2;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import rg0.j1;
import rj.k;
import wq4.bt6;
import wq4.ct6;
import wq4.dt6;
import wq4.ys6;
import wq4.zs6;
import wu0.f;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a */
    public boolean f233624a = false;

    /* renamed from: b */
    public bt6 f233625b;

    public void a(String str) {
        if (this.f233625b != null) {
            return;
        }
        if (!this.f233624a) {
            ys6 ys6Var = new ys6();
            ys6Var.f415504d = 0;
            j1.n().f345592b.g(new m2(str, 2, ys6Var, new e1(new zs6(), str)));
            this.f233624a = true;
        }
        bt6 bt6Var = null;
        try {
            byte[] bArrJ = r4.I("brandService", 1, null).j(f1.a(str, 2, null));
            bt6 bt6Var2 = new bt6();
            bt6Var2.parseFrom(bArrJ);
            bt6Var = bt6Var2;
        } catch (Throwable unused) {
        }
        this.f233625b = bt6Var;
    }

    public void b(Activity activity) {
        String str;
        bt6 bt6Var = this.f233625b;
        if (bt6Var == null) {
            return;
        }
        int i16 = bt6Var.f395912d;
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            dt6 dt6Var = bt6Var.f395914f;
            WXWebpageObject wXWebpageObject = new WXWebpageObject();
            wXWebpageObject.webpageUrl = dt6Var.f397630d;
            WXMediaMessage wXMediaMessage = new WXMediaMessage(wXWebpageObject);
            wXMediaMessage.title = dt6Var.f397632f;
            wXMediaMessage.description = dt6Var.f397633g;
            try {
                wXMediaMessage.thumbData = Base64.decode(dt6Var.f397631e.f181696a, 0);
            } catch (Throwable unused) {
            }
            SendMessageToWX.Req req = new SendMessageToWX.Req();
            req.transaction = "com.tencent.wework.webpage";
            req.message = wXMediaMessage;
            req.scene = 0;
            b.b(activity, req);
            return;
        }
        ct6 ct6Var = bt6Var.f395913e;
        if (ct6Var == null) {
            return;
        }
        String str2 = ct6Var.f396771d;
        if (x8.K0(str2)) {
            str = null;
        } else {
            str = py2.a.b() + k.g(str2.getBytes());
        }
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenSdkBridge", "doSendImage bad img_url=" + ct6Var.f396771d, null);
            return;
        }
        f fVar = new f();
        fVar.f417285f = str;
        fVar.f417281b = true;
        fVar.f417280a = true;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenSdkBridge", "doSendImage fullPath=%s", str);
        vu0.a.b().d(ct6Var.f396771d, fVar.a(), new a(str, new WeakReference(activity)));
    }
}
