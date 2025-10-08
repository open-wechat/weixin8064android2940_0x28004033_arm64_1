package ra5;

import com.tencent.mm.xeffect.effect.IStickerDecoder;
import com.tencent.mm.xeffect.effect.IStickerDecoderFactory;

/* loaded from: classes8.dex */
public final class e implements IStickerDecoderFactory {
    @Override // com.tencent.mm.xeffect.effect.IStickerDecoderFactory
    public IStickerDecoder getDecoder(String path) {
        kotlin.jvm.internal.o.h(path, "path");
        return new v(path);
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoderFactory
    public IStickerDecoder getDecoder(byte[] bytes) {
        kotlin.jvm.internal.o.h(bytes, "bytes");
        return new v(bytes);
    }
}
