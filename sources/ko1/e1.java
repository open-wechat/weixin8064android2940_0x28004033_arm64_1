package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheProgressUI;
import java.util.Map;

/* loaded from: classes10.dex */
public final class e1 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ CleanCacheProgressUI f291964a;

    public e1(CleanCacheProgressUI cleanCacheProgressUI) {
        this.f291964a = cleanCacheProgressUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        if (!kotlin.jvm.internal.o.b(str, "view_clk")) {
            return ph5.q0.f327432d;
        }
        CleanCacheProgressUI cleanCacheProgressUI = this.f291964a;
        return ph5.c1.j(new oh5.l("cache_remove_size", Long.valueOf(cleanCacheProgressUI.f90290n)), new oh5.l("cache_removed_size", Long.valueOf(cleanCacheProgressUI.f90289m)));
    }
}
