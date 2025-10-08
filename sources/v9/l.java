package v9;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.google.android.material.internal.NavigationMenuItemView;
import g4.o1;
import g4.x0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import l0.o0;

/* loaded from: classes12.dex */
public class l extends c2 {

    /* renamed from: d */
    public final ArrayList f380310d = new ArrayList();

    /* renamed from: e */
    public l0.u f380311e;

    /* renamed from: f */
    public boolean f380312f;

    /* renamed from: g */
    public final /* synthetic */ u f380313g;

    public l(u uVar) {
        this.f380313g = uVar;
        v();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f380310d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        n nVar = (n) this.f380310d.get(i16);
        if (nVar instanceof o) {
            return 2;
        }
        if (nVar instanceof m) {
            return 3;
        }
        if (nVar instanceof p) {
            return ((p) nVar).f380316a.hasSubMenu() ? 1 : 0;
        }
        throw new RuntimeException("Unknown item type.");
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        t tVar = (t) h3Var;
        int itemViewType = getItemViewType(i16);
        ArrayList arrayList = this.f380310d;
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                ((TextView) tVar.itemView).setText(((p) arrayList.get(i16)).f380316a.f294973h);
                return;
            } else {
                if (itemViewType != 2) {
                    return;
                }
                o oVar = (o) arrayList.get(i16);
                tVar.itemView.setPadding(0, oVar.f380314a, 0, oVar.f380315b);
                return;
            }
        }
        NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) tVar.itemView;
        u uVar = this.f380313g;
        navigationMenuItemView.setIconTintList(uVar.f380327p);
        if (uVar.f380325n) {
            navigationMenuItemView.setTextAppearance(uVar.f380324m);
        }
        ColorStateList colorStateList = uVar.f380326o;
        if (colorStateList != null) {
            navigationMenuItemView.setTextColor(colorStateList);
        }
        Drawable drawable = uVar.f380328q;
        Drawable drawableNewDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
        WeakHashMap weakHashMap = o1.f235921a;
        x0.q(navigationMenuItemView, drawableNewDrawable);
        p pVar = (p) arrayList.get(i16);
        navigationMenuItemView.setNeedsEmptyIcon(pVar.f380317b);
        navigationMenuItemView.setHorizontalPadding(uVar.f380329r);
        navigationMenuItemView.setIconPadding(uVar.f380330s);
        navigationMenuItemView.b(pVar.f380316a, 0);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        h3 qVar;
        u uVar = this.f380313g;
        if (i16 == 0) {
            qVar = new q(uVar.f380323i, viewGroup, uVar.f380333v);
        } else if (i16 == 1) {
            qVar = new s(uVar.f380323i, viewGroup);
        } else {
            if (i16 != 2) {
                if (i16 != 3) {
                    return null;
                }
                return new k(uVar.f380319e);
            }
            qVar = new r(uVar.f380323i, viewGroup);
        }
        return qVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(h3 h3Var) {
        t tVar = (t) h3Var;
        if (tVar instanceof q) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) tVar.itemView;
            FrameLayout frameLayout = navigationMenuItemView.F;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            navigationMenuItemView.E.setCompoundDrawables(null, null, null, null);
        }
    }

    public final void v() {
        boolean z16;
        if (this.f380312f) {
            return;
        }
        this.f380312f = true;
        ArrayList arrayList = this.f380310d;
        arrayList.clear();
        arrayList.add(new m());
        u uVar = this.f380313g;
        int size = uVar.f380320f.l().size();
        boolean z17 = false;
        int i16 = -1;
        int i17 = 0;
        boolean z18 = false;
        int size2 = 0;
        while (i17 < size) {
            l0.u uVar2 = (l0.u) uVar.f380320f.l().get(i17);
            if (uVar2.isChecked()) {
                w(uVar2);
            }
            if (uVar2.isCheckable()) {
                uVar2.f(z17);
            }
            if (uVar2.hasSubMenu()) {
                o0 o0Var = uVar2.f294983u;
                if (o0Var.hasVisibleItems()) {
                    if (i17 != 0) {
                        arrayList.add(new o(uVar.f380332u, z17 ? 1 : 0));
                    }
                    arrayList.add(new p(uVar2));
                    int size3 = o0Var.size();
                    int i18 = z17 ? 1 : 0;
                    int i19 = i18;
                    while (i18 < size3) {
                        l0.u uVar3 = (l0.u) o0Var.getItem(i18);
                        if (uVar3.isVisible()) {
                            if (i19 == 0 && uVar3.getIcon() != null) {
                                i19 = 1;
                            }
                            if (uVar3.isCheckable()) {
                                uVar3.f(z17);
                            }
                            if (uVar2.isChecked()) {
                                w(uVar2);
                            }
                            arrayList.add(new p(uVar3));
                        }
                        i18++;
                        z17 = false;
                    }
                    if (i19 != 0) {
                        int size4 = arrayList.size();
                        for (int size5 = arrayList.size(); size5 < size4; size5++) {
                            ((p) arrayList.get(size5)).f380317b = true;
                        }
                    }
                }
                z16 = true;
            } else {
                int i26 = uVar2.f294970e;
                if (i26 != i16) {
                    size2 = arrayList.size();
                    z18 = uVar2.getIcon() != null;
                    if (i17 != 0) {
                        size2++;
                        int i27 = uVar.f380332u;
                        arrayList.add(new o(i27, i27));
                    }
                } else {
                    if (!z18 && uVar2.getIcon() != null) {
                        int size6 = arrayList.size();
                        for (int i28 = size2; i28 < size6; i28++) {
                            ((p) arrayList.get(i28)).f380317b = true;
                        }
                        z16 = true;
                        z18 = true;
                    }
                    p pVar = new p(uVar2);
                    pVar.f380317b = z18;
                    arrayList.add(pVar);
                    i16 = i26;
                }
                z16 = true;
                p pVar2 = new p(uVar2);
                pVar2.f380317b = z18;
                arrayList.add(pVar2);
                i16 = i26;
            }
            i17++;
            z17 = false;
        }
        this.f380312f = z17 ? 1 : 0;
    }

    public void w(l0.u uVar) {
        if (this.f380311e == uVar || !uVar.isCheckable()) {
            return;
        }
        l0.u uVar2 = this.f380311e;
        if (uVar2 != null) {
            uVar2.setChecked(false);
        }
        this.f380311e = uVar;
        uVar.setChecked(true);
    }
}
