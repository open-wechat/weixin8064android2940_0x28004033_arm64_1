package g81;

import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.c0;

/* loaded from: classes11.dex */
public final class n extends v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f236729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f236730e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f236731f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f236732g;

    public n(c0 c0Var, di5.a aVar, g gVar, String str) {
        this.f236729d = c0Var;
        this.f236730e = aVar;
        this.f236731f = gVar;
        this.f236732g = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        super.g();
        if (this.f236729d.f292771d) {
            x0.e(this.f236732g, this);
            return;
        }
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "tryKeepConnectedWifi, onActivityResult not call", null);
        this.f236730e.invoke();
        g.c(this.f236731f, null, 1, null);
    }
}
