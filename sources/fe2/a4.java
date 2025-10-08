package fe2;

/* loaded from: classes3.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228022d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(l5 l5Var) {
        super(1);
        this.f228022d = l5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        l5 l5Var = this.f228022d;
        com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "postCloseLinkMsgWithRetry: " + zBooleanValue, null);
        if (zBooleanValue && ((zd2.x0) l5Var.c(zd2.x0.class)).N3()) {
            com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "checkClearSingSong clear song", null);
            td2.c cVar = l5Var.f389183c;
            if (cVar != null) {
                ld2.u.f(cVar, null, null, new s(l5Var, null), 3, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
