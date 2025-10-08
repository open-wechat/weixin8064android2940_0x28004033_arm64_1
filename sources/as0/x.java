package as0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x extends vh5.l implements di5.q {

    /* renamed from: d */
    public Object f8896d;

    /* renamed from: e */
    public int f8897e;

    /* renamed from: f */
    public /* synthetic */ Object f8898f;

    /* renamed from: g */
    public /* synthetic */ boolean f8899g;

    /* renamed from: h */
    public final /* synthetic */ y f8900h;

    /* renamed from: i */
    public final /* synthetic */ cs0.e f8901i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, cs0.e eVar, Continuation continuation) {
        super(3, continuation);
        this.f8900h = yVar;
        this.f8901i = eVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        x xVar = new x(this.f8900h, this.f8901i, (Continuation) obj3);
        xVar.f8898f = (String) obj;
        xVar.f8899g = zBooleanValue;
        return xVar.invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00e1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: as0.x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
