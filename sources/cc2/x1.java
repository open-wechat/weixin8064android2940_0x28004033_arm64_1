package cc2;

import com.tencent.mm.ui.MMActivity;
import kotlin.coroutines.Continuation;
import wq4.nv1;
import wq4.sv1;

/* loaded from: classes.dex */
public final class x1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f22770d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f22771e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f22772f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f22773g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f22774h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ sv1 f22775i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ nv1 f22776m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(MMActivity mMActivity, String str, boolean z16, sv1 sv1Var, nv1 nv1Var, Continuation continuation) {
        super(2, continuation);
        this.f22772f = mMActivity;
        this.f22773g = str;
        this.f22774h = z16;
        this.f22775i = sv1Var;
        this.f22776m = nv1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        x1 x1Var = new x1(this.f22772f, this.f22773g, this.f22774h, this.f22775i, this.f22776m, continuation);
        x1Var.f22771e = obj;
        return x1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.x1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
