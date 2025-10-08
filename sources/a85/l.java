package a85;

import android.media.MediaCodec;
import oh5.f0;

/* loaded from: classes5.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaCodec f1608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1609e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MediaCodec mediaCodec, int i16) {
        super(1);
        this.f1608d = mediaCodec;
        this.f1609e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws MediaCodec.CryptoException {
        p it = (p) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f1608d.queueInputBuffer(this.f1609e, 0, it.f1622a, it.f1623b, 0);
        return f0.f319900a;
    }
}
