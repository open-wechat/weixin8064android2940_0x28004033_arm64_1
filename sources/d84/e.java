package d84;

import com.tencent.mm.plugin.ting.platform.player.tts.extension.TingTPAudioMixTts;
import com.tencent.mm.plugin.ting.platform.player.tts.extension.TingTPHearingAid;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.api.TPPostProcessFrameBuffer;

/* loaded from: classes9.dex */
public final class e implements ITPPlayerListener.IOnAudioProcessFrameOutputListener {

    /* renamed from: d */
    public final /* synthetic */ q f209028d;

    public e(q qVar) {
        this.f209028d = qVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnAudioProcessFrameOutputListener
    public TPPostProcessFrameBuffer onAudioProcessFrameOut(ITPPlayer player, TPPostProcessFrameBuffer audioFrameBuffer) throws Throwable {
        kotlin.jvm.internal.o.g(player, "player");
        kotlin.jvm.internal.o.g(audioFrameBuffer, "audioFrameBuffer");
        q qVar = this.f209028d;
        TingTPAudioMixTts tingTPAudioMixTts = qVar.f209073v;
        if (tingTPAudioMixTts != null) {
            audioFrameBuffer = tingTPAudioMixTts.processNotifyAudioFrameBuffer(audioFrameBuffer);
        }
        TingTPHearingAid tingTPHearingAid = qVar.f209074w;
        return tingTPHearingAid != null ? tingTPHearingAid.processNotifyAudioFrameBuffer(audioFrameBuffer) : audioFrameBuffer;
    }
}
