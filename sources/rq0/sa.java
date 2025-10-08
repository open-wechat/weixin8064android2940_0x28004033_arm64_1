package rq0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class sa implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f348338d;

    public sa(gb gbVar) {
        this.f348338d = gbVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        gb gbVar = this.f348338d;
        gb.P3(gbVar, (MJTime) gbVar.G3().F.getValue(), (MJTime) obj);
    }
}
