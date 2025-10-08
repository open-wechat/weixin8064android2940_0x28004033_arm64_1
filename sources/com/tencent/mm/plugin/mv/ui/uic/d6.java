package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes9.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h6 f142283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(h6 h6Var) {
        super(2);
        this.f142283d = h6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        r64.a mediaInfo = (r64.a) obj2;
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        long j16 = jLongValue - mediaInfo.f342878n;
        long j17 = mediaInfo.f342879o;
        if (j17 <= 0) {
            j17 = mediaInfo.f342871g;
        }
        h6 h6Var = this.f142283d;
        di5.p pVar = h6Var.f142368h;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(j16), Long.valueOf(j17));
        }
        di5.l lVar = h6Var.f142369i;
        if (lVar != null) {
            lVar.invoke(Long.valueOf(jLongValue));
        }
        return oh5.f0.f319900a;
    }
}
