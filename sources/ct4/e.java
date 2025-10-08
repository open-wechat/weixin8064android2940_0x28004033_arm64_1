package ct4;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f205961d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(1);
        this.f205961d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        z state = (z) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        f fVar = this.f205961d;
        if (dVar != null && (dVar instanceof w)) {
            f.k(fVar, ((w) dVar).f206003b, false, 2, null);
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null) {
            Method method = (Method) ((HashMap) ((oh5.n) fVar.f205964b).getValue()).get(dVar2.getClass().getName());
            if (method != null) {
                Object objInvoke = method.invoke(fVar, state, dVar2);
                kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type com.tencent.mm.sdk.statecenter.BaseStateAction");
                f.k(fVar, (ft4.b) objInvoke, false, 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
