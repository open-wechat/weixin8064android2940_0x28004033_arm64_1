package qh2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.al2;
import wq4.uu1;
import wq4.xi1;

/* loaded from: classes.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f337049d;

    /* renamed from: e, reason: collision with root package name */
    public int f337050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f337051f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ uu1 f337052g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ xi1 f337053h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f337054i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(al2 al2Var, uu1 uu1Var, xi1 xi1Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f337051f = al2Var;
        this.f337052g = uu1Var;
        this.f337053h = xi1Var;
        this.f337054i = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f337051f, this.f337052g, this.f337053h, this.f337054i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ee A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qh2.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
