package vk4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.xweb.WebView;
import gj4.w2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import qo4.i2;

/* loaded from: classes6.dex */
public final class k0 extends i2 {

    /* renamed from: d, reason: collision with root package name */
    public String[][] f384018d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f384019e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f384020f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f384021g;

    /* renamed from: i, reason: collision with root package name */
    public boolean f384023i;

    /* renamed from: j, reason: collision with root package name */
    public long f384024j;

    /* renamed from: p, reason: collision with root package name */
    public boolean f384030p;

    /* renamed from: s, reason: collision with root package name */
    public long f384033s;

    /* renamed from: t, reason: collision with root package name */
    public int f384034t;

    /* renamed from: v, reason: collision with root package name */
    public long f384036v;

    /* renamed from: x, reason: collision with root package name */
    public int f384038x;

    /* renamed from: h, reason: collision with root package name */
    public String f384022h = "";

    /* renamed from: k, reason: collision with root package name */
    public final boolean f384025k = true;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedList f384026l = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f384027m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f384028n = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    public String f384029o = "";

    /* renamed from: q, reason: collision with root package name */
    public vj4.n f384031q = vj4.n.f383540e;

    /* renamed from: r, reason: collision with root package name */
    public vj4.r f384032r = vj4.r.f383551e;

    /* renamed from: u, reason: collision with root package name */
    public String f384035u = "";

    /* renamed from: w, reason: collision with root package name */
    public String f384037w = "";

    public final void c(String titles, String data, WebView webview, List list) {
        String strE0;
        kotlin.jvm.internal.o.g(titles, "titles");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(webview, "webview");
        if (w2.a()) {
            String strV = wk5.i0.v(wk5.i0.u(new String(wm5.d.c(a3.f181960a.getAssets().open("jsapi/vconsole_performance.js")), wk5.c.f393260a), "$WF_DATAS$", data, false), "$WF_TITLES$", titles, false, 4, null);
            if (list != null) {
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    oh5.l lVar = (oh5.l) it.next();
                    arrayList.add("{k:'" + ((String) lVar.f319907d) + "', v:'" + wk5.i0.t((String) lVar.f319908e, "'", "\\'", false, 4, null) + "'}");
                }
                strE0 = ph5.n0.e0(arrayList, ",", "[", "]", 0, null, null, 56, null);
            } else {
                strE0 = "[]";
            }
            webview.evaluateJavascript(wk5.i0.v(strV, "$WF_LOG$", strE0, false, 4, null), null);
        }
    }
}
