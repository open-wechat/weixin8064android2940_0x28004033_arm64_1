package vh4;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.websearch.jsapi.OpenWXSearchHalfPageJSApi$ResponseWrapper;
import com.tencent.mm.plugin.websearch.t0;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import java.util.Map;
import mh4.l2;
import mh4.p0;
import ph5.c1;
import xb0.p3;
import yb0.a3;
import yb0.n3;

/* loaded from: classes.dex */
public final class t implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f381865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f381866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f381867f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f381868g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f381869h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f381870i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f381871m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Intent f381872n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ gj4.j f381873o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ double f381874p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f381875q;

    public t(String str, int i16, String str2, int i17, String str3, int i18, boolean z16, Intent intent, gj4.j jVar, double d16, boolean z17) {
        this.f381865d = str;
        this.f381866e = i16;
        this.f381867f = str2;
        this.f381868g = i17;
        this.f381869h = str3;
        this.f381870i = i18;
        this.f381871m = z16;
        this.f381872n = intent;
        this.f381873o = jVar;
        this.f381874p = d16;
        this.f381875q = z17;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        String strB;
        String str = this.f381865d;
        Map mapR = c1.r(((OpenWXSearchHalfPageJSApi$ResponseWrapper) obj).f171553d);
        try {
            strB = r0.b(str, ProtocolPackage.ServerEncoding);
        } catch (Throwable unused) {
            strB = str;
        }
        if (strB == null) {
            strB = "";
        }
        mapR.put("query", strB);
        mapR.put("isHalfScreen", "1");
        int i16 = this.f381866e;
        String strF = l2.f(i16);
        kotlin.jvm.internal.o.d(strF);
        mapR.put("sessionId", strF);
        String strA = r0.a(this.f381867f);
        kotlin.jvm.internal.o.f(strA, "encode(...)");
        mapR.put("thirdExtParam", strA);
        String strF2 = ((com.tencent.mm.plugin.websearch.d0) ((t0) ((mh4.t0) n0.c(mh4.t0.class))).Ca()).f(p0.MP, this.f381866e, this.f381868g, strF, strF, this.f381865d, null, this.f381869h);
        if (strF2 != null) {
            mapR.put("pRequestId", strF2);
        }
        boolean z16 = this.f381870i == 0;
        boolean z17 = this.f381871m;
        if (z17 && !z16) {
            Boolean bool = Boolean.TRUE;
            String strA2 = r0.a(String.valueOf(yh.l0.a(c1.j(new oh5.l("hideNavBar", bool), new oh5.l("hideSearchBar", bool)))));
            kotlin.jvm.internal.o.f(strA2, "encode(...)");
            mapR.put("extParams", strA2);
        }
        Intent intent = this.f381872n;
        intent.putExtra("ftsQuery", str);
        intent.putExtra("sessionId", strF);
        intent.putExtra("rawUrl", l2.e(mapR, 0));
        intent.putExtra("ftsbizscene", i16);
        intent.putExtra("key_search_icon_and_hint_fix_default", true);
        intent.putExtra("ftsInitToSearch", true);
        boolean z18 = !z16;
        intent.putExtra("hideSearchCancel", z18);
        intent.putExtra("hideSearchInput", z18);
        if (!z16) {
            intent.putExtra("key_back_btn_type", 2);
            intent.putExtra("hideSearchTitle", true);
        }
        ((p3) ((a3) n0.c(a3.class))).da(new n3(this.f381873o.f247396a, intent, false, this.f381874p, (this.f381875q && z16) || z17, null, null, false, 224, null));
    }
}
