package v93;

import com.tencent.qqmusic.mediaplayer.AudioInformation;
import com.tencent.qqmusic.mediaplayer.BufferInfo;
import com.tencent.qqmusic.mediaplayer.CommonPlayer;
import com.tencent.qqmusic.mediaplayer.FloatBufferInfo;
import com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener;

/* loaded from: classes13.dex */
public class b0 implements IAudioListener {

    /* renamed from: a */
    public int f380355a = 0;

    /* renamed from: b */
    public int f380356b = 0;

    /* renamed from: c */
    public final a f380357c;

    /* renamed from: d */
    public final /* synthetic */ d0 f380358d;

    public b0(d0 d0Var) {
        this.f380358d = d0Var;
        this.f380357c = new a(2, d0Var.f380361c);
    }

    @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
    public long getActualTime(long j16) {
        return 0L;
    }

    @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
    public boolean isEnabled() {
        return this.f380358d.f380382x != null;
    }

    @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
    public boolean isTerminal() {
        return false;
    }

    @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
    public boolean onPcm(BufferInfo bufferInfo, BufferInfo bufferInfo2, long j16) {
        b bVar = this.f380358d.f380382x;
        if (bVar == null) {
            return false;
        }
        bVar.a(this.f380357c, 1, this.f380355a, this.f380356b, bufferInfo.byteBuffer);
        return false;
    }

    @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
    public long onPlayerReady(int i16, AudioInformation audioInformation, long j16) {
        this.f380355a = audioInformation.getChannels();
        this.f380356b = (int) audioInformation.getSampleRate();
        b bVar = this.f380358d.f380382x;
        if (bVar == null) {
            return 0L;
        }
        bVar.c(this.f380357c);
        return 0L;
    }

    @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
    public void onPlayerSeekComplete(long j16) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
    public void onPlayerStopped() {
        d0 d0Var = this.f380358d;
        b bVar = d0Var.f380382x;
        if (bVar != null) {
            bVar.d(this.f380357c);
        }
        CommonPlayer commonPlayer = d0Var.f380363e;
        if (commonPlayer != null) {
            commonPlayer.removeAudioListener(this);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener
    public boolean onPcm(FloatBufferInfo floatBufferInfo, FloatBufferInfo floatBufferInfo2, long j16) {
        b bVar = this.f380358d.f380382x;
        if (bVar == null) {
            return false;
        }
        bVar.b(this.f380357c, 3, this.f380355a, this.f380356b, floatBufferInfo.floatBuffer);
        return false;
    }
}
