package lb1;

/* loaded from: classes3.dex */
public final class o implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f297232a;

    public o(di5.l lVar) {
        this.f297232a = lVar;
    }

    @Override // e65.e
    public final void a(Object obj) {
        if (obj instanceof Exception) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.FULL.CgiPhoneNumber", "CgiSendVerifyCode " + ((Exception) obj).getMessage(), null);
        }
        di5.l lVar = this.f297232a;
        if (lVar != null) {
            lVar.invoke(null);
        }
    }
}
