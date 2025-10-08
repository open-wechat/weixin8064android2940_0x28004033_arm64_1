package kd3;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.y7;

/* loaded from: classes3.dex */
public final class a implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f288507a;

    public a(c cVar) {
        this.f288507a = cVar;
    }

    @Override // nt0.y7
    public final void a(String username, boolean z16) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f288507a.getClass();
        c cVar = this.f288507a;
        synchronized ("MicroMsg.CoverSubscribeNotifyMsgInterceptor") {
            cVar.getClass();
            m2.j("MicroMsg.CoverSubscribeNotifyMsgInterceptor", "sync contact finished, username: " + username + ", succ: " + z16, null);
            cVar.f288510d.remove(username);
        }
    }
}
