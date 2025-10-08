package wd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f391076d;

    /* renamed from: e */
    public Object f391077e;

    /* renamed from: f */
    public int f391078f;

    /* renamed from: g */
    public /* synthetic */ Object f391079g;

    /* renamed from: h */
    public final /* synthetic */ kotlinx.coroutines.e1 f391080h;

    /* renamed from: i */
    public final /* synthetic */ t5 f391081i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(kotlinx.coroutines.e1 e1Var, t5 t5Var, Continuation continuation) {
        super(2, continuation);
        this.f391080h = e1Var;
        this.f391081i = t5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s5 s5Var = new s5(this.f391080h, this.f391081i, continuation);
        s5Var.f391079g = obj;
        return s5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x018d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.s5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
