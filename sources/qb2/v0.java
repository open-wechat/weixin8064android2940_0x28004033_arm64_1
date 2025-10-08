package qb2;

/* loaded from: classes3.dex */
public final class v0 implements i62.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f335005a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f335006b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f335007c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f335008d;

    public v0(e4 e4Var, String str, int i16, di5.p pVar) {
        this.f335005a = e4Var;
        this.f335006b = str;
        this.f335007c = i16;
        this.f335008d = pVar;
    }

    @Override // i62.i
    public void a(int i16, int i17, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f335005a.f334293d, "doDisableComment fail, enable:" + z16 + " username:" + this.f335006b + " errType:" + i16 + " errCode:" + i17, null);
        di5.p pVar = this.f335008d;
        if (pVar != null) {
            pVar.invoke(Boolean.FALSE, Boolean.valueOf(z16));
        }
    }

    @Override // i62.i
    public void b(boolean z16) {
        e4 e4Var = this.f335005a;
        String str = e4Var.f334293d;
        StringBuilder sb6 = new StringBuilder("doDisableComment success, enable:");
        sb6.append(z16);
        sb6.append(" username:");
        String str2 = this.f335006b;
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        int i16 = this.f335007c;
        if (i16 == 2) {
            ((zd2.v0) e4Var.l(zd2.v0.class)).R1.put(str2, Boolean.valueOf(!z16));
        } else if (i16 == 3) {
            ((zd2.v0) e4Var.l(zd2.v0.class)).S1.put(str2, Boolean.valueOf(!z16));
        }
        di5.p pVar = this.f335008d;
        if (pVar != null) {
            pVar.invoke(Boolean.TRUE, Boolean.valueOf(z16));
        }
    }
}
