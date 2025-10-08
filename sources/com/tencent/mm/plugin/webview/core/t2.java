package com.tencent.mm.plugin.webview.core;

import android.net.Uri;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes6.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f171954d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(c3 c3Var) {
        super(0);
        this.f171954d = c3Var;
    }

    @Override // di5.a
    public Object invoke() throws UnsupportedEncodingException {
        vk4.k0 performanceHelper;
        String str;
        String str2;
        String strD;
        oh5.l[] lVarArr;
        c3 c3Var = this.f171954d;
        Iterator it = c3Var.Y.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            performanceHelper = c3Var.U;
            if (!zHasNext) {
                break;
            }
            d3 d3Var = (d3) it.next();
            if (d3Var instanceof e3) {
                ((e3) d3Var).s(performanceHelper);
            }
        }
        if (!c3Var.f171902l.f270546n) {
            oh5.g gVar = vj4.s.f383556a;
            kotlin.jvm.internal.o.g(performanceHelper, "performanceHelper");
            MMWebView webView = c3Var.f171880a;
            kotlin.jvm.internal.o.g(webView, "webView");
            long j16 = performanceHelper.f384033s;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(Uri.parse(performanceHelper.f384029o).getHost());
            sb6.append(",");
            sb6.append(eo.r0.b(performanceHelper.f384029o, ProtocolPackage.ServerEncoding));
            sb6.append(",");
            sb6.append((performanceHelper.f384023i ? 1 : 0) | (performanceHelper.f384019e ? 2 : 0) | (performanceHelper.f384025k ? 4 : 0));
            sb6.append(",");
            eo.r0.b(performanceHelper.f384029o, ProtocolPackage.ServerEncoding);
            boolean z16 = performanceHelper.f384021g;
            LinkedList linkedList = performanceHelper.f384026l;
            int i16 = linkedList.size() <= 0 ? 0 : 2;
            LinkedList linkedList2 = performanceHelper.f384027m;
            sb6.append((z16 ? 1 : 0) | i16 | (linkedList2.size() <= 0 ? 0 : 4));
            sb6.append(",");
            sb6.append(performanceHelper.f384020f ? 1 : 0);
            sb6.append(",");
            sb6.append(performanceHelper.f384034t);
            sb6.append(",");
            sb6.append(eo.r0.b(performanceHelper.f384037w, ProtocolPackage.ServerEncoding));
            sb6.append(",,,,0,");
            sb6.append(vj4.s.d("pageAppear", performanceHelper, j16));
            sb6.append(vj4.s.d("onWebViewCreateStart", performanceHelper, j16));
            sb6.append(vj4.s.d("onWebViewCreateEnd", performanceHelper, j16));
            sb6.append(vj4.s.d("getA8KeyStart", performanceHelper, j16));
            sb6.append(vj4.s.d("getA8KeyEnd", performanceHelper, j16));
            sb6.append(vj4.s.d("clientLoadUrl", performanceHelper, j16));
            sb6.append(vj4.s.d("navigationStart", performanceHelper, j16));
            sb6.append(vj4.s.d("domainLookupStart", performanceHelper, j16));
            sb6.append(vj4.s.d("domainLookupEnd", performanceHelper, j16));
            sb6.append(vj4.s.d("connectStart", performanceHelper, j16));
            sb6.append(vj4.s.d("connectEnd", performanceHelper, j16));
            sb6.append(vj4.s.d("responseStart", performanceHelper, j16));
            sb6.append(vj4.s.d("responseEnd", performanceHelper, j16));
            if (performanceHelper.f384023i) {
                StringBuilder sb7 = new StringBuilder();
                str = "domainLookupStart";
                str2 = "domainLookupEnd";
                sb7.append(performanceHelper.f384024j - j16);
                sb7.append(',');
                strD = sb7.toString();
            } else {
                str = "domainLookupStart";
                str2 = "domainLookupEnd";
                strD = vj4.s.d("domLoading", performanceHelper, j16);
            }
            sb6.append(strD);
            sb6.append(vj4.s.d("domInteractive", performanceHelper, j16));
            sb6.append(vj4.s.d("domContentLoadedEventStart", performanceHelper, j16));
            sb6.append(vj4.s.d("domContentLoadedEventEnd", performanceHelper, j16));
            sb6.append(vj4.s.d("loadEventStart", performanceHelper, j16));
            sb6.append(vj4.s.d("loadEventEnd", performanceHelper, j16));
            sb6.append(vj4.s.d("onTryBindServiceStart", performanceHelper, j16));
            sb6.append(vj4.s.d("onPostBindedEnd", performanceHelper, j16));
            sb6.append(vj4.s.d("onCreate", performanceHelper, j16));
            sb6.append(vj4.s.d("onUIInitEnd", performanceHelper, j16));
            sb6.append("0,0,0,0,0,0,0,");
            sb6.append(vj4.s.d("onPostBindedStart", performanceHelper, j16));
            sb6.append(vj4.s.d("firstContentfulPaint", performanceHelper, j16));
            if (performanceHelper.f384032r == vj4.r.f383551e) {
                performanceHelper.f384032r = vj4.s.b();
            }
            sb6.append(performanceHelper.f384032r.f383555d);
            sb6.append(",");
            sb6.append(performanceHelper.f384038x);
            sb6.append(",");
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.kvStat(19471, string);
            boolean z17 = performanceHelper.f384019e;
            boolean z18 = performanceHelper.f384020f;
            if (z17) {
                g0Var.B(1200L, 2L, 1L);
            }
            if (z18) {
                g0Var.B(1200L, 3L, 1L);
            }
            vj4.s.i(performanceHelper.f384034t, performanceHelper.f384029o, (240 & 4) != 0 ? false : false, (240 & 8) != 0 ? false : true, (240 & 16) != 0 ? false : performanceHelper.f384019e, (240 & 32) != 0 ? false : performanceHelper.f384020f, (240 & 64) != 0 ? false : performanceHelper.f384021g, (240 & 128) == 0 ? false : false);
            if (gj4.w2.a()) {
                long j17 = performanceHelper.f384033s;
                ArrayList arrayList = new ArrayList();
                arrayList.add(0L);
                arrayList.add(Long.valueOf(vj4.s.a("pageAppear", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("onWebViewCreateStart", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("onWebViewCreateEnd", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("getA8KeyStart", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("getA8KeyEnd", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("clientLoadUrl", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("navigationStart", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a(str, performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a(str2, performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("connectStart", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("connectEnd", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("responseStart", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("responseEnd", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("domLoading", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("domInteractive", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("onTryBindServiceStart", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("onPostBindedEnd", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("onCreate", performanceHelper, j17)));
                arrayList.add(Long.valueOf(vj4.s.a("onUIInitEnd", performanceHelper, j17)));
                long jA = vj4.s.a("firstContentfulPaint", performanceHelper, j17);
                if (jA <= 0) {
                    arrayList.add(0L);
                    arrayList.add(0L);
                } else {
                    arrayList.add(Long.valueOf(vj4.s.a("fetchStart", performanceHelper, j17)));
                    arrayList.add(Long.valueOf(jA));
                }
                String str3 = "[" + ph5.n0.e0(ph5.n0.I0(arrayList, 22), null, null, null, 0, null, null, 63, null) + ']';
                String[][] strArr = performanceHelper.f384018d;
                if (strArr != null) {
                    ArrayList arrayList2 = new ArrayList(strArr.length);
                    for (String[] strArr2 : strArr) {
                        arrayList2.add(new oh5.l(strArr2[0], strArr2[1]));
                    }
                    lVarArr = (oh5.l[]) arrayList2.toArray(new oh5.l[0]);
                } else {
                    lVarArr = null;
                }
                kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0(11);
                l0Var.a(new oh5.l("section", "GetA8Key"));
                l0Var.a(new oh5.l("preGetA8Key", String.valueOf(performanceHelper.f384019e)));
                l0Var.a(new oh5.l("preDns", String.valueOf(performanceHelper.f384020f)));
                if (lVarArr == null) {
                    lVarArr = new oh5.l[0];
                }
                l0Var.b(lVarArr);
                l0Var.a(new oh5.l("section", "Prefetch"));
                l0Var.a(new oh5.l("prefetch", String.valueOf(performanceHelper.f384021g)));
                l0Var.a(new oh5.l("prefetchId", performanceHelper.f384022h));
                l0Var.a(new oh5.l("prefetchJS", ph5.n0.e0(linkedList, "<br/>", null, null, 0, null, null, 62, null)));
                l0Var.a(new oh5.l("prefetchCSS", ph5.n0.e0(linkedList2, "<br/>", null, null, 0, null, null, 62, null)));
                l0Var.a(new oh5.l("section", "Prefetch Headers"));
                HashMap map = performanceHelper.f384028n;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    String str4 = (String) entry.getKey();
                    String lowerCase = wk5.n0.q0(str4).toString().toLowerCase();
                    kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                    if (wk5.i0.w(lowerCase, "x-wx-", false)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                l0Var.b(ph5.e1.t(linkedHashMap).toArray(new oh5.l[0]));
                performanceHelper.c("['PageAppear', 'WebView', 'GetA8key', 'ClientLoadToNavStart', 'DomainLookUp', 'ConnectStart', 'Response', 'DomLoadingToInteractive', 'Invoker', 'WebViewUICreate', 'FCPToFetchStart']", str3, webView, ph5.c0.i(l0Var.d(new oh5.l[l0Var.c()])));
            }
        }
        return oh5.f0.f319900a;
    }
}
