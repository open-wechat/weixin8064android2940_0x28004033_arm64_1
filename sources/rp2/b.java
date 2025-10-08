package rp2;

import com.tencent.mm.modelbase.f;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes2.dex */
public final class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f347689a;

    public b(Continuation continuation) {
        this.f347689a = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        this.f347689a.resumeWith(Result.m311constructorimpl((f) obj));
        return f0.f319900a;
    }
}
