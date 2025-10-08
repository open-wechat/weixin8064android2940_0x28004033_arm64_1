package o82;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.DiffMutableLiveData;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements k0 {

    /* renamed from: d */
    public final k0 f317313d;

    /* renamed from: e */
    public Object f317314e;

    /* renamed from: f */
    public final /* synthetic */ DiffMutableLiveData f317315f;

    public e(DiffMutableLiveData diffMutableLiveData, k0 originObserver) {
        o.g(originObserver, "originObserver");
        this.f317315f = diffMutableLiveData;
        this.f317313d = originObserver;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        DiffMutableLiveData diffMutableLiveData = this.f317315f;
        p pVar = diffMutableLiveData.f105768e;
        if (pVar != null ? ((Boolean) pVar.invoke(this.f317314e, obj)).booleanValue() : o.b(this.f317314e, obj)) {
            diffMutableLiveData.getClass();
        } else {
            this.f317314e = obj;
            this.f317313d.onChanged(obj);
        }
    }
}
