package sc1;

import com.tencent.mm.plugin.appbrand.ui.authrize.OnWxaAuthorizeScopeModifyEvent;
import java.util.ArrayList;
import java.util.List;
import wq4.n37;
import wq4.ya;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f354667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OnWxaAuthorizeScopeModifyEvent f354668e;

    public b(c cVar, OnWxaAuthorizeScopeModifyEvent onWxaAuthorizeScopeModifyEvent) {
        this.f354667d = cVar;
        this.f354668e = onWxaAuthorizeScopeModifyEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.l lVar = this.f354667d.f354671d;
        OnWxaAuthorizeScopeModifyEvent onWxaAuthorizeScopeModifyEvent = this.f354668e;
        String str = onWxaAuthorizeScopeModifyEvent.f84288g;
        List<ya> list = onWxaAuthorizeScopeModifyEvent.f84289h;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (ya yaVar : list) {
            n37 n37Var = new n37();
            n37Var.f405359d = yaVar.f415023d;
            n37Var.f405360e = yaVar.f415024e;
            boolean z16 = true;
            if (1 != yaVar.f415025f) {
                z16 = false;
            }
            arrayList.add(new o(n37Var, z16));
        }
        lVar.invoke(new x(str, arrayList));
    }
}
