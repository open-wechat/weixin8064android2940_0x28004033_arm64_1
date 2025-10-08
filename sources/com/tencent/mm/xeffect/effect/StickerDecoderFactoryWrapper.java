package com.tencent.mm.xeffect.effect;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/xeffect/effect/StickerDecoderFactoryWrapper;", "Lcom/tencent/mm/xeffect/effect/IStickerDecoderFactory;", "factory", "(Lcom/tencent/mm/xeffect/effect/IStickerDecoderFactory;)V", "getFactory", "()Lcom/tencent/mm/xeffect/effect/IStickerDecoderFactory;", "getDecoder", "Lcom/tencent/mm/xeffect/effect/IStickerDecoder;", "bytes", "", ConstantsKinda.INTENT_LITEAPP_PATH, "", "renderlib_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes8.dex */
public final class StickerDecoderFactoryWrapper implements IStickerDecoderFactory {
    private final IStickerDecoderFactory factory;

    public StickerDecoderFactoryWrapper(IStickerDecoderFactory factory) {
        o.h(factory, "factory");
        this.factory = factory;
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoderFactory
    public IStickerDecoder getDecoder(String path) {
        o.h(path, "path");
        return new StickerDecoderWrapper(this.factory.getDecoder(path));
    }

    public final IStickerDecoderFactory getFactory() {
        return this.factory;
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoderFactory
    public IStickerDecoder getDecoder(byte[] bytes) {
        o.h(bytes, "bytes");
        return new StickerDecoderWrapper(this.factory.getDecoder(bytes));
    }
}
