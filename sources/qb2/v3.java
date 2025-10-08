package qb2;

import wq4.oi3;

/* loaded from: classes.dex */
public final class v3 implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f335020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.p f335021b;

    public v3(long j16, di5.p pVar) {
        this.f335020a = j16;
        this.f335021b = pVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        StringBuilder sb6 = new StringBuilder("[WeCoin] getWeCoinBalance onFailed,errorType:");
        sb6.append(i16);
        sb6.append(",errorCode:");
        sb6.append(i17);
        sb6.append(",msg:");
        sb6.append(str);
        sb6.append(", requestId:");
        long j16 = this.f335020a;
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", sb6.toString(), null);
        di5.p pVar = this.f335021b;
        if (pVar != null) {
            pVar.invoke(-1L, Long.valueOf(j16));
        }
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        oi3 data = (oi3) obj;
        kotlin.jvm.internal.o.g(data, "data");
        StringBuilder sb6 = new StringBuilder("[WeCoin] getWeCoinBalance onSuccess,data:");
        sb6.append(data.f406582d);
        sb6.append(", requestId:");
        long j16 = this.f335020a;
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", sb6.toString(), null);
        di5.p pVar = this.f335021b;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(data.f406582d), Long.valueOf(j16));
        }
    }
}
