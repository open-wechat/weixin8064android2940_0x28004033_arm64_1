package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public final class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f292572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f292573e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f292574f;

    public z1(CleanCacheUI cleanCacheUI, List list, ArrayList arrayList) {
        this.f292572d = cleanCacheUI;
        this.f292573e = list;
        this.f292574f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CleanCacheUI cleanCacheUI = this.f292572d;
        cleanCacheUI.f90299h = this.f292573e;
        f0 f0Var = cleanCacheUI.f90297f;
        if (f0Var != null) {
            f0Var.g(3, this.f292574f);
        }
    }
}
