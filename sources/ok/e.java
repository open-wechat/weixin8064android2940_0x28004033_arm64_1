package ok;

import com.tencent.mm.audio.mix.decode.IDecodeCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class e implements IDecodeCallback {

    /* renamed from: a */
    public final /* synthetic */ f f320306a;

    public e(f fVar) {
        this.f320306a = fVar;
    }

    @Override // com.tencent.mm.audio.mix.decode.IDecodeCallback
    public boolean onDecodeData(byte[] bArr, int i16, boolean z16) {
        Object[] objArr = {Integer.valueOf(i16)};
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecoderFFmpeg", "onDecodeData length:%d", objArr);
        nk.k kVar = this.f320306a.f320290e;
        if (kVar == null) {
            return false;
        }
        kVar.a(bArr);
        return false;
    }
}
