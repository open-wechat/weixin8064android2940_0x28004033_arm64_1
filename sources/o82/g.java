package o82;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;

/* loaded from: classes3.dex */
public final class g implements k0 {

    /* renamed from: d */
    public final /* synthetic */ LiveMutableData f317317d;

    /* renamed from: e */
    public final /* synthetic */ k0 f317318e;

    public g(LiveMutableData liveMutableData, k0 k0Var) {
        this.f317317d = liveMutableData;
        this.f317318e = k0Var;
    }

    @Override // androidx.lifecycle.k0
    public final void onChanged(Object obj) {
        if (this.f317317d.f105769d) {
            return;
        }
        this.f317318e.onChanged(obj);
    }
}
