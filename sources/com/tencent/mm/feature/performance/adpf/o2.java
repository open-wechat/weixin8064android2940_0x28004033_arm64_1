package com.tencent.mm.feature.performance.adpf;

import android.os.Handler;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes8.dex */
public final class o2 extends com.tencent.matrix.lifecycle.g {
    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        Handler handlerA = a2.a();
        n2 n2Var = n2.f63508d;
        handlerA.removeCallbacks(n2Var);
        Handler handlerA2 = a2.a();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        handlerA2.postDelayed(n2Var, CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL * 10);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        Handler handlerA = a2.a();
        n2 n2Var = n2.f63508d;
        handlerA.removeCallbacks(n2Var);
        Handler handlerA2 = a2.a();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        handlerA2.postDelayed(n2Var, CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL * 10);
    }
}
