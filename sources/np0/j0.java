package np0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class j0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f313137d;

    public j0(j2 j2Var) {
        this.f313137d = j2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((MJTime) obj) == null) {
            return;
        }
        this.f313137d.E4();
    }
}
