package od2;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.dz1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class o5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f6 f318441d;

    public o5(f6 f6Var) {
        this.f318441d = f6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16;
        int i17;
        boolean z16;
        dz1 dz1Var;
        boolean z17;
        dz1 dz1Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$RewardMemberExpandViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f6 f6Var = this.f318441d;
        ArrayList arrayList2 = f6Var.M;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (true) {
            i17 = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ((((f5) next).f318128b == f6Var.f318149u ? 1 : 0) != 0) {
                arrayList3.add(next);
            }
        }
        int size = arrayList3.size();
        ArrayList arrayList4 = f6Var.N;
        int size2 = arrayList4 != null ? arrayList4.size() : 0;
        if (size < 15) {
            if (size2 < 15) {
                ah0.v.a0(f6Var.M, new k5(f6Var));
                ah0.v.a0(f6Var.C, new l5(f6Var));
                f6Var.notifyItemRemoved(f6Var.M.size());
                z17 = true;
            } else {
                z17 = false;
            }
            if (size2 > 15) {
                size2 = 15;
            }
            int size3 = z17 ? f6Var.M.size() : f6Var.M.size() - 1;
            int i18 = size;
            while (i18 < size2) {
                ArrayList arrayList5 = f6Var.N;
                if (arrayList5 != null && (dz1Var2 = (dz1) arrayList5.get(i18)) != null) {
                    f6Var.C.add(size3, new f5((th1) dz1Var2.getCustom(i16), f6Var.f318149u, 0, 0, false, dz1Var2.getList(i17), 0, null, 208, null));
                    f6Var.M.add(size3, new f5((th1) dz1Var2.getCustom(i16), f6Var.f318149u, 0, 0, false, dz1Var2.getList(1), 0, null, 208, null));
                }
                i18++;
                i16 = 0;
                i17 = 1;
            }
            f6Var.notifyItemRangeInserted(size3, size2 - size);
        } else {
            int i19 = size + 10;
            if (i19 > size2) {
                i19 = size2;
            }
            if (i19 == size2) {
                ah0.v.a0(f6Var.M, new m5(f6Var));
                ah0.v.a0(f6Var.C, new n5(f6Var));
                f6Var.notifyItemRemoved(f6Var.M.size());
                z16 = true;
            } else {
                z16 = false;
            }
            int size4 = z16 ? f6Var.M.size() : f6Var.M.size() - 1;
            for (int i26 = size; i26 < i19; i26++) {
                ArrayList arrayList6 = f6Var.N;
                if (arrayList6 != null && (dz1Var = (dz1) arrayList6.get(i26)) != null) {
                    f6Var.C.add(size4, new f5((th1) dz1Var.getCustom(0), f6Var.f318149u, 0, 0, false, dz1Var.getList(1), 0, null, 208, null));
                    f6Var.M.add(size4, new f5((th1) dz1Var.getCustom(0), f6Var.f318149u, 0, 0, false, dz1Var.getList(1), 0, null, 208, null));
                }
            }
            f6Var.notifyItemRangeInserted(size4, i19 - size);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$RewardMemberExpandViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
