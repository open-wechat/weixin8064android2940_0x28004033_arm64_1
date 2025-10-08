package m82;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import di5.r;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;
import rg0.j1;

/* loaded from: classes.dex */
public final class f implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f303341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f303342e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f303343f;

    public f(n1 n1Var, q qVar, r rVar) {
        this.f303341d = n1Var;
        this.f303342e = qVar;
        this.f303343f = rVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1 n1Var2 = this.f303341d;
        if (o.b(n1Var, n1Var2)) {
            j1.d().s(n1Var2.getType(), this);
            Result.Companion companion = Result.INSTANCE;
            this.f303342e.resumeWith(Result.m311constructorimpl(this.f303343f.E(Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var)));
        }
    }
}
