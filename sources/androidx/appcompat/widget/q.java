package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class q extends l0.d implements g4.d {
    public n A;
    public i B;
    public k C;
    public j D;
    public final o E;
    public int F;

    /* renamed from: p */
    public m f5530p;

    /* renamed from: q */
    public Drawable f5531q;

    /* renamed from: r */
    public boolean f5532r;

    /* renamed from: s */
    public boolean f5533s;

    /* renamed from: t */
    public boolean f5534t;

    /* renamed from: u */
    public int f5535u;

    /* renamed from: v */
    public int f5536v;

    /* renamed from: w */
    public int f5537w;

    /* renamed from: x */
    public boolean f5538x;

    /* renamed from: y */
    public final SparseBooleanArray f5539y;

    /* renamed from: z */
    public View f5540z;

    public q(Context context) {
        super(context, R.layout.ah, R.layout.ag);
        this.f5539y = new SparseBooleanArray();
        this.E = new o(this);
    }

    @Override // l0.g0
    public void a(l0.r rVar, boolean z16) {
        l();
        i iVar = this.B;
        if (iVar != null && iVar.b()) {
            iVar.f294877j.dismiss();
        }
        l0.f0 f0Var = this.f294860h;
        if (f0Var != null) {
            f0Var.a(rVar, z16);
        }
    }

    @Override // l0.g0
    public void b(Context context, l0.r rVar) {
        this.f294857e = context;
        LayoutInflater.from(context);
        this.f294858f = rVar;
        Resources resources = context.getResources();
        if (!this.f5534t) {
            this.f5533s = true;
        }
        int i16 = 2;
        this.f5535u = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i17 = configuration.screenWidthDp;
        int i18 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i17 > 600 || ((i17 > 960 && i18 > 720) || (i17 > 720 && i18 > 960))) {
            i16 = 5;
        } else if (i17 >= 500 || ((i17 > 640 && i18 > 480) || (i17 > 480 && i18 > 640))) {
            i16 = 4;
        } else if (i17 >= 360) {
            i16 = 3;
        }
        this.f5537w = i16;
        int measuredWidth = this.f5535u;
        if (this.f5533s) {
            if (this.f5530p == null) {
                m mVar = new m(this, this.f294856d);
                this.f5530p = mVar;
                if (this.f5532r) {
                    mVar.setImageDrawable(this.f5531q);
                    this.f5531q = null;
                    this.f5532r = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f5530p.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f5530p.getMeasuredWidth();
        } else {
            this.f5530p = null;
        }
        this.f5536v = measuredWidth;
        float f16 = resources.getDisplayMetrics().density;
        this.f5540z = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l0.g0
    public boolean c(l0.o0 o0Var) {
        View childAt;
        boolean z16;
        boolean z17 = false;
        if (!o0Var.hasVisibleItems()) {
            return false;
        }
        l0.o0 o0Var2 = o0Var;
        while (true) {
            l0.r rVar = o0Var2.F;
            if (rVar == this.f294858f) {
                break;
            }
            o0Var2 = (l0.o0) rVar;
        }
        ViewGroup viewGroup = (ViewGroup) this.f294863n;
        if (viewGroup == null) {
            childAt = 0;
        } else {
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                childAt = viewGroup.getChildAt(i16);
                if ((childAt instanceof l0.h0) && ((l0.h0) childAt).getItemData() == o0Var2.G) {
                    break;
                }
            }
            childAt = 0;
        }
        if (childAt == 0) {
            return false;
        }
        this.F = o0Var.G.f294969d;
        int size = o0Var.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size) {
                z16 = false;
                break;
            }
            MenuItem item = o0Var.getItem(i17);
            if (item.isVisible() && item.getIcon() != null) {
                z16 = true;
                break;
            }
            i17++;
        }
        i iVar = new i(this, this.f294857e, o0Var, childAt);
        this.B = iVar;
        iVar.f294875h = z16;
        l0.c0 c0Var = iVar.f294877j;
        if (c0Var != null) {
            c0Var.n(z16);
        }
        i iVar2 = this.B;
        if (iVar2.b()) {
            z17 = true;
        } else if (iVar2.f294873f != null) {
            iVar2.d(0, 0, false, false);
            z17 = true;
        }
        if (!z17) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
        l0.f0 f0Var = this.f294860h;
        if (f0Var != null) {
            f0Var.d(o0Var);
        }
        return true;
    }

    @Override // l0.g0
    public Parcelable d() {
        ActionMenuPresenter$SavedState actionMenuPresenter$SavedState = new ActionMenuPresenter$SavedState();
        actionMenuPresenter$SavedState.f5188d = this.F;
        return actionMenuPresenter$SavedState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l0.g0
    public void e(boolean z16) {
        int i16;
        boolean z17;
        ViewGroup viewGroup = (ViewGroup) this.f294863n;
        ArrayList arrayList = null;
        boolean z18 = false;
        if (viewGroup != null) {
            l0.r rVar = this.f294858f;
            if (rVar != null) {
                rVar.i();
                ArrayList arrayListL = this.f294858f.l();
                int size = arrayListL.size();
                i16 = 0;
                for (int i17 = 0; i17 < size; i17++) {
                    l0.u uVar = (l0.u) arrayListL.get(i17);
                    if ((uVar.D & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i16);
                        l0.u itemData = childAt instanceof l0.h0 ? ((l0.h0) childAt).getItemData() : null;
                        View viewK = k(uVar, childAt, viewGroup);
                        if (uVar != itemData) {
                            viewK.setPressed(false);
                            viewK.jumpDrawablesToCurrentState();
                        }
                        if (viewK != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewK.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewK);
                            }
                            ((ViewGroup) this.f294863n).addView(viewK, i16);
                        }
                        i16++;
                    }
                }
            } else {
                i16 = 0;
            }
            while (i16 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i16) == this.f5530p) {
                    z17 = false;
                } else {
                    viewGroup.removeViewAt(i16);
                    z17 = true;
                }
                if (!z17) {
                    i16++;
                }
            }
        }
        ((View) this.f294863n).requestLayout();
        l0.r rVar2 = this.f294858f;
        if (rVar2 != null) {
            rVar2.i();
            ArrayList arrayList2 = rVar2.f294953o;
            int size2 = arrayList2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                g4.f fVar = ((l0.u) arrayList2.get(i18)).G;
                if (fVar != null) {
                    fVar.f235884b = this;
                }
            }
        }
        l0.r rVar3 = this.f294858f;
        if (rVar3 != null) {
            rVar3.i();
            arrayList = rVar3.f294954p;
        }
        if (this.f5533s && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z18 = !((l0.u) arrayList.get(0)).I;
            } else if (size3 > 0) {
                z18 = true;
            }
        }
        if (z18) {
            if (this.f5530p == null) {
                this.f5530p = new m(this, this.f294856d);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f5530p.getParent();
            if (viewGroup3 != this.f294863n) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f5530p);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f294863n;
                m mVar = this.f5530p;
                actionMenuView.getClass();
                ActionMenuView.LayoutParams layoutParams = new ActionMenuView.LayoutParams(-2, -2);
                layoutParams.f5269b = 16;
                layoutParams.f5194c = true;
                actionMenuView.addView(mVar, layoutParams);
            }
        } else {
            m mVar2 = this.f5530p;
            if (mVar2 != null) {
                Object parent = mVar2.getParent();
                Object obj = this.f294863n;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f5530p);
                }
            }
        }
        ((ActionMenuView) this.f294863n).setOverflowReserved(this.f5533s);
    }

    @Override // l0.g0
    public boolean f() {
        ArrayList arrayListL;
        int size;
        int i16;
        boolean z16;
        q qVar = this;
        l0.r rVar = qVar.f294858f;
        if (rVar != null) {
            arrayListL = rVar.l();
            size = arrayListL.size();
        } else {
            arrayListL = null;
            size = 0;
        }
        int i17 = qVar.f5537w;
        int i18 = qVar.f5536v;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) qVar.f294863n;
        int i19 = 0;
        boolean z17 = false;
        int i26 = 0;
        int i27 = 0;
        while (true) {
            i16 = 2;
            z16 = true;
            if (i19 >= size) {
                break;
            }
            l0.u uVar = (l0.u) arrayListL.get(i19);
            int i28 = uVar.E;
            if ((i28 & 2) == 2) {
                i26++;
            } else if ((i28 & 1) == 1) {
                i27++;
            } else {
                z17 = true;
            }
            if (qVar.f5538x && uVar.I) {
                i17 = 0;
            }
            i19++;
        }
        if (qVar.f5533s && (z17 || i27 + i26 > i17)) {
            i17--;
        }
        int i29 = i17 - i26;
        SparseBooleanArray sparseBooleanArray = qVar.f5539y;
        sparseBooleanArray.clear();
        int i36 = 0;
        int i37 = 0;
        while (i36 < size) {
            l0.u uVar2 = (l0.u) arrayListL.get(i36);
            int i38 = uVar2.E;
            boolean z18 = (i38 & 2) == i16 ? z16 : false;
            int i39 = uVar2.f294970e;
            if (z18) {
                View viewK = qVar.k(uVar2, qVar.f5540z, viewGroup);
                if (qVar.f5540z == null) {
                    qVar.f5540z = viewK;
                }
                viewK.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewK.getMeasuredWidth();
                i18 -= measuredWidth;
                if (i37 == 0) {
                    i37 = measuredWidth;
                }
                if (i39 != 0) {
                    sparseBooleanArray.put(i39, z16);
                }
                uVar2.g(z16);
            } else if ((i38 & 1) == z16 ? z16 : false) {
                boolean z19 = sparseBooleanArray.get(i39);
                boolean z26 = ((i29 > 0 || z19) && i18 > 0) ? z16 : false;
                if (z26) {
                    View viewK2 = qVar.k(uVar2, qVar.f5540z, viewGroup);
                    if (qVar.f5540z == null) {
                        qVar.f5540z = viewK2;
                    }
                    viewK2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewK2.getMeasuredWidth();
                    i18 -= measuredWidth2;
                    if (i37 == 0) {
                        i37 = measuredWidth2;
                    }
                    z26 &= i18 + i37 > 0;
                }
                if (z26 && i39 != 0) {
                    sparseBooleanArray.put(i39, true);
                } else if (z19) {
                    sparseBooleanArray.put(i39, false);
                    for (int i46 = 0; i46 < i36; i46++) {
                        l0.u uVar3 = (l0.u) arrayListL.get(i46);
                        if (uVar3.f294970e == i39) {
                            if ((uVar3.D & 32) == 32) {
                                i29++;
                            }
                            uVar3.g(false);
                        }
                    }
                }
                if (z26) {
                    i29--;
                }
                uVar2.g(z26);
            } else {
                uVar2.g(false);
                i36++;
                i16 = 2;
                qVar = this;
                z16 = true;
            }
            i36++;
            i16 = 2;
            qVar = this;
            z16 = true;
        }
        return z16;
    }

    @Override // l0.g0
    public void h(Parcelable parcelable) {
        int i16;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof ActionMenuPresenter$SavedState) && (i16 = ((ActionMenuPresenter$SavedState) parcelable).f5188d) > 0 && (menuItemFindItem = this.f294858f.findItem(i16)) != null) {
            c((l0.o0) menuItemFindItem.getSubMenu());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r12v4, types: [l0.h0] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    public View k(l0.u uVar, View view, ViewGroup viewGroup) {
        View actionView = uVar.getActionView();
        if (actionView == null || uVar.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof l0.h0 ? (l0.h0) view : (l0.h0) this.f294859g.inflate(this.f294862m, viewGroup, false);
            actionMenuItemView.b(uVar, 0);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.f294863n);
            if (this.D == null) {
                this.D = new j(this);
            }
            actionMenuItemView2.setPopupCallback(this.D);
            actionView = actionMenuItemView;
        }
        int i16 = uVar.I ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(actionView, arrayList.toArray(), "androidx/appcompat/widget/ActionMenuPresenter", "getItemView", "(Landroidx/appcompat/view/menu/MenuItemImpl;Landroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        actionView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(actionView, "androidx/appcompat/widget/ActionMenuPresenter", "getItemView", "(Landroidx/appcompat/view/menu/MenuItemImpl;Landroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    public boolean l() {
        Object obj;
        k kVar = this.C;
        if (kVar != null && (obj = this.f294863n) != null) {
            ((View) obj).removeCallbacks(kVar);
            this.C = null;
            return true;
        }
        n nVar = this.A;
        if (nVar == null) {
            return false;
        }
        if (nVar.b()) {
            nVar.f294877j.dismiss();
        }
        return true;
    }

    public boolean m() {
        n nVar = this.A;
        return nVar != null && nVar.b();
    }

    public void n(boolean z16) {
        if (z16) {
            l0.f0 f0Var = this.f294860h;
            if (f0Var != null) {
                f0Var.d(null);
                return;
            }
            return;
        }
        l0.r rVar = this.f294858f;
        if (rVar != null) {
            rVar.c(false);
        }
    }

    public boolean o() {
        l0.r rVar;
        if (!this.f5533s || m() || (rVar = this.f294858f) == null || this.f294863n == null || this.C != null) {
            return false;
        }
        rVar.i();
        if (rVar.f294954p.isEmpty()) {
            return false;
        }
        k kVar = new k(this, new n(this, this.f294857e, this.f294858f, this.f5530p, true));
        this.C = kVar;
        ((View) this.f294863n).post(kVar);
        l0.f0 f0Var = this.f294860h;
        if (f0Var == null) {
            return true;
        }
        f0Var.d(null);
        return true;
    }
}
