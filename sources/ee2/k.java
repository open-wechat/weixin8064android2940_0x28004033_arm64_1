package ee2;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f220642d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r2 f220643e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(boolean z16, r2 r2Var) {
        super(1);
        this.f220642d = z16;
        this.f220643e = r2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_START_BY_MINI_WINDOW", this.f220642d);
            td2.b bVar = this.f220643e.f389178c;
            if (bVar != null) {
                bVar.statusChange(aj0.b.f3784n, bundle);
            }
        }
        return oh5.f0.f319900a;
    }
}
