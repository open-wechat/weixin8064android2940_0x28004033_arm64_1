package rq0;

/* loaded from: classes6.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f348475e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(c5 c5Var, String str) {
        super(1);
        this.f348474d = c5Var;
        this.f348475e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Throwable th6 = (Throwable) obj;
        StringBuilder sb6 = new StringBuilder("prepareExport: cancelExporting message ");
        sb6.append(th6 != null ? th6.getMessage() : null);
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j("MovieComp.MainComposingUIC", sb6.toString(), null);
        c5.a4(this.f348474d, this.f348475e);
        return oh5.f0.f319900a;
    }
}
