package hi2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f261880d;

    public s0(di5.l lVar) {
        this.f261880d = lVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        v1 v1Var = (v1) obj;
        m2.j("Finder.NewLoader", "observeState state:" + v1Var, null);
        this.f261880d.invoke(v1Var);
        return oh5.f0.f319900a;
    }
}
