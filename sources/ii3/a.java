package ii3;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f270294d;

    /* renamed from: e */
    public int f270295e;

    /* renamed from: f */
    public final /* synthetic */ e f270296f;

    /* renamed from: g */
    public final /* synthetic */ boolean f270297g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f270296f = eVar;
        this.f270297g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f270296f, this.f270297g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ii3.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
