package com.tencent.maas.analytics;

import java.nio.ByteBuffer;
import pf.a;

/* loaded from: classes6.dex */
public class MJAnalyticsEvent {

    /* renamed from: a, reason: collision with root package name */
    public final a f29309a;

    /* renamed from: b, reason: collision with root package name */
    public final ByteBuffer f29310b;

    public MJAnalyticsEvent(a aVar, ByteBuffer byteBuffer) {
        this.f29309a = aVar;
        this.f29310b = byteBuffer == null ? null : ByteBuffer.allocate(byteBuffer.limit()).put(byteBuffer);
    }

    public static MJAnalyticsEvent createFrom(int i16, ByteBuffer byteBuffer) {
        a aVar;
        a[] aVarArrValues = a.values();
        int length = aVarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                aVar = a.General;
                break;
            }
            aVar = aVarArrValues[i17];
            if (aVar.f326824d == i16) {
                break;
            }
            i17++;
        }
        return new MJAnalyticsEvent(aVar, byteBuffer);
    }

    public ByteBuffer getPBData() {
        return this.f29310b;
    }
}
