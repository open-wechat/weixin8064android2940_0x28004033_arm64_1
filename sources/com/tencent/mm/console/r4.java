package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.matrix.trace.tracer.SignalAnrTracer;

/* loaded from: classes6.dex */
public class r4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        SignalAnrTracer.j();
    }
}
