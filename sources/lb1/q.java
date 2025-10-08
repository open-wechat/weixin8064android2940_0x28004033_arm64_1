package lb1;

/* loaded from: classes3.dex */
public final class q implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f297248a;

    public q(di5.l lVar) {
        this.f297248a = lVar;
    }

    @Override // e65.e
    public final void a(Object obj) {
        if (obj instanceof Exception) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.FULL.CgiPhoneNumber", "CgiSendVerifyCodeWxaPhone " + ((Exception) obj).getMessage(), null);
        }
        di5.l lVar = this.f297248a;
        if (lVar != null) {
            lVar.invoke(null);
        }
    }
}
