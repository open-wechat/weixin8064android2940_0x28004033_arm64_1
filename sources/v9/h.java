package v9;

import android.view.SubMenu;

/* loaded from: classes12.dex */
public class h extends l0.r {
    @Override // l0.r, android.view.Menu
    public SubMenu addSubMenu(int i16, int i17, int i18, CharSequence charSequence) {
        l0.u uVar = (l0.u) a(i16, i17, i18, charSequence);
        v vVar = new v(this.f294945d, this, uVar);
        uVar.f294983u = vVar;
        vVar.setHeaderTitle(uVar.f294973h);
        return vVar;
    }
}
