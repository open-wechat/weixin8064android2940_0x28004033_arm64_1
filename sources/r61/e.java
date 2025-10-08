package r61;

/* loaded from: classes8.dex */
public final class e implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f342754a;

    public e(di5.p pVar) {
        this.f342754a = pVar;
    }

    @Override // e65.e
    public final void a(Object obj) {
        boolean z16 = obj instanceof com.tencent.mm.plugin.appbrand.networking.p;
        di5.p pVar = this.f342754a;
        if (z16) {
            pVar.invoke(Boolean.FALSE, obj);
        } else if (obj instanceof Throwable) {
            pVar.invoke(Boolean.FALSE, new com.tencent.mm.plugin.appbrand.networking.p(com.tencent.mm.plugin.appbrand.networking.o.SEND, 0, ((Throwable) obj).getMessage(), null));
        } else {
            pVar.invoke(Boolean.FALSE, new com.tencent.mm.plugin.appbrand.networking.p(com.tencent.mm.plugin.appbrand.networking.o.SEND, 0, obj != null ? obj.toString() : null, null));
        }
    }
}
