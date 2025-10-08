package pr4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.decoder.AudioInfo;
import com.tencent.tavkit.composition.audio.TAVAudioProcessorNode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.o;
import l65.j;
import nk.i;

/* loaded from: classes13.dex */
public final class a implements TAVAudioProcessorNode.TAVAudioProcessorEffect {

    /* renamed from: a, reason: collision with root package name */
    public i f330405a;

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f330406b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f330407c = new byte[0];

    /* renamed from: d, reason: collision with root package name */
    public final AudioInfo f330408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f330409e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f330410f;

    public a(b bVar, j jVar) {
        this.f330409e = bVar;
        this.f330410f = jVar;
        AudioInfo audioInfo = new AudioInfo();
        this.f330408d = audioInfo;
        audioInfo.sampleRate = bVar.f330411a;
        audioInfo.channelCount = bVar.f330412b;
        audioInfo.pcmEncoding = 2;
    }

    @Override // com.tencent.tav.core.AudioTapProcessor
    public AudioInfo getDestAudioInfo() {
        return this.f330408d;
    }

    @Override // com.tencent.tav.core.AudioTapProcessor
    public ByteBuffer processAudioPCM(CMTime time, ByteBuffer pcmBuffer, AudioInfo audioInfo) {
        o.g(time, "time");
        o.g(pcmBuffer, "pcmBuffer");
        o.g(audioInfo, "audioInfo");
        if (this.f330405a == null) {
            String str = this.f330410f.f296186a;
            int i16 = audioInfo.sampleRate;
            int i17 = audioInfo.channelCount;
            int i18 = audioInfo.pcmEncoding;
            AudioInfo audioInfo2 = this.f330408d;
            this.f330405a = new i(str, i16, i17, i18, audioInfo2.sampleRate, audioInfo2.channelCount, audioInfo2.pcmEncoding, 3);
            this.f330409e.getClass();
            m2.j("MicroMsg.AudioResampler", "processAudioPCM, create convert processor, src:" + audioInfo + ", dst:" + audioInfo2, null);
        }
        if (this.f330407c.length != pcmBuffer.limit()) {
            this.f330407c = new byte[pcmBuffer.limit()];
        }
        pcmBuffer.position(0);
        pcmBuffer.get(this.f330407c);
        pcmBuffer.position(0);
        i iVar = this.f330405a;
        byte[] bArrA = iVar != null ? iVar.a(this.f330407c) : null;
        if (bArrA == null) {
            return pcmBuffer;
        }
        ByteBuffer byteBuffer = this.f330406b;
        if (!(byteBuffer != null && byteBuffer.capacity() == bArrA.length)) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArrA.length).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put(bArrA);
            this.f330406b = byteBufferOrder;
            byteBufferOrder.position(0);
            return byteBufferOrder;
        }
        ByteBuffer byteBuffer2 = this.f330406b;
        if (byteBuffer2 != null) {
            byteBuffer2.position(0);
        }
        ByteBuffer byteBuffer3 = this.f330406b;
        if (byteBuffer3 != null) {
            byteBuffer3.put(bArrA);
        }
        ByteBuffer byteBuffer4 = this.f330406b;
        if (byteBuffer4 != null) {
            byteBuffer4.position(0);
        }
        ByteBuffer byteBuffer5 = this.f330406b;
        o.d(byteBuffer5);
        return byteBuffer5;
    }

    @Override // com.tencent.tav.core.AudioTapProcessor
    public void release() {
        i iVar = this.f330405a;
        if (iVar != null) {
            iVar.release();
        }
    }
}
