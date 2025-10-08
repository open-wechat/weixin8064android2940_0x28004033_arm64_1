package e8;

import android.media.MediaCodec;
import j9.d0;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a */
    public byte[] f219604a;

    /* renamed from: b */
    public int[] f219605b;

    /* renamed from: c */
    public int[] f219606c;

    /* renamed from: d */
    public final MediaCodec.CryptoInfo f219607d;

    /* renamed from: e */
    public final c f219608e;

    public d() {
        int i16 = d0.f278579a;
        MediaCodec.CryptoInfo cryptoInfo = i16 >= 16 ? new MediaCodec.CryptoInfo() : null;
        this.f219607d = cryptoInfo;
        this.f219608e = i16 >= 24 ? new c(cryptoInfo, null) : null;
    }
}
