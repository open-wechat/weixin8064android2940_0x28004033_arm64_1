package g81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class c implements g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f236686a;

    public c(e eVar) {
        this.f236686a = eVar;
    }

    @Override // g81.g
    public void a() {
        m2.j("MicroMsg.WiFiConnector", "connect, onConnectSuccess", null);
        this.f236686a.b(true, "");
    }

    @Override // g81.g
    public void b(String str) {
        m2.j("MicroMsg.WiFiConnector", "connect, onConnectFailure", null);
        this.f236686a.b(false, str);
    }
}
