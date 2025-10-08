package p;

import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import ka2.w;
import wa2.l0;

/* loaded from: classes15.dex */
public final class c implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f323549d;

    public c(w wVar) {
        this.f323549d = wVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        m2.j("FinderLiveMicCoverPlugin", "receive micTagChangeListener", null);
        Iterator it = this.f323549d.x1().u().iterator();
        while (it.hasNext()) {
            ((l0) it.next()).g();
        }
    }
}
