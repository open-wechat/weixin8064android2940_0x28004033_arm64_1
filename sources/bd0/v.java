package bd0;

import io.flutter.plugin.common.BasicMessageChannel;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class v implements BasicMessageChannel.Reply {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f14440a;

    public v(Continuation continuation) {
        this.f14440a = continuation;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public void reply(Object obj) {
        Result.Companion companion = Result.INSTANCE;
        this.f14440a.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }
}
