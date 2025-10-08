package ub4;

import android.os.Bundle;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f371936d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r rVar) {
        super(1);
        this.f371936d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Bundle bundle = new Bundle();
        bundle.putInt("EDIT_CROP_VIDEO_CURRENT_TIME_INT", (int) jLongValue);
        r rVar = this.f371936d;
        rVar.f289929d.l(ui3.y.H, bundle);
        ui3.z.p(rVar.f289929d, ui3.y.f373236q1, null, 2, null);
        return oh5.f0.f319900a;
    }
}
