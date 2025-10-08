package j52;

/* loaded from: classes.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f277309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f277310e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.s f277311f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(int i16, long j16, com.tencent.mm.plugin.lite.s sVar) {
        super(1);
        this.f277309d = i16;
        this.f277310e = j16;
        this.f277311f = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        lf0.g gVar = new lf0.g();
        gVar.r("statusChanged", zBooleanValue);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        StringBuilder sb6 = new StringBuilder("[openCancelReplayPage] callback jsonStr:");
        sb6.append(string);
        sb6.append(" callbackId:");
        int i16 = this.f277309d;
        sb6.append(i16);
        sb6.append(" instanceId:");
        long j16 = this.f277310e;
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", sb6.toString(), null);
        this.f277311f.c(j16, i16, string);
        return oh5.f0.f319900a;
    }
}
