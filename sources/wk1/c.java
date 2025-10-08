package wk1;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c implements vk1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f392755a;

    public c(Continuation continuation) {
        this.f392755a = continuation;
    }

    @Override // vk1.a
    public void a(vk1.b bVar, boolean z16) {
        Result.Companion companion = Result.INSTANCE;
        this.f392755a.resumeWith(Result.m311constructorimpl(new oh5.l(bVar, Boolean.valueOf(z16))));
    }
}
