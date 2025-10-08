package com.tencent.tavkit.composition.resource;

import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;

/* loaded from: classes13.dex */
public class TAVEmptyResource extends TAVResource {
    private boolean insertTimeRange;

    public TAVEmptyResource(CMTime cMTime) {
        this(cMTime, true);
    }

    public void setInsertTimeRange(boolean z16) {
        this.insertTimeRange = z16;
    }

    @Override // com.tencent.tavkit.composition.resource.TAVResource
    public TrackInfo trackInfoForType(int i16, int i17) {
        if (this.insertTimeRange) {
            return super.trackInfoForType(i16, i17);
        }
        return null;
    }

    public TAVEmptyResource(CMTime cMTime, boolean z16) {
        this.insertTimeRange = z16;
        this.duration = cMTime;
        this.sourceTimeRange = new CMTimeRange(CMTime.CMTimeZero, cMTime);
    }

    @Override // com.tencent.tavkit.composition.resource.TAVResource
    /* renamed from: clone */
    public TAVResource mo301clone() {
        TAVEmptyResource tAVEmptyResource = new TAVEmptyResource(this.duration.m291clone());
        tAVEmptyResource.sourceTimeRange = this.sourceTimeRange.m292clone();
        tAVEmptyResource.scaledDuration = this.scaledDuration.m291clone();
        return tAVEmptyResource;
    }
}
