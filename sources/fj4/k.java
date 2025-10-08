package fj4;

import com.tencent.mars.cdn.CronetLogic;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class k extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f229845d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, Continuation continuation) {
        super(1);
        this.f229845d = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CronetLogic.CronetTaskResult cronetTaskResult = (CronetLogic.CronetTaskResult) obj;
        Continuation continuation = this.f229845d;
        if (cronetTaskResult == null || cronetTaskResult.statusCode != 200 || cronetTaskResult.getHeaderMapList() == null) {
            continuation.resumeWith(Result.m311constructorimpl(null));
        } else {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(cronetTaskResult.getHeaderMapList()));
        }
        return f0.f319900a;
    }
}
