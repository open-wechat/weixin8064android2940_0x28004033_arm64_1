package y45;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar$LayoutParams;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class g0 extends androidx.appcompat.app.b {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.app.b f429835a;

    /* renamed from: b, reason: collision with root package name */
    public View f429836b;

    public g0(androidx.appcompat.app.b bVar) {
        this.f429835a = bVar;
    }

    public static androidx.appcompat.app.b N(androidx.appcompat.app.b bVar) {
        return bVar == null ? bVar : new g0(bVar);
    }

    @Override // androidx.appcompat.app.b
    public void B(boolean z16) {
        this.f429835a.B(z16);
    }

    @Override // androidx.appcompat.app.b
    public void C(int i16) {
        this.f429835a.C(i16);
    }

    @Override // androidx.appcompat.app.b
    public void D(boolean z16) {
        this.f429835a.D(z16);
    }

    @Override // androidx.appcompat.app.b
    public void E(boolean z16) {
        this.f429835a.E(z16);
    }

    @Override // androidx.appcompat.app.b
    public void F(boolean z16) {
        this.f429835a.F(z16);
    }

    @Override // androidx.appcompat.app.b
    public void G(float f16) {
        this.f429835a.G(f16);
    }

    @Override // androidx.appcompat.app.b
    public void H(int i16) {
        this.f429835a.H(i16);
    }

    @Override // androidx.appcompat.app.b
    public void I(Drawable drawable) {
        this.f429835a.I(drawable);
    }

    @Override // androidx.appcompat.app.b
    public void L() {
        this.f429835a.L();
    }

    public final void O() {
        androidx.appcompat.app.b bVar = this.f429835a;
        if (bVar.j() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActionBarProxy", "updateMenuView, getCustomView is null.", null);
            this.f429836b = null;
            return;
        }
        ViewGroup viewGroup = (ViewGroup) bVar.j().findViewById(R.id.coz);
        if (viewGroup == null) {
            this.f429836b = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActionBarProxy", "preSetCustomView, mActionbar.customMenuContainerOutside is null.", null);
            return;
        }
        View viewFindViewById = viewGroup.findViewById(R.id.coy);
        if (!(viewFindViewById instanceof ViewGroup)) {
            this.f429836b = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActionBarProxy", "preSetCustomView, menuView no instanceof ViewGroup.", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActionBarProxy", "preSetCustomView,, ((ViewGroup)menuView).getChildCount(): " + ((ViewGroup) viewFindViewById).getChildCount() + ", menuView = " + viewFindViewById, null);
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.coy);
        this.f429836b = viewFindViewById2;
        P(viewFindViewById2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActionBarProxy", "preSetCustomView, menuViewCache: " + this.f429836b, null);
    }

    public final void P(View view) {
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActionBarProxy", "removeParentHold, menuView is hasparent, has ? " + view.getParent(), null);
        }
    }

    public final void Q() {
        View viewJ = this.f429835a.j();
        if (viewJ == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActionBarProxy", "updateMenuView, getCustomView is null.", null);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) viewJ.findViewById(R.id.coz);
        if (viewGroup == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActionBarProxy", "updateMenuView, customMenuContainerOutside is null.", null);
            return;
        }
        if (!(this.f429836b instanceof ViewGroup)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActionBarProxy", "preSetCustomView, menuView no instanceof ViewGroup.", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActionBarProxy", "updateMenuView, menuViewCache = ." + this.f429836b + ", menuView childCount = " + ((ViewGroup) this.f429836b).getChildCount() + ", customMenuContainerOutside = " + viewGroup, null);
        P(this.f429836b);
        viewGroup.removeAllViews();
        viewGroup.addView(this.f429836b);
    }

    @Override // androidx.appcompat.app.b
    public View j() {
        return this.f429835a.j();
    }

    @Override // androidx.appcompat.app.b
    public int k() {
        return this.f429835a.k();
    }

    @Override // androidx.appcompat.app.b
    public int l() {
        return this.f429835a.l();
    }

    @Override // androidx.appcompat.app.b
    public Context m() {
        return this.f429835a.m();
    }

    @Override // androidx.appcompat.app.b
    public CharSequence n() {
        return this.f429835a.n();
    }

    @Override // androidx.appcompat.app.b
    public void o() {
        this.f429835a.o();
    }

    @Override // androidx.appcompat.app.b
    public boolean q() {
        return this.f429835a.q();
    }

    @Override // androidx.appcompat.app.b
    public void w(Drawable drawable) {
        this.f429835a.w(drawable);
    }

    @Override // androidx.appcompat.app.b
    public void x(int i16) {
        O();
        this.f429835a.x(i16);
        Q();
    }

    @Override // androidx.appcompat.app.b
    public void y(View view) {
        O();
        this.f429835a.y(view);
        Q();
    }

    @Override // androidx.appcompat.app.b
    public void z(View view, ActionBar$LayoutParams actionBar$LayoutParams) {
        O();
        this.f429835a.z(view, actionBar$LayoutParams);
        Q();
    }
}
