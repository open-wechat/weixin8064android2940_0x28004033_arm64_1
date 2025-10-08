package l0;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class n implements g0, AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public Context f294914d;

    /* renamed from: e, reason: collision with root package name */
    public LayoutInflater f294915e;

    /* renamed from: f, reason: collision with root package name */
    public r f294916f;

    /* renamed from: g, reason: collision with root package name */
    public ExpandedMenuView f294917g;

    /* renamed from: h, reason: collision with root package name */
    public f0 f294918h;

    /* renamed from: i, reason: collision with root package name */
    public m f294919i;

    public n(Context context, int i16) {
        this.f294914d = context;
        this.f294915e = LayoutInflater.from(context);
    }

    @Override // l0.g0
    public void a(r rVar, boolean z16) {
        f0 f0Var = this.f294918h;
        if (f0Var != null) {
            f0Var.a(rVar, z16);
        }
    }

    @Override // l0.g0
    public void b(Context context, r rVar) {
        if (this.f294914d != null) {
            this.f294914d = context;
            if (this.f294915e == null) {
                this.f294915e = LayoutInflater.from(context);
            }
        }
        this.f294916f = rVar;
        m mVar = this.f294919i;
        if (mVar != null) {
            mVar.notifyDataSetChanged();
        }
    }

    @Override // l0.g0
    public boolean c(o0 o0Var) {
        if (!o0Var.hasVisibleItems()) {
            return false;
        }
        s sVar = new s(o0Var);
        Context context = o0Var.f294945d;
        androidx.appcompat.app.l lVar = new androidx.appcompat.app.l(context);
        androidx.appcompat.app.h hVar = lVar.f5045a;
        n nVar = new n(hVar.f4981a, R.layout.f43989au);
        sVar.f294967f = nVar;
        nVar.f294918h = sVar;
        o0Var.b(nVar, context);
        n nVar2 = sVar.f294967f;
        if (nVar2.f294919i == null) {
            nVar2.f294919i = new m(nVar2);
        }
        hVar.f4994n = nVar2.f294919i;
        hVar.f4995o = sVar;
        View view = o0Var.f294959u;
        if (view != null) {
            hVar.f4985e = view;
        } else {
            hVar.f4983c = o0Var.f294958t;
            hVar.f4984d = o0Var.f294957s;
        }
        hVar.f4992l = sVar;
        androidx.appcompat.app.m mVarA = lVar.a();
        sVar.f294966e = mVarA;
        mVarA.setOnDismissListener(sVar);
        WindowManager.LayoutParams attributes = sVar.f294966e.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        sVar.f294966e.show();
        f0 f0Var = this.f294918h;
        if (f0Var == null) {
            return true;
        }
        f0Var.d(o0Var);
        return true;
    }

    @Override // l0.g0
    public Parcelable d() {
        if (this.f294917g == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f294917g;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // l0.g0
    public void e(boolean z16) {
        m mVar = this.f294919i;
        if (mVar != null) {
            mVar.notifyDataSetChanged();
        }
    }

    @Override // l0.g0
    public boolean f() {
        return false;
    }

    @Override // l0.g0
    public void g(f0 f0Var) {
        this.f294918h = f0Var;
    }

    @Override // l0.g0
    public int getId() {
        return 0;
    }

    @Override // l0.g0
    public void h(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f294917g.restoreHierarchyState(sparseParcelableArray);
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

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        this.f294916f.q(this.f294919i.getItem(i16), this, 0);
    }
}
