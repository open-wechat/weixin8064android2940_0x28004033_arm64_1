package g81;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public final class m implements g {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f236727a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f236728b;

    public m(g gVar) {
        this.f236728b = gVar;
    }

    @Override // g81.g
    public void a() {
        if (this.f236727a.compareAndSet(false, true)) {
            this.f236728b.a();
        } else {
            m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "onConnectSuccess, already call", null);
        }
    }

    @Override // g81.g
    public void b(String str) {
        if (this.f236727a.compareAndSet(false, true)) {
            this.f236728b.b(str);
        } else {
            m2.j("MicroMsg.AppBrand.WifiConnector29Impl", "onConnectFailure, already call", null);
        }
    }
}
