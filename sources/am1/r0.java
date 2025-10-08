package am1;

import android.app.Activity;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.TouchableLayout;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class r0 extends c2 implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: d */
    public final ArrayList f4417d = new ArrayList();

    /* renamed from: e */
    public final /* synthetic */ CarLicensePlateListUI f4418e;

    public r0(CarLicensePlateListUI carLicensePlateListUI) {
        this.f4418e = carLicensePlateListUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f4417d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        if (((String) ph5.n0.Y(this.f4417d, i16)) != null) {
            return r3.hashCode();
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        u0 u0Var = (u0) holder;
        Object obj = this.f4417d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        String str = (String) obj;
        if (str.length() < 7) {
            return;
        }
        String str2 = ym5.l.t(str, 0, 2) + " \u00b7 " + ym5.l.t(str, 2, str.length());
        TextView textView = u0Var.f4427d;
        textView.setText(str2);
        textView.setContentDescription(str);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Activity activityE;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$ListAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$ListAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String plateNo = (String) ph5.n0.Y(this.f4417d, v(view));
        if (!(plateNo == null || plateNo.length() == 0)) {
            z0 z0Var = this.f4418e.f89247g;
            if (z0Var == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            p1 p1Var = (p1) z0Var;
            kotlin.jvm.internal.o.g(plateNo, "plateNo");
            b1 b1Var = p1Var.f4411b;
            if (b1Var == null || (activityE = b1Var.e()) == null) {
                m2.e("MicroMsg.CarLicensePlateListViewPresenter", "startEditUIForUpdate(plate:" + plateNo + ") get NULL activity", null);
            } else {
                kotlinx.coroutines.l.d(p1Var.a(), null, null, new k1(activityE, plateNo, p1Var, null), 3, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$ListAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.om, parent, false);
        viewInflate.setOnClickListener(this);
        viewInflate.setOnLongClickListener(this);
        return new u0(viewInflate);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$ListAdapter", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$ListAdapter", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        String str = (String) ph5.n0.Y(this.f4417d, v(view));
        if (str == null || str.length() == 0) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$ListAdapter", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        n0 n0Var = new n0(view, view.getContext());
        o0 o0Var = o0.f4400d;
        q0 q0Var = new q0(this.f4418e, str);
        int i16 = TouchableLayout.f200170d;
        n0Var.h(view, o0Var, q0Var, TouchableLayout.f200170d, TouchableLayout.f200171e);
        ie0.a.i(true, this, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$ListAdapter", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }

    public final int v(View view) {
        CarLicensePlateListUI carLicensePlateListUI = this.f4418e;
        MRecyclerView mRecyclerView = carLicensePlateListUI.f89248h;
        if (mRecyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        h3 h3VarV0 = mRecyclerView.v0(view);
        if (h3VarV0 == null) {
            return -1;
        }
        MRecyclerView mRecyclerView2 = carLicensePlateListUI.f89248h;
        if (mRecyclerView2 != null) {
            return mRecyclerView2.f1(h3VarV0);
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }
}
