package xl3;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d */
    public Object f424713d;

    /* renamed from: e */
    public Object f424714e;

    /* renamed from: f */
    public Object f424715f;

    /* renamed from: g */
    public int f424716g;

    /* renamed from: h */
    public long f424717h;

    /* renamed from: i */
    public int f424718i;

    /* renamed from: m */
    public final /* synthetic */ o f424719m;

    /* renamed from: n */
    public final /* synthetic */ cm3.i f424720n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar, cm3.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f424719m = oVar;
        this.f424720n = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f424719m, this.f424720n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xl3.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
