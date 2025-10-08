package v52;

import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.Result;

/* loaded from: classes4.dex */
public final class e1 implements pp2.e5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f378451a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f378452b;

    public e1(kotlin.jvm.internal.c0 c0Var, kotlinx.coroutines.q qVar) {
        this.f378451a = c0Var;
        this.f378452b = qVar;
    }

    @Override // pp2.e5
    public final void a(Object obj, int i16, int i17) {
        if (this.f378451a.f292771d) {
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        this.f378452b.resumeWith(Result.m311constructorimpl(obj instanceof FinderObject ? (FinderObject) obj : null));
    }
}
