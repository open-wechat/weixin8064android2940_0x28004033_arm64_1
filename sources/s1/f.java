package s1;

import j1.a2;
import j1.b4;
import j1.g5;
import j1.p4;
import j1.q4;
import j1.u2;
import j1.v2;
import t1.e0;

/* loaded from: classes12.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f351389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f351390e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f351391f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f351392g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(s sVar, String str, u2 u2Var, Object obj) {
        super(1);
        this.f351389d = sVar;
        this.f351390e = str;
        this.f351391f = u2Var;
        this.f351392g = obj;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        a2 DisposableEffect = (a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        u2 u2Var = this.f351391f;
        Object obj2 = this.f351392g;
        s sVar = this.f351389d;
        e eVar = new e(u2Var, obj2, sVar);
        Object objInvoke = eVar.invoke();
        if (objInvoke == null || sVar.b(objInvoke)) {
            return new c(sVar.d(this.f351390e, eVar));
        }
        if (objInvoke instanceof e0) {
            p4 p4Var = (p4) ((e0) objInvoke);
            v2 v2Var = v2.f275822a;
            q4 q4Var = p4Var.f275765d;
            if (q4Var == v2Var || q4Var == g5.f275617a || q4Var == b4.f275564a) {
                str = "MutableState containing " + p4Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
            } else {
                str = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            }
        } else {
            str = objInvoke + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
        }
        throw new IllegalArgumentException(str);
    }
}
