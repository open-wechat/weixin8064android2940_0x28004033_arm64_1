package gk;

import android.graphics.Rect;

/* loaded from: classes13.dex */
public class m implements v65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f247796a;

    public m(u uVar) {
        this.f247796a = uVar;
    }

    @Override // v65.e
    public void b() {
        u uVar = this.f247796a;
        if (uVar.d() == null) {
            return;
        }
        if (((ul.d) uVar.d()).f373949f.isIdentity()) {
            ul.d dVar = (ul.d) uVar.d();
            dVar.f373949f.set(uVar.h());
        }
        Rect rect = new Rect();
        qq4.q qVar = uVar.f247721a;
        if (((qq4.n) qVar).f339134f == null) {
            rect.set(0, 0, ((qq4.n) qVar).f339129a.getBaseBoardView().getBoardRect().width(), ((qq4.n) uVar.f247721a).f339129a.getBaseBoardView().getBoardRect().height());
        } else {
            rect.set(0, 0, ((qq4.n) qVar).f339134f.getWidth(), ((qq4.n) uVar.f247721a).f339134f.getHeight());
        }
        ((qq4.n) uVar.f247721a).f339129a.getBaseBoardView().j(rect);
        u.F(uVar, 200L, true, false);
        u.G(uVar);
        uVar.r();
    }

    @Override // v65.e
    public void onStart() {
        u uVar = this.f247796a;
        uVar.C = false;
        uVar.N = false;
    }
}
