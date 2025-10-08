package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f334297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f334298e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f334299f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f334300g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f334301h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(String str, boolean z16, boolean z17, String str2, Continuation continuation) {
        super(2, continuation);
        this.f334298e = str;
        this.f334299f = z16;
        this.f334300g = z17;
        this.f334301h = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e6(this.f334298e, this.f334299f, this.f334300g, this.f334301h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.e6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
