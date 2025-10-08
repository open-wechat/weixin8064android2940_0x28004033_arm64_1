package com.tencent.mm.plugin.finder.live.widget;

/* renamed from: com.tencent.mm.plugin.finder.live.widget.if, reason: invalid class name */
/* loaded from: classes.dex */
public final class Cif extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f112088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jf f112089e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cif(long j16, jf jfVar) {
        super(2);
        this.f112088d = j16;
        this.f112089e = jfVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        long j16 = this.f112088d;
        if (jLongValue2 != j16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansJoinWidget", "updateWecoinBalance: requestId not match, requestId:" + jLongValue2 + ", wecoinBalanceRequestId:" + j16, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansJoinWidget", "updateWecoinBalance wecoinBalance:" + jLongValue, null);
            jf jfVar = this.f112089e;
            jfVar.f112199y = jLongValue;
            jfVar.f112190p.setText(String.valueOf(jLongValue));
            jfVar.f112195u = true;
        }
        return oh5.f0.f319900a;
    }
}
