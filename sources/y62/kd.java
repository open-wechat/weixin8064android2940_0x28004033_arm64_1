package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class kd implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd f431104d;

    public kd(xd xdVar) {
        this.f431104d = xdVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        if (((Boolean) obj).booleanValue()) {
            this.f431104d.U3("increasedCommentDanmaku");
        }
        return oh5.f0.f319900a;
    }
}
