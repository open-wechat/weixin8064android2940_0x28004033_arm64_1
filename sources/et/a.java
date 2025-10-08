package et;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.v0;
import kotlin.Result;
import kotlinx.coroutines.r;
import oh5.f0;

/* loaded from: classes3.dex */
public final class a implements v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f223704d;

    public a(kotlinx.coroutines.q qVar) {
        this.f223704d = qVar;
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, n1 n1Var) {
        if (j16 == j17) {
            kotlinx.coroutines.q qVar = this.f223704d;
            if (((r) qVar).n()) {
                return;
            }
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(f0.f319900a));
        }
    }
}
