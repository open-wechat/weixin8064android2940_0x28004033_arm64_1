package to2;

import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class g implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public static final g f366217d = new g();

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        j9 j9Var = (j9) obj;
        ra raVar = j9Var.f99559c;
        if (raVar != null && j9Var.f99557a) {
            StringBuilder sb6 = new StringBuilder("[observeForever] tipsId=");
            sb6.append(raVar.field_tipsId);
            sb6.append(", ignore_freq_limit=");
            kr2 kr2Var = j9Var.f99558b;
            sb6.append(kr2Var != null ? Integer.valueOf(kr2Var.f403384s) : null);
            sb6.append(", cacheChangeTabOption=");
            sb6.append(kr2Var != null ? Integer.valueOf(kr2Var.f403390y) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AlternateRedDotVM", sb6.toString(), null);
        }
    }
}
