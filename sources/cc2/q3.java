package cc2;

import android.view.View;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f22573d;

    /* renamed from: e */
    public Object f22574e;

    /* renamed from: f */
    public Object f22575f;

    /* renamed from: g */
    public int f22576g;

    /* renamed from: h */
    public /* synthetic */ boolean f22577h;

    /* renamed from: i */
    public final /* synthetic */ r3 f22578i;

    /* renamed from: m */
    public final /* synthetic */ View f22579m;

    /* renamed from: n */
    public final /* synthetic */ LoadingSwitchBtn f22580n;

    /* renamed from: o */
    public final /* synthetic */ p8 f22581o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(r3 r3Var, View view, LoadingSwitchBtn loadingSwitchBtn, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22578i = r3Var;
        this.f22579m = view;
        this.f22580n = loadingSwitchBtn;
        this.f22581o = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q3 q3Var = new q3(this.f22578i, this.f22579m, this.f22580n, this.f22581o, continuation);
        q3Var.f22577h = ((Boolean) obj).booleanValue();
        return q3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q3) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0131  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.q3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
