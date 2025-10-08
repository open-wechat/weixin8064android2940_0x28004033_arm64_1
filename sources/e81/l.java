package e81;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.x0;

/* loaded from: classes8.dex */
public class l extends v0 {

    /* renamed from: d */
    public final /* synthetic */ Context f219745d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f219746e;

    public l(m mVar, Context context, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f219745d = context;
        this.f219746e = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        f81.d.b(this.f219745d);
        m.f219747g = false;
        x0.e(this.f219746e.getAppId(), this);
    }
}
