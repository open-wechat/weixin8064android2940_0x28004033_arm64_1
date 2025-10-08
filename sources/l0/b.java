package l0;

import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.f1;

/* loaded from: classes12.dex */
public class b extends f1 {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ ActionMenuItemView f294854p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f294854p = actionMenuItemView;
    }

    @Override // androidx.appcompat.widget.f1
    public k0 b() {
        androidx.appcompat.widget.i iVar;
        c cVar = this.f294854p.f5122o;
        if (cVar == null || (iVar = ((androidx.appcompat.widget.j) cVar).f5472a.B) == null) {
            return null;
        }
        return iVar.a();
    }

    @Override // androidx.appcompat.widget.f1
    public boolean c() {
        k0 k0VarB;
        ActionMenuItemView actionMenuItemView = this.f294854p;
        q qVar = actionMenuItemView.f5120m;
        return qVar != null && qVar.d(actionMenuItemView.f5117g) && (k0VarB = b()) != null && k0VarB.isShowing();
    }
}
