package ko1;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.CleanService$SelectedItems;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class s0 extends androidx.recyclerview.widget.h3 implements View.OnClickListener {

    /* renamed from: d */
    public m0 f292434d;

    /* renamed from: e */
    public final CheckBox f292435e;

    /* renamed from: f */
    public final TextView f292436f;

    /* renamed from: g */
    public final TextView f292437g;

    /* renamed from: h */
    public final View f292438h;

    /* renamed from: i */
    public final View f292439i;

    /* renamed from: m */
    public final /* synthetic */ CleanCacheNewUI f292440m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(CleanCacheNewUI cleanCacheNewUI, View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f292440m = cleanCacheNewUI;
        this.f292434d = new m0(-4, 0L, false, 6, null);
        View viewFindViewById = root.findViewById(R.id.bxf);
        kotlin.jvm.internal.o.d(viewFindViewById);
        this.f292435e = (CheckBox) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.odf);
        kotlin.jvm.internal.o.d(viewFindViewById2);
        this.f292436f = (TextView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.mzv);
        kotlin.jvm.internal.o.d(viewFindViewById3);
        this.f292437g = (TextView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.sr2);
        kotlin.jvm.internal.o.d(viewFindViewById4);
        this.f292438h = viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R.id.bxc);
        kotlin.jvm.internal.o.d(viewFindViewById5);
        this.f292439i = viewFindViewById5;
        root.setOnClickListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            r6 = this;
            ko1.m0 r0 = r6.f292434d
            boolean r1 = r0.f292223c
            r2 = 0
            if (r1 != 0) goto L11
            long r4 = r0.f292224d
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 <= 0) goto Lf
            goto L11
        Lf:
            r1 = 0
            goto L12
        L11:
            r1 = 1
        L12:
            android.widget.CheckBox r4 = r6.f292435e
            r4.setChecked(r1)
            boolean r1 = r0.f292223c
            if (r1 != 0) goto L33
            long r4 = r0.f292224d
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 <= 0) goto L33
            java.lang.String r0 = ho1.l0.b(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI r1 = r6.f292440m
            r2 = 2131758714(0x7f100e7a, float:1.91484E38)
            java.lang.String r0 = r1.getString(r2, r0)
            goto L39
        L33:
            long r0 = r0.f292222b
            java.lang.String r0 = ho1.l0.b(r0)
        L39:
            android.widget.TextView r1 = r6.f292437g
            r1.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ko1.s0.h():void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$ItemViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        boolean zIsChecked = this.f292435e.isChecked();
        CleanCacheNewUI cleanCacheNewUI = this.f292440m;
        if (zIsChecked) {
            m0 m0Var = this.f292434d;
            m0Var.f292223c = false;
            m0Var.f292224d = 0L;
            int i16 = m0Var.f292221a;
            if (i16 == -2) {
                cleanCacheNewUI.f90281t[0] = cleanCacheNewUI.f90283v;
            } else if (i16 == -1) {
                cleanCacheNewUI.f90281t[1] = cleanCacheNewUI.f90283v;
            } else if (i16 == 3) {
                cleanCacheNewUI.f90279r = new String[0];
            }
        } else {
            m0 m0Var2 = this.f292434d;
            m0Var2.f292223c = true;
            m0Var2.f292224d = m0Var2.f292222b;
            int i17 = m0Var2.f292221a;
            if (i17 == -2) {
                CleanService$SelectedItems[] cleanService$SelectedItemsArr = cleanCacheNewUI.f90281t;
                CleanService$SelectedItems[] cleanService$SelectedItemsArr2 = cleanCacheNewUI.f90282u;
                if (cleanService$SelectedItemsArr2 == null) {
                    kotlin.jvm.internal.o.o("allOriginItems");
                    throw null;
                }
                cleanService$SelectedItemsArr[0] = cleanService$SelectedItemsArr2[0];
            } else if (i17 == -1) {
                CleanService$SelectedItems[] cleanService$SelectedItemsArr3 = cleanCacheNewUI.f90281t;
                CleanService$SelectedItems[] cleanService$SelectedItemsArr4 = cleanCacheNewUI.f90282u;
                if (cleanService$SelectedItemsArr4 == null) {
                    kotlin.jvm.internal.o.o("allOriginItems");
                    throw null;
                }
                cleanService$SelectedItemsArr3[1] = cleanService$SelectedItemsArr4[1];
            } else if (i17 == 3) {
                cleanCacheNewUI.f90279r = new String[0];
            }
        }
        h();
        k0 k0Var = cleanCacheNewUI.f90269e;
        if (k0Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        k0Var.f292113f.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$ItemViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
