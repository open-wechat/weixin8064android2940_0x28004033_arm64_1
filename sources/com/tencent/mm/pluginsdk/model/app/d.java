package com.tencent.mm.pluginsdk.model.app;

/* loaded from: classes7.dex */
public class d extends gl.q {

    /* renamed from: y0, reason: collision with root package name */
    public static final ht4.e0 f178625y0 = gl.q.initAutoDBInfo(d.class);

    public d() {
        this.field_netTimes = 0L;
    }

    @Override // gl.q, ht4.f0
    public ht4.e0 getDBInfo() {
        return f178625y0;
    }

    public boolean y0() {
        long j16 = this.field_totalLen;
        return j16 > 0 && this.field_offset == j16;
    }
}
