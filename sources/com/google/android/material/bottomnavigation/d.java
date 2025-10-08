package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.os.Parcelable;
import android.view.MenuItem;
import l0.g0;
import l0.o0;
import l0.r;
import l0.u;
import n5.g1;

/* loaded from: classes12.dex */
public class d implements g0 {

    /* renamed from: d */
    public BottomNavigationMenuView f26061d;

    /* renamed from: e */
    public boolean f26062e = false;

    /* renamed from: f */
    public int f26063f;

    @Override // l0.g0
    public void a(r rVar, boolean z16) {
    }

    @Override // l0.g0
    public void b(Context context, r rVar) {
        this.f26061d.D = rVar;
    }

    @Override // l0.g0
    public boolean c(o0 o0Var) {
        return false;
    }

    @Override // l0.g0
    public Parcelable d() {
        BottomNavigationPresenter$SavedState bottomNavigationPresenter$SavedState = new BottomNavigationPresenter$SavedState();
        bottomNavigationPresenter$SavedState.f26053d = this.f26061d.getSelectedItemId();
        return bottomNavigationPresenter$SavedState;
    }

    @Override // l0.g0
    public void e(boolean z16) {
        if (this.f26062e) {
            return;
        }
        if (z16) {
            this.f26061d.a();
            return;
        }
        BottomNavigationMenuView bottomNavigationMenuView = this.f26061d;
        r rVar = bottomNavigationMenuView.D;
        if (rVar == null || bottomNavigationMenuView.f26043q == null) {
            return;
        }
        int size = rVar.size();
        if (size != bottomNavigationMenuView.f26043q.length) {
            bottomNavigationMenuView.a();
            return;
        }
        int i16 = bottomNavigationMenuView.f26044r;
        for (int i17 = 0; i17 < size; i17++) {
            MenuItem item = bottomNavigationMenuView.D.getItem(i17);
            if (item.isChecked()) {
                bottomNavigationMenuView.f26044r = item.getItemId();
                bottomNavigationMenuView.f26045s = i17;
            }
        }
        if (i16 != bottomNavigationMenuView.f26044r) {
            g1.a(bottomNavigationMenuView, bottomNavigationMenuView.f26033d);
        }
        int i18 = bottomNavigationMenuView.f26042p;
        boolean z17 = i18 != -1 ? i18 == 0 : bottomNavigationMenuView.D.l().size() > 3;
        for (int i19 = 0; i19 < size; i19++) {
            bottomNavigationMenuView.C.f26062e = true;
            bottomNavigationMenuView.f26043q[i19].setLabelVisibilityMode(bottomNavigationMenuView.f26042p);
            bottomNavigationMenuView.f26043q[i19].setShifting(z17);
            bottomNavigationMenuView.f26043q[i19].b((u) bottomNavigationMenuView.D.getItem(i19), 0);
            bottomNavigationMenuView.C.f26062e = false;
        }
    }

    @Override // l0.g0
    public boolean f() {
        return false;
    }

    @Override // l0.g0
    public int getId() {
        return this.f26063f;
    }

    @Override // l0.g0
    public void h(Parcelable parcelable) {
        if (parcelable instanceof BottomNavigationPresenter$SavedState) {
            BottomNavigationMenuView bottomNavigationMenuView = this.f26061d;
            int i16 = ((BottomNavigationPresenter$SavedState) parcelable).f26053d;
            int size = bottomNavigationMenuView.D.size();
            for (int i17 = 0; i17 < size; i17++) {
                MenuItem item = bottomNavigationMenuView.D.getItem(i17);
                if (i16 == item.getItemId()) {
                    bottomNavigationMenuView.f26044r = i16;
                    bottomNavigationMenuView.f26045s = i17;
                    item.setChecked(true);
                    return;
                }
            }
        }
    }

    @Override // l0.g0
    public boolean i(r rVar, u uVar) {
        return false;
    }

    @Override // l0.g0
    public boolean j(r rVar, u uVar) {
        return false;
    }
}
