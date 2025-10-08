package rj4;

import android.content.Context;
import android.os.Message;
import android.webkit.JavascriptInterface;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import gj4.d3;
import gj4.x2;
import gj4.y2;
import gj4.z2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import rd5.t0;

/* loaded from: classes6.dex */
public final class q implements gj4.g {

    /* renamed from: a, reason: collision with root package name */
    public final gj4.i f346638a;

    /* renamed from: b, reason: collision with root package name */
    public final JsapiPermissionWrapper f346639b;

    /* renamed from: c, reason: collision with root package name */
    public final MMWebView f346640c;

    /* renamed from: d, reason: collision with root package name */
    public q3 f346641d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f346642e;

    /* renamed from: f, reason: collision with root package name */
    public final List f346643f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f346644g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f346645h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f346646i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f346647j;

    /* renamed from: k, reason: collision with root package name */
    public String f346648k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f346649l;

    static {
        new k(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public q(gj4.i r5, com.tencent.mm.protocal.JsapiPermissionWrapper r6, com.tencent.mm.ui.widget.MMWebView r7) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rj4.q.<init>(gj4.i, com.tencent.mm.protocal.JsapiPermissionWrapper, com.tencent.mm.ui.widget.MMWebView):void");
    }

    public static final void a(q qVar) {
        Context context;
        boolean z16;
        List list = qVar.f346643f;
        if (((ArrayList) list).isEmpty()) {
            m2.j("MicroMsg.WebPrefetcherJsApiHandler", "dealMsgQueue fail, resultValueList is empty", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("dealMsgQueue, pre msgList = ");
        LinkedList linkedList = qVar.f346644g;
        sb6.append(linkedList.size());
        m2.j("MicroMsg.WebPrefetcherJsApiHandler", sb6.toString(), null);
        try {
            List listB = z2.b((String) ((ArrayList) list).remove(0), qVar.f346647j, qVar.f346648k);
            if (!x8.L0(listB)) {
                linkedList.addAll(listB);
                m2.j("MicroMsg.WebPrefetcherJsApiHandler", "dealMsgQueue now msg list size : %d", Integer.valueOf(linkedList.size()));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WebPrefetcherJsApiHandler", e16, "dealMsgQueue exception", new Object[0]);
        }
        m2.j("MicroMsg.WebPrefetcherJsApiHandler", "dealMsgQueue, post msgList = " + linkedList.size(), null);
        do {
            if (linkedList.isEmpty()) {
                m2.j("MicroMsg.WebPrefetcherJsApiHandler", "dealNextMsg stop, msgList is empty", null);
            } else {
                m2.j("MicroMsg.WebPrefetcherJsApiHandler", "dealNextMsg size: %s", Integer.valueOf(linkedList.size()));
                y2 y2Var = (y2) linkedList.remove(0);
                if (y2Var != null) {
                    MMWebView mMWebView = qVar.f346640c;
                    if (mMWebView == null || (context = mMWebView.getContext()) == null) {
                        context = a3.f181960a;
                    }
                    Context context2 = context;
                    kotlin.jvm.internal.o.d(context2);
                    JsapiPermissionWrapper jsapiPermissionWrapper = qVar.f346639b;
                    if (jsapiPermissionWrapper == null) {
                        jsapiPermissionWrapper = y2Var.f247561f;
                    }
                    gj4.j jVar = new gj4.j(context2, jsapiPermissionWrapper, null, qVar, qVar.f346640c);
                    d3 d3Var = d3.f247364a;
                    gj4.i jsApiPool = qVar.f346638a;
                    kotlin.jvm.internal.o.g(jsApiPool, "jsApiPool");
                    if (jsApiPool.b(jVar, y2Var) && jsApiPool.a(jVar, y2Var)) {
                        z16 = true;
                    }
                }
            }
            z16 = false;
        } while (z16);
        q3 q3Var = qVar.f346641d;
        if (q3Var != null) {
            q3Var.post(new l(qVar));
        }
    }

    @Override // gj4.f
    public void _getAllHosts(String str) {
    }

    @JavascriptInterface
    public final String _getDgtVerifyRandomStr() {
        boolean z16 = this.f346646i;
        m2.j("MicroMsg.WebPrefetcherJsApiHandler", "_getDgtVerifyRandomStr canUpdateRandomStr: %s, canGet: %s, randomStr: %s", Boolean.valueOf(z16), Boolean.valueOf(this.f346649l), this.f346648k);
        if (z16 && !this.f346649l) {
            return "";
        }
        this.f346649l = false;
        return this.f346648k;
    }

    @Override // gj4.f
    public void _getHtmlContent(String str) {
    }

    @JavascriptInterface
    public final boolean _isDgtVerifyEnabled() {
        return this.f346647j;
    }

    @Override // gj4.f
    public void _ready(boolean z16) {
    }

    @Override // gj4.f
    @JavascriptInterface
    public void _sendMessage(String str) {
        if (this.f346641d == null) {
            m2.e("MicroMsg.WebPrefetcherJsApiHandler", "_sendMessage msgQueueHandler err", null);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = str;
        q3 q3Var = this.f346641d;
        if (q3Var != null) {
            q3Var.sendMessage(messageObtain);
        }
    }

    @Override // gj4.e
    public void c(String str, String str2, Map map) {
        if (!(str == null || str.length() == 0)) {
            if (!(str == null || str.length() == 0)) {
                HashMap map2 = new HashMap();
                map2.put("errMsg", str2 == null ? "" : str2);
                if (!(map == null || map.isEmpty())) {
                    m2.j("MicroMsg.WebPrefetcherJsApiHandler", "doCallback, retValue size: " + map.size() + ' ', null);
                    map2.putAll(map);
                }
                String strA = x2.a(str, map2, this.f346647j, this.f346648k);
                m2.j("MicroMsg.WebPrefetcherJsApiHandler", "doCallback, ret = " + str2 + ", cb = " + strA, null);
                if (strA == null || this.f346640c == null) {
                    return;
                }
                n nVar = new n(this, strA);
                if (x3.e()) {
                    nVar.run();
                    return;
                } else {
                    ((t0) t0.f344539d).B(nVar);
                    return;
                }
            }
        }
        m2.e("MicroMsg.WebPrefetcherJsApiHandler", "doCallback, invalid args, ret = " + str2, null);
    }

    @Override // gj4.g
    public gj4.i f() {
        return this.f346638a;
    }

    @Override // gj4.g
    public int getBinderID() {
        return 0;
    }
}
