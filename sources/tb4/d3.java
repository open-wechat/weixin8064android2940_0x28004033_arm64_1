package tb4;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ui3.z f363082d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(ui3.z zVar) {
        super(1);
        this.f363082d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Bundle bundle = new Bundle();
        bundle.putInt("PARAM_1_INT", iIntValue);
        this.f363082d.l(ui3.y.f373266z2, bundle);
        return oh5.f0.f319900a;
    }
}
