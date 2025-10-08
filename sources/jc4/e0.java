package jc4;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f279160d;

    /* renamed from: e */
    public Object f279161e;

    /* renamed from: f */
    public int f279162f;

    /* renamed from: g */
    public final /* synthetic */ f0 f279163g;

    /* renamed from: h */
    public final /* synthetic */ ei3.s f279164h;

    /* renamed from: i */
    public final /* synthetic */ x f279165i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, ei3.s sVar, x xVar, Continuation continuation) {
        super(2, continuation);
        this.f279163g = f0Var;
        this.f279164h = sVar;
        this.f279165i = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f279163g, this.f279164h, this.f279165i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02f9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 1156
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jc4.e0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
