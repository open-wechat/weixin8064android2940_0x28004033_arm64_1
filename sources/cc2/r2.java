package cc2;

import kotlin.coroutines.Continuation;
import wq4.a72;

/* loaded from: classes.dex */
public final class r2 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f22598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22599e;

    public r2(u2 u2Var, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f22598d = u2Var;
        this.f22599e = w2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        this.f22598d.t(this.f22599e, (a72) obj);
        return oh5.f0.f319900a;
    }
}
