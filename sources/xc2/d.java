package xc2;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import wq4.lk2;

/* loaded from: classes.dex */
public final class d implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f422336d;

    public d(l lVar) {
        this.f422336d = lVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        lk2 lk2Var;
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        e eVar = e.f422337a;
        StringBuilder sb6 = new StringBuilder("receive notification path ");
        sb6.append(aVar.f99561e);
        sb6.append(", show = ");
        sb6.append(aVar.f99557a);
        sb6.append(", group id = ");
        ra raVar = aVar.f99559c;
        sb6.append((raVar == null || (lk2Var = raVar.field_ctrInfo) == null) ? null : lk2Var.f404148u);
        m2.j("FinderLiveRedDotNotifier", sb6.toString(), null);
        this.f422336d.invoke(aVar);
    }
}
