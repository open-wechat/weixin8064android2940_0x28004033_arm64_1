package tb4;

import android.os.Bundle;

/* loaded from: classes7.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ui3.z f363338d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(ui3.z zVar) {
        super(1);
        this.f363338d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        Bundle bundle = new Bundle();
        bundle.putFloat("EDIT_TRACK_DURATION_SCALE", fFloatValue);
        this.f363338d.l(ui3.y.f373214f2, bundle);
        return oh5.f0.f319900a;
    }
}
