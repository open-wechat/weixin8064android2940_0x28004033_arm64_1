package cc2;

import com.tencent.mm.ui.MMActivity;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22490d;

    /* renamed from: e, reason: collision with root package name */
    public int f22491e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f22492f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMActivity f22493g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p8 f22494h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(MMActivity mMActivity, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22493g = mMActivity;
        this.f22494h = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o6 o6Var = new o6(this.f22493g, this.f22494h, continuation);
        o6Var.f22492f = obj;
        return o6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.o6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
