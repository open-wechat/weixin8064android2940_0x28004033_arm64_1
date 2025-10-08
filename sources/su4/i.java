package su4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class i extends d implements c65.a {

    /* renamed from: d */
    public c f359251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(c65.b bVar, String lensId, c cVar) {
        super(bVar, lensId, cVar);
        kotlin.jvm.internal.o.g(lensId, "lensId");
        this.f359251d = cVar;
        if (bVar != null) {
            bVar.keep(this);
        }
        Bundle bundle = new Bundle();
        bundle.putString("data", lensId);
        d0.d(a3.f181961b, bundle, p.class, new h(lensId, this));
    }

    @Override // c65.a
    public void dead() {
        m2.j("MicroMsg.GetLensInfoTask", "dead: ", null);
        this.f359251d = null;
    }
}
