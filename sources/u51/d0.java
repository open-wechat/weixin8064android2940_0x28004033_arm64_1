package u51;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes.dex */
public class d0 implements mq4.q {

    /* renamed from: a */
    public final /* synthetic */ t8 f370010a;

    /* renamed from: b */
    public final /* synthetic */ int f370011b;

    /* renamed from: c */
    public final /* synthetic */ f0 f370012c;

    public d0(f0 f0Var, t8 t8Var, int i16) {
        this.f370012c = f0Var;
        this.f370010a = t8Var;
        this.f370011b = i16;
    }

    @Override // mq4.q
    public void a(String str) {
        m2.j("MicroMsg.JsApiSecureTunnel", "secureTunnel callback fail", null);
        HashMap map = new HashMap();
        map.put("err_desc", str);
        this.f370010a.a(this.f370011b, this.f370012c.r("fail", map));
    }

    @Override // mq4.q
    public void onSuccess(String str) {
        m2.j("MicroMsg.JsApiSecureTunnel", "secureTunnel callback success: %s", str);
        HashMap map = new HashMap();
        map.put("respbuf", str);
        this.f370010a.a(this.f370011b, this.f370012c.r("ok", map));
    }
}
