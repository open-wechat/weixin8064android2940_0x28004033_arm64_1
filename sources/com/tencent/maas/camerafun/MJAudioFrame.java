package com.tencent.maas.camerafun;

import com.tencent.maas.model.time.MJTimeRange;
import java.nio.ByteBuffer;
import qf.a;
import qf.b;

/* loaded from: classes6.dex */
public class MJAudioFrame {

    /* renamed from: a, reason: collision with root package name */
    public final int f29317a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29318b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29319c;

    /* renamed from: d, reason: collision with root package name */
    public final int f29320d;

    /* renamed from: e, reason: collision with root package name */
    public final ByteBuffer f29321e;

    /* renamed from: f, reason: collision with root package name */
    public final MJTimeRange f29322f;

    public MJAudioFrame(b bVar, int i16, a aVar, int i17, MJTimeRange mJTimeRange, ByteBuffer byteBuffer) {
        this.f29317a = bVar.f336392d;
        this.f29318b = i16;
        this.f29319c = aVar.f336389d;
        this.f29320d = i17;
        this.f29322f = mJTimeRange;
        this.f29321e = byteBuffer;
    }

    public ByteBuffer getAudioData() {
        return this.f29321e;
    }

    public int getChannelCount() {
        return this.f29319c;
    }

    public int getSampleCountPerChannel() {
        return this.f29320d;
    }

    public int getSampleFormat() {
        return this.f29317a;
    }

    public int getSampleRate() {
        return this.f29318b;
    }

    public MJTimeRange getTimeRange() {
        return this.f29322f;
    }
}
