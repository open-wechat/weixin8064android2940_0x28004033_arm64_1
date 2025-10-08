package t51;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f361571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8 f361572e;

    public o(String str, t8 t8Var) {
        this.f361571d = str;
        this.f361572e = t8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.NativeToWxa", "onNativePostData, in appbrand process, event on native post data", null);
        a aVar = new a();
        aVar.f76779f = this.f361571d;
        aVar.u(this.f361572e);
        aVar.m();
    }
}
