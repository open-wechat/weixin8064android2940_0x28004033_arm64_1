package com.tencent.tav.core;

import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.coremedia.CMTimeRange;
import java.util.List;

/* loaded from: classes13.dex */
public class EmptyReaderOutput extends AssetReaderOutput {
    @Override // com.tencent.tav.core.AssetReaderOutput
    public void markConfigurationAsFinal() {
    }

    @Override // com.tencent.tav.core.AssetReaderOutput
    public CMSampleBuffer nextSampleBuffer(boolean z16) {
        return new CMSampleBuffer(CMSampleState.fromError(-1L));
    }

    @Override // com.tencent.tav.core.AssetReaderOutput
    public void release() {
    }

    @Override // com.tencent.tav.core.AssetReaderOutput
    public void resetForReadingTimeRanges(List<CMTimeRange> list) {
    }
}
