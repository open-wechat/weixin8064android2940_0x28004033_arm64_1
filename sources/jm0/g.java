package jm0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f280969d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f280969d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.MediaCodecAACEncoderAsync", "checkDelayFinishEncoder, isEnd:" + this.f280969d.f280951e, null);
        this.f280969d.b();
        return f0.f319900a;
    }
}
