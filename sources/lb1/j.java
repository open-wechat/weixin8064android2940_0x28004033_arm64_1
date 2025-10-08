package lb1;

/* loaded from: classes3.dex */
public final class j implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f297156a;

    public j(di5.l lVar) {
        this.f297156a = lVar;
    }

    @Override // e65.e
    public final void a(Object obj) {
        if (obj instanceof Exception) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.FULL.CgiPhoneNumber", "CgiCheckVerifyCodeWxaPhone " + ((Exception) obj).getMessage(), null);
        }
        di5.l lVar = this.f297156a;
        if (lVar != null) {
            lVar.invoke(null);
        }
    }
}
