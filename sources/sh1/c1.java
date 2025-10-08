package sh1;

import android.content.Intent;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.component.DialogActionBar;
import com.tencent.mm.plugin.backup.roambackup.ui.device.AddNewDeviceListUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.tc;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356184d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(CreatePackageUI createPackageUI) {
        super(1);
        this.f356184d = createPackageUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List devices = (List) obj;
        kotlin.jvm.internal.o.g(devices, "devices");
        boolean zIsEmpty = devices.isEmpty();
        CreatePackageUI createPackageUI = this.f356184d;
        if (zIsEmpty) {
            ((tc) createPackageUI.startActivityForResult(new Intent(createPackageUI.getContext(), (Class<?>) AddNewDeviceListUI.class))).f196675a = new b1(createPackageUI);
        } else {
            Iterator it = devices.iterator();
            while (it.hasNext()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", ((ih1.d) it.next()).toString(), null);
            }
            WeakReference weakReference = CreatePackageUI.f87396v;
            createPackageUI.getClass();
            Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            double d16 = pointB.y;
            int i16 = (int) (0.45d * d16);
            int i17 = (int) (d16 * 0.75d);
            com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(createPackageUI.getContext());
            v1Var.B.setBackgroundResource(R.drawable.cw_);
            createPackageUI.f87410u = v1Var;
            View viewInflate = LayoutInflater.from(createPackageUI.getContext()).inflate(R.layout.dwf, (ViewGroup) null, false);
            DialogActionBar dialogActionBar = (DialogActionBar) viewInflate.findViewById(R.id.rie);
            dialogActionBar.setTitle(R.string.f48649mx0);
            dialogActionBar.setCancelClose(new y1(v1Var));
            ListView listView = (ListView) viewInflate.findViewById(R.id.f43069s53);
            y0 y0Var = new y0(createPackageUI, createPackageUI.f87409t);
            listView.setAdapter((ListAdapter) y0Var);
            y0Var.f356445e = devices;
            y0Var.notifyDataSetChanged();
            y0Var.notifyDataSetChanged();
            y0Var.f356447g = new z1(createPackageUI, v1Var);
            y0Var.f356446f = new b2(createPackageUI, v1Var);
            viewInflate.measure(View.MeasureSpec.makeMeasureSpec(pointB.x, 1073741824), View.MeasureSpec.makeMeasureSpec(i17, Integer.MIN_VALUE));
            int measuredHeight = viewInflate.getMeasuredHeight();
            if (i16 >= measuredHeight) {
                measuredHeight = i16;
            }
            v1Var.f198618f.getLayoutParams().height = measuredHeight;
            BottomSheetBehavior bottomSheetBehavior = v1Var.f198627r;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.A(measuredHeight);
                bottomSheetBehavior.B(4);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "measuredHeight=" + viewInflate.getMeasuredHeight() + ", minHeight=" + i16 + ", maxHeight=" + i17 + ", realHeight=" + measuredHeight, null);
            v1Var.k(viewInflate);
            v1Var.q();
        }
        return oh5.f0.f319900a;
    }
}
