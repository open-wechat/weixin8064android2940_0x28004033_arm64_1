package com.tencent.mm.storage;

/* loaded from: classes4.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f183783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f183784e;

    public t(u uVar, int i16) {
        this.f183783d = uVar;
        this.f183784e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f183783d;
        uVar.x0();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (int i16 = 0; i16 < this.f183784e; i16++) {
            r rVar = new r();
            long j16 = i16 + jCurrentTimeMillis;
            rVar.field_aId = String.valueOf(j16);
            rVar.field_msgId = j16;
            rVar.field_exposeTime = jCurrentTimeMillis;
            uVar.G0(rVar);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAdInfoStorage", "mockExposeAdCount traceId=" + rVar.field_aId, null);
        }
    }
}
