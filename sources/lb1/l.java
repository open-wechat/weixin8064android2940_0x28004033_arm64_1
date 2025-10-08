package lb1;

/* loaded from: classes3.dex */
public final class l implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.r f297213a;

    public l(di5.r rVar) {
        this.f297213a = rVar;
    }

    @Override // e65.e
    public final void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.e("Luggage.FULL.CgiPhoneNumber", "getPhoneNumber fail", null);
        if (obj instanceof Exception) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.FULL.CgiPhoneNumber", "CgiGetAllPhone " + ((Exception) obj).getMessage(), null);
        }
        di5.r rVar = this.f297213a;
        if (rVar != null) {
            rVar.E(Boolean.FALSE, "cgi fail", null, null);
        }
    }
}
