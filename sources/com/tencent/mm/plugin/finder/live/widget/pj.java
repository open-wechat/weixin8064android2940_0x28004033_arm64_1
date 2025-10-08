package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.liteav.audio.TXAudioEffectManager;
import java.util.Random;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class pj extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ uj f112830d;

    /* renamed from: e */
    public final /* synthetic */ String f112831e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj(uj ujVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f112830d = ujVar;
        this.f112831e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pj(this.f112830d, this.f112831e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((pj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        uj ujVar = this.f112830d;
        if (ujVar.f113318a.getVisibility() != 0) {
            ujVar.f113318a.setVisibility(0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", "plagPagAudio start pag", null);
        ujVar.f113318a.g();
        StringBuilder sb6 = new StringBuilder("plagPagAudio start audio, audioPath:");
        String path = this.f112831e;
        sb6.append(path);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", sb6.toString(), null);
        ei0.v0 v0VarY0 = ujVar.f113319b.Y0();
        if (v0VarY0 == null) {
            return null;
        }
        int iHashCode = path.hashCode();
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCore", "playLocalBgmAudio path:" + path + ", listener:null", null);
        v0VarY0.B0();
        TXAudioEffectManager.AudioMusicParam audioMusicParam = new TXAudioEffectManager.AudioMusicParam(iHashCode, path);
        audioMusicParam.publish = false;
        audioMusicParam.loopCount = -1;
        if (iHashCode == 0) {
            audioMusicParam.f27776id = new Random().nextInt();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCore", "playLocalBgmAudio generated random id " + audioMusicParam.f27776id + " for music play", null);
        }
        v0VarY0.f221510w1 = audioMusicParam;
        v0VarY0.R().getAudioEffectManager().setMusicPlayoutVolume(audioMusicParam.f27776id, 50);
        v0VarY0.R().getAudioEffectManager().setMusicObserver(audioMusicParam.f27776id, new ei0.j(null, v0VarY0));
        v0VarY0.R().getAudioEffectManager().startPlayMusic(audioMusicParam);
        return oh5.f0.f319900a;
    }
}
