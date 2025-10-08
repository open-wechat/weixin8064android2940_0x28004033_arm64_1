package s72;

import android.widget.PopupWindow;
import qb2.fd;

/* loaded from: classes2.dex */
public final class p0 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t72.a f353199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uo.a f353200e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ uo.h f353201f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ fd f353202g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v0 f353203h;

    public p0(t72.a aVar, uo.a aVar2, uo.h hVar, fd fdVar, v0 v0Var) {
        this.f353199d = aVar;
        this.f353200e = aVar2;
        this.f353201f = hVar;
        this.f353202g = fdVar;
        this.f353203h = v0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        t72.p bulletManager;
        this.f353199d.f361992d.setBackground(null);
        this.f353200e.f374546x = true;
        this.f353201f.f374540r = false;
        this.f353199d.g(this.f353202g);
        t72.k kVar = this.f353203h.f353394g;
        if (kVar == null || (bulletManager = kVar.getBulletManager()) == null) {
            return;
        }
        bulletManager.a().d(this.f353200e, this.f353199d);
    }
}
