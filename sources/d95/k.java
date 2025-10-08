package d95;

import android.media.MediaCodec;
import oh5.f0;

/* loaded from: classes5.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaCodec f209326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f209327e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(MediaCodec mediaCodec, int i16) {
        super(1);
        this.f209326d = mediaCodec;
        this.f209327e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws MediaCodec.CryptoException {
        o it = (o) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f209326d.queueInputBuffer(this.f209327e, 0, it.f209340a, it.f209341b, 0);
        return f0.f319900a;
    }
}
