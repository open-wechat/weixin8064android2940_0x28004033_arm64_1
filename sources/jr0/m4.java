package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f282714d;

    /* renamed from: e */
    public Object f282715e;

    /* renamed from: f */
    public int f282716f;

    /* renamed from: g */
    public final /* synthetic */ z7 f282717g;

    /* renamed from: h */
    public final /* synthetic */ zj0.p0 f282718h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(z7 z7Var, zj0.p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f282717g = z7Var;
        this.f282718h = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m4(this.f282717g, this.f282718h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02a2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.m4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
