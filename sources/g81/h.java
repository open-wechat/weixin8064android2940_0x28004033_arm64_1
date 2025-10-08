package g81;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.h0;

/* loaded from: classes11.dex */
public final class h implements f81.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f236700a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f236701b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f236702c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f236703d;

    public h(String str, String str2, h0 h0Var, m mVar) {
        this.f236700a = str;
        this.f236701b = str2;
        this.f236702c = h0Var;
        this.f236703d = mVar;
    }

    @Override // f81.c
    public void a(f81.h wiFiItem) {
        kotlin.jvm.internal.o.g(wiFiItem, "wiFiItem");
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "onConnect#sysListener", null);
    }

    @Override // f81.c
    public void b(f81.h wiFiItem) {
        kotlin.jvm.internal.o.g(wiFiItem, "wiFiItem");
        m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "onConnectAcceptIncomplete#sysListener", null);
        if (x8.D0(this.f236700a, wiFiItem.f227187a)) {
            String str = this.f236701b;
            if ((str.length() == 0) || x8.D0(str, wiFiItem.f227188b)) {
                m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "onConnectInternal#sysListener, match", null);
                de5.c cVar = (de5.c) this.f236702c.f292782d;
                if (cVar != null) {
                    cVar.cancel(true);
                }
                f81.d.c(this);
                this.f236703d.a();
            }
        }
    }

    @Override // f81.c
    public void h() {
    }
}
