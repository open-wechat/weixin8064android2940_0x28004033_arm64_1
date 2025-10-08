package pl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import tw4.t4;

/* loaded from: classes10.dex */
public final class x2 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ur4.d f328334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ll3.d f328335e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d3 f328336f;

    public x2(ur4.d dVar, ll3.d dVar2, d3 d3Var) {
        this.f328334d = dVar;
        this.f328335e = dVar2;
        this.f328336f = d3Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ur4.d instance = this.f328334d;
        if (i16 == 0) {
            v55.c1 c1Var = v55.c1.f378898a;
            kotlin.jvm.internal.o.f(instance, "$instance");
            c1Var.q(instance, 0);
        } else {
            v55.c1 c1Var2 = v55.c1.f378898a;
            kotlin.jvm.internal.o.f(instance, "$instance");
            c1Var2.q(instance, 1);
        }
        ll3.d dVar = (ll3.d) this.f328335e.F0();
        if (i16 == 0) {
            dVar.f298703g = "\u4ee5X\u5b9e\u9a8c\u4e3a\u4e3b";
        } else {
            dVar.f298703g = "\u4ee5\u7ef4\u4fee\u5382\u4e3a\u4e3b";
        }
        MvvmList mvvmList = this.f328336f.f328179d;
        if (mvvmList != null) {
            MvvmList.z(mvvmList, dVar, false, 2, null);
        }
    }
}
