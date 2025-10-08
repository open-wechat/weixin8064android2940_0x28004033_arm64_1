package v9;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.internal.ParcelableSparseArray;
import com.tencent.mm.R;
import java.util.ArrayList;
import l0.g0;
import l0.o0;

/* loaded from: classes12.dex */
public class u implements g0 {

    /* renamed from: d */
    public NavigationMenuView f380318d;

    /* renamed from: e */
    public LinearLayout f380319e;

    /* renamed from: f */
    public l0.r f380320f;

    /* renamed from: g */
    public int f380321g;

    /* renamed from: h */
    public l f380322h;

    /* renamed from: i */
    public LayoutInflater f380323i;

    /* renamed from: m */
    public int f380324m;

    /* renamed from: n */
    public boolean f380325n;

    /* renamed from: o */
    public ColorStateList f380326o;

    /* renamed from: p */
    public ColorStateList f380327p;

    /* renamed from: q */
    public Drawable f380328q;

    /* renamed from: r */
    public int f380329r;

    /* renamed from: s */
    public int f380330s;

    /* renamed from: t */
    public int f380331t;

    /* renamed from: u */
    public int f380332u;

    /* renamed from: v */
    public final View.OnClickListener f380333v = new j(this);

    @Override // l0.g0
    public void a(l0.r rVar, boolean z16) {
    }

    @Override // l0.g0
    public void b(Context context, l0.r rVar) {
        this.f380323i = LayoutInflater.from(context);
        this.f380320f = rVar;
        this.f380332u = context.getResources().getDimensionPixelOffset(R.dimen.tp);
    }

    @Override // l0.g0
    public boolean c(o0 o0Var) {
        return false;
    }

    @Override // l0.g0
    public Parcelable d() {
        Bundle bundle = new Bundle();
        if (this.f380318d != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f380318d.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        l lVar = this.f380322h;
        if (lVar != null) {
            lVar.getClass();
            Bundle bundle2 = new Bundle();
            l0.u uVar = lVar.f380311e;
            if (uVar != null) {
                bundle2.putInt("android:menu:checked", uVar.f294969d);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            ArrayList arrayList = lVar.f380310d;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                n nVar = (n) arrayList.get(i16);
                if (nVar instanceof p) {
                    l0.u uVar2 = ((p) nVar).f380316a;
                    View actionView = uVar2 != null ? uVar2.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray2.put(uVar2.f294969d, parcelableSparseArray);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f380319e != null) {
            SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
            this.f380319e.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // l0.g0
    public void e(boolean z16) {
        l lVar = this.f380322h;
        if (lVar != null) {
            lVar.v();
            lVar.notifyDataSetChanged();
        }
    }

    @Override // l0.g0
    public boolean f() {
        return false;
    }

    @Override // l0.g0
    public int getId() {
        return this.f380321g;
    }

    @Override // l0.g0
    public void h(Parcelable parcelable) {
        l0.u uVar;
        View actionView;
        ParcelableSparseArray parcelableSparseArray;
        l0.u uVar2;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f380318d.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                l lVar = this.f380322h;
                lVar.getClass();
                int i16 = bundle2.getInt("android:menu:checked", 0);
                ArrayList arrayList = lVar.f380310d;
                if (i16 != 0) {
                    lVar.f380312f = true;
                    int size = arrayList.size();
                    int i17 = 0;
                    while (true) {
                        if (i17 >= size) {
                            break;
                        }
                        n nVar = (n) arrayList.get(i17);
                        if ((nVar instanceof p) && (uVar2 = ((p) nVar).f380316a) != null && uVar2.f294969d == i16) {
                            lVar.w(uVar2);
                            break;
                        }
                        i17++;
                    }
                    lVar.f380312f = false;
                    lVar.v();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i18 = 0; i18 < size2; i18++) {
                        n nVar2 = (n) arrayList.get(i18);
                        if ((nVar2 instanceof p) && (uVar = ((p) nVar2).f380316a) != null && (actionView = uVar.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray2.get(uVar.f294969d)) != null) {
                            actionView.restoreHierarchyState(parcelableSparseArray);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.f380319e.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // l0.g0
    public boolean i(l0.r rVar, l0.u uVar) {
        return false;
    }

    @Override // l0.g0
    public boolean j(l0.r rVar, l0.u uVar) {
        return false;
    }
}
