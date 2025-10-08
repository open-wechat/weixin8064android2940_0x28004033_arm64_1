package bd0;

import io.flutter.plugin.common.BasicMessageChannel;
import kotlin.Result;

/* loaded from: classes12.dex */
public final class m0 implements BasicMessageChannel.Reply {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f14338a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f14339b;

    public m0(String str, kotlinx.coroutines.q qVar) {
        this.f14338a = str;
        this.f14339b = qVar;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public void reply(Object obj) {
        if (kotlin.jvm.internal.o.b((String) obj, this.f14338a)) {
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) this.f14339b).resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        }
    }
}
