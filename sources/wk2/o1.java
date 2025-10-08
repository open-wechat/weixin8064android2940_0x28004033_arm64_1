package wk2;

/* loaded from: classes.dex */
public final class o1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ us4.n f393006a;

    public o1(us4.n nVar) {
        this.f393006a = nVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean z16 = fVar != null && fVar.f66520a == 0;
        us4.n nVar = this.f393006a;
        if (z16 && fVar.f66521b == 0) {
            nVar.a(Boolean.TRUE);
        } else {
            StringBuilder sb6 = new StringBuilder("open price failed, errType = ");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
            sb6.append(", errCode = ");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveShoppingViewHolder", sb6.toString(), null);
            nVar.a(Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
