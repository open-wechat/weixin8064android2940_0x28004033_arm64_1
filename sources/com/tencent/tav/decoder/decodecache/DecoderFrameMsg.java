package com.tencent.tav.decoder.decodecache;

import com.tencent.tav.coremedia.CMTime;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes13.dex */
class DecoderFrameMsg {
    final CountDownLatch finishWait;
    final CMTime time;

    public DecoderFrameMsg(CMTime cMTime, CountDownLatch countDownLatch) {
        this.time = cMTime;
        this.finishWait = countDownLatch;
    }
}
