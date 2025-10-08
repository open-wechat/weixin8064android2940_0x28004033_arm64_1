package jh4;

import android.util.Base64;
import android.webkit.JavascriptInterface;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.z2;
import java.nio.charset.Charset;
import wq4.hd;
import wq4.id;
import wq4.xw6;
import wq4.yw6;

/* loaded from: classes6.dex */
public final class q extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r context) {
        super("wxJsEngineClient", context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @JavascriptInterface
    public final void cgi(int i16, String cgiUrl, String reqProtoBuf, String callback) {
        kotlin.jvm.internal.o.g(cgiUrl, "cgiUrl");
        kotlin.jvm.internal.o.g(reqProtoBuf, "reqProtoBuf");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (((r) this.f280076b).y(i16, cgiUrl)) {
            String str = this.f280077c;
            m2.j(str, "do cgi cmdId=" + i16 + ", cgiUrl=" + cgiUrl, null);
            try {
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                Charset charsetForName = Charset.forName(rv.f32703b);
                kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
                byte[] bytes = reqProtoBuf.getBytes(charsetForName);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                lVar.f66574a = new hd(Base64.decode(bytes, 2));
                lVar.f66575b = new id();
                lVar.f66576c = cgiUrl;
                lVar.f66577d = i16;
                c3.d(lVar.a(), new o(this, i16, callback), false);
            } catch (Exception e16) {
                m2.n(str, e16, "do cgi", new Object[0]);
            }
        }
    }

    @JavascriptInterface
    public final void commonCgi(String request, String callback) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j(this.f280077c, "[TRACE_VIDEO_PRELOAD] jsapi cgi", null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new xw6();
        lVar.f66575b = new yw6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/appmsg/web_comm_prefetch";
        lVar.f66577d = 4924;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.WebCommPrefetchReq");
        ((xw6) fVar).f414705d = request;
        c3.d(oVarA, new p(this, callback), false);
    }

    @JavascriptInterface
    public final int getBasePkgVersion() {
        int iJ = ((r) this.f280076b).J();
        m2.j(this.f280077c, "getBasePkgVersion = " + iJ, null);
        return iJ;
    }

    @JavascriptInterface
    public final int getBizPkgVersion() {
        int iR = ((r) this.f280076b).R();
        m2.j(this.f280077c, "getBizPkgVersion = " + iR, null);
        return iR;
    }

    @JavascriptInterface
    public final String getLocalData(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        return ((r) this.f280076b).getLocalData(key);
    }

    @JavascriptInterface
    public final void invoke(String func, String message, String callback) {
        kotlin.jvm.internal.o.g(func, "func");
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(callback, "callback");
        b bVar = this.f280076b;
        ((r) bVar).s().d(z2.c(func, message, callback), new n(this, callback));
        ((r) bVar).N(func, message);
    }

    @JavascriptInterface
    public final void setLocalData(String key, String data) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(data, "data");
        ((r) this.f280076b).setLocalData(key, data);
    }
}
