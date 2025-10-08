package cp0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class d3 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f204768d;

    public d3(f fVar) {
        this.f204768d = fVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        MJTime mJTime = (MJTime) obj;
        kotlin.jvm.internal.o.d(mJTime);
        this.f204768d.setCurrentTime(mJTime);
    }
}
