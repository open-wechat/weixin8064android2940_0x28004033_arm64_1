package com.tencent.mm.plugin.vlog.model;

import com.tencent.tav.extractor.ApiExtractorDelegate;
import com.tencent.tav.extractor.ExtractorDelegateFactory;
import com.tencent.tav.extractor.IExtractorDelegate;

/* loaded from: classes13.dex */
public final class f1 implements ExtractorDelegateFactory.IExtractorDelegateCreator {
    @Override // com.tencent.tav.extractor.ExtractorDelegateFactory.IExtractorDelegateCreator
    public IExtractorDelegate createExtractorDelegate() {
        return new ApiExtractorDelegate();
    }
}
