package os0;

import ls0.pc;

/* loaded from: classes4.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f322071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f322072e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(kotlinx.coroutines.q2 q2Var, String str, long j16) {
        super(1);
        this.f322071d = q2Var;
        this.f322072e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "callSessionSnapshotAndExportClipBundle: invokeOnCancellation", null);
        kotlinx.coroutines.o2.a(this.f322071d, null, 1, null);
        pc.i("263", this.f322072e, null, true, 0, 20, null);
        return oh5.f0.f319900a;
    }
}
