package io1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class u0 implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jo1.f f271687a;

    public u0(jo1.f fVar) {
        this.f271687a = fVar;
    }

    @Override // io1.o
    public void a(int i16, long j16) {
        if (i16 == 6) {
            m2.j("MicroMsg.ReportCleanStatus", "Scan done", null);
            this.f271687a.a(Boolean.TRUE);
        }
    }

    @Override // io1.o
    public void b(int i16, int i17, int i18) {
    }

    @Override // io1.o
    public void onCancelled() {
        m2.s("MicroMsg.ReportCleanStatus", "Scan cancelled", null);
        this.f271687a.a(Boolean.FALSE);
    }
}
