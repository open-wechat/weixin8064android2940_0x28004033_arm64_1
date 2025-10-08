package cb1;

import android.widget.LinearLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f21528d;

    /* renamed from: e, reason: collision with root package name */
    public Object f21529e;

    /* renamed from: f, reason: collision with root package name */
    public Object f21530f;

    /* renamed from: g, reason: collision with root package name */
    public int f21531g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q1 f21532h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r1 f21533i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f21534m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(q1 q1Var, r1 r1Var, LinearLayout linearLayout, Continuation continuation) {
        super(2, continuation);
        this.f21532h = q1Var;
        this.f21533i = r1Var;
        this.f21534m = linearLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f21532h, this.f21533i, this.f21534m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a3 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb1.f1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
