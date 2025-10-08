package y62;

import kotlin.coroutines.Continuation;
import wq4.th1;

/* loaded from: classes3.dex */
public final class hu extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f430855e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430856f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ju f430857g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ th1 f430858h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f430859i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f430860m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu(String str, kotlin.jvm.internal.h0 h0Var, ju juVar, th1 th1Var, qb2.fd fdVar, String str2, Continuation continuation) {
        super(2, continuation);
        this.f430855e = str;
        this.f430856f = h0Var;
        this.f430857g = juVar;
        this.f430858h = th1Var;
        this.f430859i = fdVar;
        this.f430860m = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hu(this.f430855e, this.f430856f, this.f430857g, this.f430858h, this.f430859i, this.f430860m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((hu) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0185  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.hu.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
