package com.tencent.mm.plugin.ting.platform.player.tts.extension;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0011*\u00016\u0018\u0000 N2\u00020\u0001:\u0004OPNQB\u0007\u00a2\u0006\u0004\bL\u0010MJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002J\u0006\u0010\u0010\u001a\u00020\nJ6\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J\u0019\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0086 J\u0019\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0086 J\t\u0010\u001e\u001a\u00020\u0018H\u0086 J\u0011\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0086 J\t\u0010 \u001a\u00020\u0002H\u0086 J)\u0010%\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020!H\u0086 R\u0016\u0010&\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b/\u0010.R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00101\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b1\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0005028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b5\u0010.R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b9\u0010.R\u0016\u0010:\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b:\u0010.R\u0018\u0010;\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b@\u0010.R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\bD\u0010.R\u0014\u0010E\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\bE\u0010.R\u0014\u0010F\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\bF\u0010.R\u0014\u0010G\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\bG\u0010.R\u0014\u0010H\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\bH\u0010.R\u0014\u0010I\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\bI\u0010.R\u0014\u0010J\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\bJ\u0010.R\u0014\u0010K\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\bK\u0010.\u00a8\u0006R"}, d2 = {"Lcom/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPAudioMixTts;", "", "", "sampleFormat", "getTtsBitDepth", "", "dequeueData", "ttsDataSize", "Ljava/nio/ByteBuffer;", "buffer", "Loh5/f0;", "fillTtsInputBuffer", "channels", "sampleRate", "", "setupMetaInfo", "release", "hasMore", "streamType", "channelCount", "setAudioMixPcmBuffer", "Lcom/tencent/thumbplayer/api/TPPostProcessFrameBuffer;", "audioFrameBuffer", "processNotifyAudioFrameBuffer", "", "handler", "Lcom/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPAudioMixTts$WeListen_Config;", "config", "Init", "SetConfig", "WaveListen3aProcessorCreate", "WaveListen3aProcessorDestory", "WaveListenGetVersion", "Lcom/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPAudioMixTts$AudioData;", "musicData", "ttsData", "mixOutData", "ProcessPlayDataMix", "mWaveListenHandler", "J", "Ljava/util/concurrent/locks/ReentrantLock;", "mTtsDataLock", "Ljava/util/concurrent/locks/ReentrantLock;", "mIsTtsEof", "Z", "mTtsStreamType", "I", "mTtsSampleRate", "mTtsBitdepth", "mTtsChannel", "Ljava/util/LinkedList;", "mTtsBufferArray", "Ljava/util/LinkedList;", "mTtsTotalBufferLength", "com/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPAudioMixTts$bufferPoolManager$1", "bufferPoolManager", "Lcom/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPAudioMixTts$bufferPoolManager$1;", "mRemainTtsBufferLength", "mTtsInputBufferOffset", "mCurrTtsData", "[B", "", "mProcessTimeDist", "[I", "mTotalProcessCount", "", "mTotalProcessTime", "D", "WAVE_WELISTEN_ERROR_NONE", "WAVE_WELISTEN_ERROR_NULL_PTR", "WAVE_WELISTEN_ERROR_UNSUPPORTED_SAMPLERATE", "WAVE_WELISTEN_ERROR_UNSUPPORTED_CHANNEL", "WAVE_WELISTEN_ERROR_UNSUPPORTED_LEN", "WAVE_WELISTEN_ERROR_NOT_INIT", "WAVE_WELISTEN_ERROR_INIT_FAILED", "WAVE_WELISTEN_ERROR_OTHERS", "<init>", "()V", "Companion", "AudioData", "AudioListen3aConfig", "WeListen_Config", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class TingTPAudioMixTts {
    private static final String TAG = "MicroMsg.TingTPAudioMixTts";
    private final int WAVE_WELISTEN_ERROR_NONE;
    private byte _hellAccFlag_;
    private byte[] mCurrTtsData;
    private boolean mIsTtsEof;
    private int mRemainTtsBufferLength;
    private int mTotalProcessCount;
    private double mTotalProcessTime;
    private int mTtsBitdepth;
    private int mTtsChannel;
    private int mTtsInputBufferOffset;
    private int mTtsSampleRate;
    private int mTtsStreamType;
    private int mTtsTotalBufferLength;
    private long mWaveListenHandler;
    private static final AtomicInteger fileCounter = new AtomicInteger(0);
    private final ReentrantLock mTtsDataLock = new ReentrantLock();
    private final LinkedList<byte[]> mTtsBufferArray = new LinkedList<>();
    private final TingTPAudioMixTts$bufferPoolManager$1 bufferPoolManager = new TingTPAudioMixTts$bufferPoolManager$1();
    private final int[] mProcessTimeDist = new int[8];
    private final int WAVE_WELISTEN_ERROR_NULL_PTR = 1;
    private final int WAVE_WELISTEN_ERROR_UNSUPPORTED_SAMPLERATE = 2;
    private final int WAVE_WELISTEN_ERROR_UNSUPPORTED_CHANNEL = 3;
    private final int WAVE_WELISTEN_ERROR_UNSUPPORTED_LEN = 4;
    private final int WAVE_WELISTEN_ERROR_NOT_INIT = 5;
    private final int WAVE_WELISTEN_ERROR_INIT_FAILED = 6;
    private final int WAVE_WELISTEN_ERROR_OTHERS = 7;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\tH\u00c6\u0003J=\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020\u0005H\u00d6\u0001J\t\u0010%\u001a\u00020&H\u00d6\u0001R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e\u00a8\u0006'"}, d2 = {"Lcom/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPAudioMixTts$AudioData;", "", "data", "Ljava/nio/ByteBuffer;", "dataLength", "", "sampleRate", "channels", "postGain", "", "(Ljava/nio/ByteBuffer;IIIF)V", "getChannels", "()I", "setChannels", "(I)V", "getData", "()Ljava/nio/ByteBuffer;", "setData", "(Ljava/nio/ByteBuffer;)V", "getDataLength", "setDataLength", "getPostGain", "()F", "setPostGain", "(F)V", "getSampleRate", "setSampleRate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "plugin-ting_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AudioData {
        private int channels;
        private ByteBuffer data;
        private int dataLength;
        private float postGain;
        private int sampleRate;

        public AudioData(ByteBuffer byteBuffer, int i16, int i17, int i18, float f16) {
            this.data = byteBuffer;
            this.dataLength = i16;
            this.sampleRate = i17;
            this.channels = i18;
            this.postGain = f16;
        }

        public static /* synthetic */ AudioData copy$default(AudioData audioData, ByteBuffer byteBuffer, int i16, int i17, int i18, float f16, int i19, Object obj) {
            if ((i19 & 1) != 0) {
                byteBuffer = audioData.data;
            }
            if ((i19 & 2) != 0) {
                i16 = audioData.dataLength;
            }
            int i26 = i16;
            if ((i19 & 4) != 0) {
                i17 = audioData.sampleRate;
            }
            int i27 = i17;
            if ((i19 & 8) != 0) {
                i18 = audioData.channels;
            }
            int i28 = i18;
            if ((i19 & 16) != 0) {
                f16 = audioData.postGain;
            }
            return audioData.copy(byteBuffer, i26, i27, i28, f16);
        }

        /* renamed from: component1, reason: from getter */
        public final ByteBuffer getData() {
            return this.data;
        }

        /* renamed from: component2, reason: from getter */
        public final int getDataLength() {
            return this.dataLength;
        }

        /* renamed from: component3, reason: from getter */
        public final int getSampleRate() {
            return this.sampleRate;
        }

        /* renamed from: component4, reason: from getter */
        public final int getChannels() {
            return this.channels;
        }

        /* renamed from: component5, reason: from getter */
        public final float getPostGain() {
            return this.postGain;
        }

        public final AudioData copy(ByteBuffer data, int dataLength, int sampleRate, int channels, float postGain) {
            return new AudioData(data, dataLength, sampleRate, channels, postGain);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudioData)) {
                return false;
            }
            AudioData audioData = (AudioData) other;
            return o.b(this.data, audioData.data) && this.dataLength == audioData.dataLength && this.sampleRate == audioData.sampleRate && this.channels == audioData.channels && Float.compare(this.postGain, audioData.postGain) == 0;
        }

        public final int getChannels() {
            return this.channels;
        }

        public final ByteBuffer getData() {
            return this.data;
        }

        public final int getDataLength() {
            return this.dataLength;
        }

        public final float getPostGain() {
            return this.postGain;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }

        public int hashCode() {
            ByteBuffer byteBuffer = this.data;
            return ((((((((byteBuffer == null ? 0 : byteBuffer.hashCode()) * 31) + Integer.hashCode(this.dataLength)) * 31) + Integer.hashCode(this.sampleRate)) * 31) + Integer.hashCode(this.channels)) * 31) + Float.hashCode(this.postGain);
        }

        public final void setChannels(int i16) {
            this.channels = i16;
        }

        public final void setData(ByteBuffer byteBuffer) {
            this.data = byteBuffer;
        }

        public final void setDataLength(int i16) {
            this.dataLength = i16;
        }

        public final void setPostGain(float f16) {
            this.postGain = f16;
        }

        public final void setSampleRate(int i16) {
            this.sampleRate = i16;
        }

        public String toString() {
            return "AudioData(data=" + this.data + ", dataLength=" + this.dataLength + ", sampleRate=" + this.sampleRate + ", channels=" + this.channels + ", postGain=" + this.postGain + ')';
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPAudioMixTts$AudioListen3aConfig;", "", "aecLevel", "", "ansLevel", "agcLevel", "playmixLevel", "(IIII)V", "getAecLevel", "()I", "setAecLevel", "(I)V", "getAgcLevel", "setAgcLevel", "getAnsLevel", "setAnsLevel", "getPlaymixLevel", "setPlaymixLevel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "plugin-ting_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final /* data */ class AudioListen3aConfig {
        private int aecLevel;
        private int agcLevel;
        private int ansLevel;
        private int playmixLevel;

        public AudioListen3aConfig(int i16, int i17, int i18, int i19) {
            this.aecLevel = i16;
            this.ansLevel = i17;
            this.agcLevel = i18;
            this.playmixLevel = i19;
        }

        public static /* synthetic */ AudioListen3aConfig copy$default(AudioListen3aConfig audioListen3aConfig, int i16, int i17, int i18, int i19, int i26, Object obj) {
            if ((i26 & 1) != 0) {
                i16 = audioListen3aConfig.aecLevel;
            }
            if ((i26 & 2) != 0) {
                i17 = audioListen3aConfig.ansLevel;
            }
            if ((i26 & 4) != 0) {
                i18 = audioListen3aConfig.agcLevel;
            }
            if ((i26 & 8) != 0) {
                i19 = audioListen3aConfig.playmixLevel;
            }
            return audioListen3aConfig.copy(i16, i17, i18, i19);
        }

        /* renamed from: component1, reason: from getter */
        public final int getAecLevel() {
            return this.aecLevel;
        }

        /* renamed from: component2, reason: from getter */
        public final int getAnsLevel() {
            return this.ansLevel;
        }

        /* renamed from: component3, reason: from getter */
        public final int getAgcLevel() {
            return this.agcLevel;
        }

        /* renamed from: component4, reason: from getter */
        public final int getPlaymixLevel() {
            return this.playmixLevel;
        }

        public final AudioListen3aConfig copy(int aecLevel, int ansLevel, int agcLevel, int playmixLevel) {
            return new AudioListen3aConfig(aecLevel, ansLevel, agcLevel, playmixLevel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudioListen3aConfig)) {
                return false;
            }
            AudioListen3aConfig audioListen3aConfig = (AudioListen3aConfig) other;
            return this.aecLevel == audioListen3aConfig.aecLevel && this.ansLevel == audioListen3aConfig.ansLevel && this.agcLevel == audioListen3aConfig.agcLevel && this.playmixLevel == audioListen3aConfig.playmixLevel;
        }

        public final int getAecLevel() {
            return this.aecLevel;
        }

        public final int getAgcLevel() {
            return this.agcLevel;
        }

        public final int getAnsLevel() {
            return this.ansLevel;
        }

        public final int getPlaymixLevel() {
            return this.playmixLevel;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.aecLevel) * 31) + Integer.hashCode(this.ansLevel)) * 31) + Integer.hashCode(this.agcLevel)) * 31) + Integer.hashCode(this.playmixLevel);
        }

        public final void setAecLevel(int i16) {
            this.aecLevel = i16;
        }

        public final void setAgcLevel(int i16) {
            this.agcLevel = i16;
        }

        public final void setAnsLevel(int i16) {
            this.ansLevel = i16;
        }

        public final void setPlaymixLevel(int i16) {
            this.playmixLevel = i16;
        }

        public String toString() {
            return "AudioListen3aConfig(aecLevel=" + this.aecLevel + ", ansLevel=" + this.ansLevel + ", agcLevel=" + this.agcLevel + ", playmixLevel=" + this.playmixLevel + ')';
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPAudioMixTts$WeListen_Config;", "", "musicSampleRate", "", "ttsSampleRate", "musicChannels", "ttsChannels", "(IIII)V", "getMusicChannels", "()I", "setMusicChannels", "(I)V", "getMusicSampleRate", "setMusicSampleRate", "getTtsChannels", "setTtsChannels", "getTtsSampleRate", "setTtsSampleRate", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "plugin-ting_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final /* data */ class WeListen_Config {
        private int musicChannels;
        private int musicSampleRate;
        private int ttsChannels;
        private int ttsSampleRate;

        public WeListen_Config(int i16, int i17, int i18, int i19) {
            this.musicSampleRate = i16;
            this.ttsSampleRate = i17;
            this.musicChannels = i18;
            this.ttsChannels = i19;
        }

        public static /* synthetic */ WeListen_Config copy$default(WeListen_Config weListen_Config, int i16, int i17, int i18, int i19, int i26, Object obj) {
            if ((i26 & 1) != 0) {
                i16 = weListen_Config.musicSampleRate;
            }
            if ((i26 & 2) != 0) {
                i17 = weListen_Config.ttsSampleRate;
            }
            if ((i26 & 4) != 0) {
                i18 = weListen_Config.musicChannels;
            }
            if ((i26 & 8) != 0) {
                i19 = weListen_Config.ttsChannels;
            }
            return weListen_Config.copy(i16, i17, i18, i19);
        }

        /* renamed from: component1, reason: from getter */
        public final int getMusicSampleRate() {
            return this.musicSampleRate;
        }

        /* renamed from: component2, reason: from getter */
        public final int getTtsSampleRate() {
            return this.ttsSampleRate;
        }

        /* renamed from: component3, reason: from getter */
        public final int getMusicChannels() {
            return this.musicChannels;
        }

        /* renamed from: component4, reason: from getter */
        public final int getTtsChannels() {
            return this.ttsChannels;
        }

        public final WeListen_Config copy(int musicSampleRate, int ttsSampleRate, int musicChannels, int ttsChannels) {
            return new WeListen_Config(musicSampleRate, ttsSampleRate, musicChannels, ttsChannels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WeListen_Config)) {
                return false;
            }
            WeListen_Config weListen_Config = (WeListen_Config) other;
            return this.musicSampleRate == weListen_Config.musicSampleRate && this.ttsSampleRate == weListen_Config.ttsSampleRate && this.musicChannels == weListen_Config.musicChannels && this.ttsChannels == weListen_Config.ttsChannels;
        }

        public final int getMusicChannels() {
            return this.musicChannels;
        }

        public final int getMusicSampleRate() {
            return this.musicSampleRate;
        }

        public final int getTtsChannels() {
            return this.ttsChannels;
        }

        public final int getTtsSampleRate() {
            return this.ttsSampleRate;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.musicSampleRate) * 31) + Integer.hashCode(this.ttsSampleRate)) * 31) + Integer.hashCode(this.musicChannels)) * 31) + Integer.hashCode(this.ttsChannels);
        }

        public final void setMusicChannels(int i16) {
            this.musicChannels = i16;
        }

        public final void setMusicSampleRate(int i16) {
            this.musicSampleRate = i16;
        }

        public final void setTtsChannels(int i16) {
            this.ttsChannels = i16;
        }

        public final void setTtsSampleRate(int i16) {
            this.ttsSampleRate = i16;
        }

        public String toString() {
            return "WeListen_Config(musicSampleRate=" + this.musicSampleRate + ", ttsSampleRate=" + this.ttsSampleRate + ", musicChannels=" + this.musicChannels + ", ttsChannels=" + this.ttsChannels + ')';
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("voipCodec");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPAudioMixTts", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPAudioMixTts", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    private final byte[] dequeueData() {
        ReentrantLock reentrantLock = this.mTtsDataLock;
        reentrantLock.lock();
        try {
            return this.mTtsBufferArray.isEmpty() ? null : this.mTtsBufferArray.removeFirst();
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void fillTtsInputBuffer(int r7, java.nio.ByteBuffer r8) {
        /*
            r6 = this;
            int r0 = r6.mRemainTtsBufferLength
            if (r0 < r7) goto L19
            byte[] r0 = r6.mCurrTtsData
            if (r0 == 0) goto Ld
            int r1 = r6.mTtsInputBufferOffset
            r8.put(r0, r1, r7)
        Ld:
            int r8 = r6.mRemainTtsBufferLength
            int r8 = r8 - r7
            r6.mRemainTtsBufferLength = r8
            int r8 = r6.mTtsInputBufferOffset
            int r8 = r8 + r7
            r6.mTtsInputBufferOffset = r8
            goto L7f
        L19:
            byte[] r1 = r6.mCurrTtsData
            if (r1 == 0) goto L22
            int r2 = r6.mTtsInputBufferOffset
            r8.put(r1, r2, r0)
        L22:
            int r0 = r6.mRemainTtsBufferLength
            int r1 = r7 - r0
        L26:
            if (r1 <= 0) goto L7f
            byte[] r2 = r6.dequeueData()
            r3 = 0
            if (r2 == 0) goto L3a
            int r4 = r2.length
            r5 = 1
            if (r4 != 0) goto L35
            r4 = r5
            goto L36
        L35:
            r4 = r3
        L36:
            r4 = r4 ^ r5
            if (r4 != r5) goto L3a
            goto L3b
        L3a:
            r5 = r3
        L3b:
            if (r5 == 0) goto L6b
            r6.mCurrTtsData = r2
            int r2 = r2.length
            r6.mRemainTtsBufferLength = r2
            r6.mTtsInputBufferOffset = r3
            if (r2 <= r1) goto L5a
            r8.position(r0)
            byte[] r7 = r6.mCurrTtsData
            if (r7 == 0) goto L52
            int r0 = r6.mTtsInputBufferOffset
            r8.put(r7, r0, r1)
        L52:
            int r7 = r6.mRemainTtsBufferLength
            int r7 = r7 - r1
            r6.mRemainTtsBufferLength = r7
            r6.mTtsInputBufferOffset = r1
            goto L7f
        L5a:
            r8.position(r0)
            byte[] r2 = r6.mCurrTtsData
            if (r2 == 0) goto L66
            int r4 = r6.mRemainTtsBufferLength
            r8.put(r2, r3, r4)
        L66:
            int r2 = r6.mRemainTtsBufferLength
            int r0 = r0 + r2
            int r1 = r1 - r2
            goto L26
        L6b:
            r1 = 0
            r6.mCurrTtsData = r1
            r6.mRemainTtsBufferLength = r3
            r6.mTtsInputBufferOffset = r3
            r8.position(r0)
        L75:
            int r0 = r8.position()
            if (r0 >= r7) goto L7f
            r8.put(r3)
            goto L75
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ting.platform.player.tts.extension.TingTPAudioMixTts.fillTtsInputBuffer(int, java.nio.ByteBuffer):void");
    }

    private final int getTtsBitDepth(int sampleFormat) {
        if (sampleFormat == 1) {
            return 16;
        }
        if (sampleFormat == 2 || sampleFormat == 3) {
            return 32;
        }
        return sampleFormat != 4 ? 16 : 64;
    }

    public final native int Init(long handler, WeListen_Config config);

    public final native int ProcessPlayDataMix(long handler, AudioData musicData, AudioData ttsData, AudioData mixOutData);

    public final native int SetConfig(long handler, WeListen_Config config);

    public final native long WaveListen3aProcessorCreate();

    public final native void WaveListen3aProcessorDestory(long j16);

    public final native int WaveListenGetVersion();

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.thumbplayer.api.TPPostProcessFrameBuffer processNotifyAudioFrameBuffer(com.tencent.thumbplayer.api.TPPostProcessFrameBuffer r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ting.platform.player.tts.extension.TingTPAudioMixTts.processNotifyAudioFrameBuffer(com.tencent.thumbplayer.api.TPPostProcessFrameBuffer):com.tencent.thumbplayer.api.TPPostProcessFrameBuffer");
    }

    public final void release() {
        double d16;
        long j16 = this.mWaveListenHandler;
        if (j16 > 0) {
            WaveListen3aProcessorDestory(j16);
            this.mWaveListenHandler = 0L;
            double[] dArr = new double[8];
            if (this.mTotalProcessCount > 0) {
                for (int i16 = 0; i16 < 8; i16++) {
                    dArr[i16] = (this.mProcessTimeDist[i16] * 100.0d) / this.mTotalProcessCount;
                }
                d16 = this.mTotalProcessTime / this.mTotalProcessCount;
            } else {
                d16 = 0.0d;
            }
            StringBuilder sb6 = new StringBuilder("TingTPAudioMixTts stop process count: ");
            sb6.append(this.mTotalProcessCount);
            sb6.append(", time avg: ");
            sb6.append(d16);
            sb6.append(", dist: ");
            String string = Arrays.toString(dArr);
            o.f(string, "toString(...)");
            sb6.append(string);
            m2.j(TAG, sb6.toString(), null);
        }
    }

    public final void setAudioMixPcmBuffer(byte[] buffer, boolean z16, int i16, int i17, int i18, int i19) {
        o.g(buffer, "buffer");
        ReentrantLock reentrantLock = this.mTtsDataLock;
        reentrantLock.lock();
        try {
            this.mIsTtsEof = !z16;
            this.mTtsStreamType = i16;
            this.mTtsSampleRate = i17;
            this.mTtsBitdepth = getTtsBitDepth(i18);
            this.mTtsChannel = i19;
            if (!(buffer.length == 0)) {
                this.mTtsBufferArray.add(buffer);
                this.mTtsTotalBufferLength += buffer.length;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean setupMetaInfo(int channels, int sampleRate) {
        long jWaveListen3aProcessorCreate = WaveListen3aProcessorCreate();
        this.mWaveListenHandler = jWaveListen3aProcessorCreate;
        int iInit = jWaveListen3aProcessorCreate > 0 ? Init(this.mWaveListenHandler, new WeListen_Config(sampleRate, 0, channels, 1)) : 0;
        m2.j(TAG, "TingTPAudioMixTts setupMetaInfo channel: " + channels + ", sampleRate: " + sampleRate + ", wave Init ret: " + iInit + ", version: " + WaveListenGetVersion(), null);
        return iInit == this.WAVE_WELISTEN_ERROR_NONE;
    }
}
