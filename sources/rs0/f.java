package rs0;

import com.tencent.mm.autogen.events.VoipCheckIsDeviceUsingEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPPlayerFactory;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d */
    public final /* synthetic */ h f348886d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, Continuation continuation) {
        super(2, continuation);
        this.f348886d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f348886d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ITPPlayer iTPPlayerCreateTPPlayer;
        ITPPlayer iTPPlayer;
        f0 f0Var = f0.f319900a;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        h hVar = this.f348886d;
        try {
            Result.Companion companion = Result.INSTANCE;
            m2.j("MicroMsg.MusicPlayer", "startPlay: start create tpPlayer", null);
            iTPPlayerCreateTPPlayer = TPPlayerFactory.createTPPlayer(a3.f181960a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (iTPPlayerCreateTPPlayer == null) {
            return f0Var;
        }
        hVar.f348892e = iTPPlayerCreateTPPlayer;
        long j16 = hVar.f348889b;
        String str = hVar.f348888a;
        d dVar = hVar.f348893f;
        m2.j("MicroMsg.MusicPlayer", "startPlay: start set params url " + str + ", startTime:" + j16 + " endTime:" + hVar.f348890c, null);
        iTPPlayerCreateTPPlayer.setDataSource(str);
        iTPPlayerCreateTPPlayer.setOnPreparedListener(dVar);
        iTPPlayerCreateTPPlayer.setOnInfoListener(dVar);
        iTPPlayerCreateTPPlayer.setOnPlayerStateChangeListener(dVar);
        iTPPlayerCreateTPPlayer.setOnCompletionListener(dVar);
        iTPPlayerCreateTPPlayer.setOnErrorListener(dVar);
        iTPPlayerCreateTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(100, j16));
        iTPPlayerCreateTPPlayer.setLoopback(true, hVar.f348889b, hVar.f348890c);
        iTPPlayerCreateTPPlayer.prepareAsync();
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        if ((voipCheckIsDeviceUsingEvent.f52284g.f214313c || gp.b.H()) && (iTPPlayer = hVar.f348892e) != null) {
            iTPPlayer.setAudioGainRatio(0.0f);
        }
        Result.m311constructorimpl(f0Var);
        return f0Var;
    }
}
