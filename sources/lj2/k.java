package lj2;

import androidx.lifecycle.j0;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.h51;

/* loaded from: classes9.dex */
public final class k extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f298351d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar) {
        super(1);
        this.f298351d = mVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h51 it = (h51) obj;
        o.g(it, "it");
        m mVar = this.f298351d;
        mVar.f298356d = false;
        mVar.f298355c = true;
        j0 j0Var = mVar.f298354b;
        Result.Companion companion = Result.INSTANCE;
        j0Var.postValue(Result.m310boximpl(Result.m311constructorimpl(it.getList(2))));
        return f0.f319900a;
    }
}
