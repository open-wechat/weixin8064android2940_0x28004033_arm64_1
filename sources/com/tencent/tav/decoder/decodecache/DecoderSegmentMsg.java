package com.tencent.tav.decoder.decodecache;

/* loaded from: classes13.dex */
class DecoderSegmentMsg {
    final RequestStatus callbackObject;
    final CacheSegment segment;

    public DecoderSegmentMsg(CacheSegment cacheSegment, RequestStatus requestStatus) {
        this.segment = cacheSegment;
        this.callbackObject = requestStatus;
    }
}
