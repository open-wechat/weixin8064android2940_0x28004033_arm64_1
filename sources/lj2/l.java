package lj2;

import androidx.lifecycle.j0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class l extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f298352d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar) {
        super(1);
        this.f298352d = mVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m mVar = this.f298352d;
        mVar.f298356d = false;
        j0 j0Var = mVar.f298354b;
        Result.Companion companion = Result.INSTANCE;
        j0Var.postValue(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new Throwable(String.valueOf(fVar != null ? fVar.f66522c : null))))));
        return f0.f319900a;
    }
}
