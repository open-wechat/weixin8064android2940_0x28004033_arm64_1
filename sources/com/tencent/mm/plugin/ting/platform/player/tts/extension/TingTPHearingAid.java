package com.tencent.mm.plugin.ting.platform.player.tts.extension;

import bv4.n0;
import com.tencent.mm.plugin.setting.ui.setting.WaveAudioHAid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.TPPostProcessFrameBuffer;
import i90.p0;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import up3.t;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tR\u0016\u0010\f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/ting/platform/player/tts/extension/TingTPHearingAid;", "", "", "channels", "sampleRate", "", "setupMetaInfo", "Loh5/f0;", "release", "Lcom/tencent/thumbplayer/api/TPPostProcessFrameBuffer;", "audioFrameBuffer", "processNotifyAudioFrameBuffer", "mIsTtsScene", "Z", "", "mHAidHandle", "J", "", "mProcessTimeDist", "[I", "mTotalProcessCount", "I", "", "mTotalProcessTime", "D", "isTtsScene", "<init>", "(Z)V", "Companion", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class TingTPHearingAid {
    private static final String TAG = "MicroMsg.TingTPHearingAid";
    private long mHAidHandle;
    private boolean mIsTtsScene;
    private final int[] mProcessTimeDist = new int[8];
    private int mTotalProcessCount;
    private double mTotalProcessTime;
    private static final AtomicInteger fileCounter = new AtomicInteger(0);

    public TingTPHearingAid(boolean z16) {
        this.mIsTtsScene = z16;
    }

    public final TPPostProcessFrameBuffer processNotifyAudioFrameBuffer(TPPostProcessFrameBuffer audioFrameBuffer) {
        o.g(audioFrameBuffer, "audioFrameBuffer");
        System.nanoTime();
        if (this.mHAidHandle == 0) {
            return audioFrameBuffer;
        }
        byte[][] data = audioFrameBuffer.data;
        o.f(data, "data");
        int i16 = 0;
        if (!(data.length == 0)) {
            int[] size = audioFrameBuffer.size;
            o.f(size, "size");
            if (!(size.length == 0)) {
                byte[] bArr = audioFrameBuffer.data[0];
                int i17 = audioFrameBuffer.size[0];
                o.d(bArr);
                if (!(bArr.length == 0) && i17 > 0) {
                    long jNanoTime = System.nanoTime();
                    byte[] bArr2 = new byte[i17];
                    p0 p0Var = (p0) n0.c(p0.class);
                    long j16 = this.mHAidHandle;
                    ((t) p0Var).getClass();
                    int iProcess = WaveAudioHAid.Process(j16, bArr, bArr2, i17 / 2);
                    long jNanoTime2 = System.nanoTime();
                    if (iProcess == 0) {
                        System.arraycopy(bArr2, 0, audioFrameBuffer.data[0], 0, i17);
                    }
                    System.nanoTime();
                    Integer[] numArr = {100, 200, 300, 500, 800, 1000, 2000, 1000000};
                    int i18 = (int) ((jNanoTime2 - jNanoTime) / 1000);
                    while (i18 > numArr[i16].intValue() && i16 < 7) {
                        i16++;
                    }
                    int[] iArr = this.mProcessTimeDist;
                    iArr[i16] = iArr[i16] + 1;
                    this.mTotalProcessTime += i18;
                    this.mTotalProcessCount++;
                }
            }
        }
        return audioFrameBuffer;
    }

    public final void release() {
        double d16;
        if (this.mHAidHandle != 0) {
            ((t) ((p0) n0.c(p0.class))).da(this.mHAidHandle);
            this.mHAidHandle = 0L;
            double[] dArr = new double[8];
            if (this.mTotalProcessCount > 0) {
                for (int i16 = 0; i16 < 8; i16++) {
                    dArr[i16] = (this.mProcessTimeDist[i16] * 100.0d) / this.mTotalProcessCount;
                }
                d16 = this.mTotalProcessTime / this.mTotalProcessCount;
            } else {
                d16 = 0.0d;
            }
            StringBuilder sb6 = new StringBuilder("TingTPHearingAid stop process count: ");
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

    public final boolean setupMetaInfo(int channels, int sampleRate) {
        int iFa = ((t) ((p0) n0.c(p0.class))).fa();
        int iGa = ((t) ((p0) n0.c(p0.class))).ga();
        int i16 = this.mIsTtsScene ? 2 : 3;
        ((t) ((p0) n0.c(p0.class))).getClass();
        long jAa = ((t) ((p0) n0.c(p0.class))).aa();
        this.mHAidHandle = jAa;
        int iBa = jAa > 0 ? ((t) ((p0) n0.c(p0.class))).Ba(this.mHAidHandle, iFa, iGa, i16, sampleRate, channels) : 0;
        m2.j(TAG, "TingTPHearingAid setupMetaInfo channel: " + channels + ", sampleRate: " + sampleRate + ", hearingAid Init ret: " + iBa + ", type: " + iFa + ", device: " + iGa + ", scene: " + i16, null);
        return iBa == 0;
    }
}
