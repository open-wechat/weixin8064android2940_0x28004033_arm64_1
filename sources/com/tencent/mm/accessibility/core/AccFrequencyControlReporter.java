package com.tencent.mm.accessibility.core;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kq1.a;
import lq1.v;
import yy0.i0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/accessibility/core/AccFrequencyControlReporter;", "Lyy0/i0;", "Loh5/f0;", "realReport", "<init>", "()V", "feature-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class AccFrequencyControlReporter extends i0 {
    @Override // yy0.i0
    public void realReport() {
        m2.j(getTAG(), "realReport", null);
        ((a) ((v) n0.c(v.class))).lc(getEventId(), onReportParams(), getRouteRule());
    }
}
