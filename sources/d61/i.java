package d61;

import com.tencent.mm.plugin.appbrand.v0;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class i extends v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f208315d;

    public i(w wVar) {
        this.f208315d = wVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        ((ConcurrentHashMap) w.f208348d).remove(this.f208315d.f208350a);
    }
}
