package com.tencent.mm.ui;

import com.tencent.mm.autogen.events.TraceOperationEvent;
import dl.cz;

/* loaded from: classes11.dex */
public abstract class mj {
    public static void a(int i16, String str) {
        if (com.tencent.mm.sdk.event.d.f181880d != null) {
            TraceOperationEvent traceOperationEvent = new TraceOperationEvent();
            cz czVar = traceOperationEvent.f52239g;
            czVar.getClass();
            czVar.f212525a = i16;
            traceOperationEvent.e();
        }
    }
}
