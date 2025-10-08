package rq0;

/* loaded from: classes6.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.i f348046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348047e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f348048f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(com.tencent.mm.modelbase.i iVar, c5 c5Var, String str) {
        super(1);
        this.f348046d = iVar;
        this.f348047e = c5Var;
        this.f348048f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Throwable th6 = (Throwable) obj;
        com.tencent.mm.modelbase.i iVar = this.f348046d;
        if (iVar != null) {
            iVar.dead();
        }
        StringBuilder sb6 = new StringBuilder("extractJianTongKuanMetadata: cancelExporting message ");
        sb6.append(th6 != null ? th6.getMessage() : null);
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j("MovieComp.MainComposingUIC", sb6.toString(), null);
        c5.a4(this.f348047e, this.f348048f);
        return oh5.f0.f319900a;
    }
}
