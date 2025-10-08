package cn2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class q extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f25469d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar) {
        super(2);
        this.f25469d = tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        h hVar = t.f25474v;
        m2.j("MicroMsg.FinderRecordBeautifyPlugin", "onSeekChanging key=" + iIntValue + " seek=" + iIntValue2, null);
        t tVar = this.f25469d;
        tVar.g(iIntValue, iIntValue2);
        tVar.f();
        tVar.b().putInt(tVar.d(tVar.f25489q, iIntValue), iIntValue2);
        if (iIntValue2 == tVar.c(tVar.f25489q, iIntValue)) {
            tVar.f25493u.vibrate(10L);
        }
        return oh5.f0.f319900a;
    }
}
