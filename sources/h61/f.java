package h61;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class f implements e65.e {

    /* renamed from: a */
    public final /* synthetic */ x f259225a;

    /* renamed from: b */
    public final /* synthetic */ int f259226b;

    /* renamed from: c */
    public final /* synthetic */ h f259227c;

    public f(h hVar, x xVar, int i16) {
        this.f259227c = hVar;
        this.f259225a = xVar;
        this.f259226b = i16;
    }

    @Override // e65.e
    public void a(Object obj) {
        m2.e("Luggage.JsApiReportPageData", "reportwxaappexpose cgi failed, message = %s", obj);
        this.f259225a.a(this.f259226b, this.f259227c.o("fail:cgi fail"));
    }
}
