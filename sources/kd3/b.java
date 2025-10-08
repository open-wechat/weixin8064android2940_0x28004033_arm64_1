package kd3;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.w6;
import nt0.x7;
import nt0.z7;

/* loaded from: classes3.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f288508d;

    /* renamed from: e */
    public final /* synthetic */ String f288509e;

    public b(c cVar, String str) {
        this.f288508d = cVar;
        this.f288509e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar = this.f288508d;
        cVar.getClass();
        m2.j("MicroMsg.CoverSubscribeNotifyMsgInterceptor", "require sync contact", null);
        z7 z7VarA = x7.a();
        ((w6) z7VarA).a(this.f288509e, "", new a(cVar));
    }
}
