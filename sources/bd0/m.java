package bd0;

import android.text.format.DateFormat;
import io.flutter.embedding.engine.systemchannels.SettingsChannel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f14336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f14337e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, z0 z0Var, Continuation continuation) {
        super(2, continuation);
        this.f14336d = qVar;
        this.f14337e = z0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f14336d, this.f14337e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m mVar = (m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        q qVar = this.f14336d;
        SettingsChannel.PlatformBrightness platformBrightness = (qVar.e().getContext().getResources().getConfiguration().uiMode & 48) == 32 ? SettingsChannel.PlatformBrightness.dark : SettingsChannel.PlatformBrightness.light;
        SettingsChannel.MessageBuilder messageBuilderStartMessage = this.f14337e.f14454b.getSettingsChannel().startMessage();
        r rVar = r.f14420a;
        di5.a aVar2 = r.f14422c;
        messageBuilderStartMessage.setTextScaleFactor(aVar2 != null ? ((Number) aVar2.invoke()).floatValue() : qVar.e().getContext().getResources().getConfiguration().fontScale).setUse24HourFormat(DateFormat.is24HourFormat(qVar.e().getContext())).setPlatformBrightness(platformBrightness).send();
        return oh5.f0.f319900a;
    }
}
