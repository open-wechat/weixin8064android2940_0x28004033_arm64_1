package rq0;

import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f348025d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(Continuation continuation) {
        super(1);
        this.f348025d = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJError mJError = (MJError) obj;
        Result.Companion companion = Result.INSTANCE;
        this.f348025d.resumeWith(Result.m311constructorimpl(Boolean.valueOf(mJError == null)));
        return oh5.f0.f319900a;
    }
}
