package g94;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mh4.l2;
import mh4.o1;
import rg0.j1;
import wq4.de5;
import wq4.ja6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class t {

    /* renamed from: b */
    public final Map f236898b = new ConcurrentHashMap();

    /* renamed from: a */
    public final q3 f236897a = new q(this, "TopStoryReportExposeTask");

    public void a(ja6 ja6Var, ma6 ma6Var, int i16, int i17, String str) {
        StringBuilder sb6 = new StringBuilder("");
        try {
            sb6.append("scene=");
            sb6.append(ja6Var.f402224i);
            sb6.append("&");
            sb6.append("businesstype=3");
            sb6.append("&");
            sb6.append("mediatype=2");
            sb6.append("&");
            sb6.append("docid=");
            sb6.append(ma6Var.G);
            sb6.append("&");
            sb6.append("typepos=");
            sb6.append("0");
            sb6.append("&");
            sb6.append("docpos=");
            sb6.append(i16 + 1);
            sb6.append("&");
            sb6.append("searchid=");
            sb6.append(ja6Var.f402225m);
            sb6.append("&");
            sb6.append("ishomepage=");
            sb6.append(0);
            sb6.append("&rec_category=");
            sb6.append(ma6Var.f404818v);
            sb6.append("&");
            sb6.append("timestamp=");
            sb6.append(System.currentTimeMillis());
            sb6.append("&");
            sb6.append("clicktype=");
            sb6.append(i17);
            sb6.append("&");
            sb6.append("clickcontent=");
            try {
                sb6.append(r0.b(str, ProtocolPackage.ServerEncoding));
            } catch (Exception unused) {
            }
            sb6.append("&");
            sb6.append("clicksource=");
            sb6.append("4");
            sb6.append("&");
            sb6.append("sceneactiontype=");
            sb6.append(1);
            sb6.append("&");
            sb6.append("query=");
            try {
                sb6.append(r0.b(ja6Var.f402226n, ProtocolPackage.ServerEncoding));
            } catch (Exception unused2) {
            }
            sb6.append("&");
            sb6.append("resulttype=");
            sb6.append(ma6Var.H);
            sb6.append("&");
            sb6.append("sessionid=");
            sb6.append(l2.f(ja6Var.f402224i));
            sb6.append("&");
            sb6.append("expand=");
            try {
                sb6.append(r0.b(ma6Var.f404820x, ProtocolPackage.ServerEncoding));
            } catch (Exception unused3) {
            }
            sb6.append("&");
            sb6.append("title=");
            try {
                sb6.append(r0.b(ma6Var.f404802d, ProtocolPackage.ServerEncoding));
            } catch (Exception unused4) {
            }
            sb6.append("&");
            sb6.append("nettype=");
            if (w4.y(a3.f181960a)) {
                sb6.append("wifi");
            } else if (w4.q(a3.f181960a)) {
                sb6.append("4g");
            } else {
                sb6.append("3g");
            }
            sb6.append("&");
            sb6.append("itemtype=");
            sb6.append(ma6Var.A);
        } catch (Exception unused5) {
        }
        String string = sb6.toString();
        if (x8.K0(string)) {
            return;
        }
        de5 de5Var = new de5();
        de5Var.f397325t = string;
        m2.j("MicroMsg.TopStory.TopStoryReporterImpl", "do12721ClickVideoReport %s", string);
        j1.d().g(new o1(de5Var));
    }
}
