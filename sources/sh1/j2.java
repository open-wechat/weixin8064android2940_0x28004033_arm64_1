package sh1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageDeleteConfirmUI;

/* loaded from: classes7.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f356272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PackageDeleteConfirmUI f356273e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f356274f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(int i16, PackageDeleteConfirmUI packageDeleteConfirmUI, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        super(1);
        this.f356272d = i16;
        this.f356273e = packageDeleteConfirmUI;
        this.f356274f = v1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PackageDeleteConfirmUI packageDeleteConfirmUI = this.f356273e;
        int i16 = packageDeleteConfirmUI.f87418o;
        int i17 = this.f356272d;
        if (i17 != i16) {
            com.tencent.mm.sdk.platformtools.m2.s("PackageDeleteConfirmUI", "Task has cancelled, currentTaskId=" + i17 + ", globalTaskId=" + packageDeleteConfirmUI.f87418o, null);
        } else {
            this.f356274f.o();
            if (zBooleanValue) {
                PackageDeleteConfirmUI.K6(packageDeleteConfirmUI);
            } else {
                com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(packageDeleteConfirmUI);
                View viewInflate = LayoutInflater.from(packageDeleteConfirmUI.getContext()).inflate(R.layout.e1k, (ViewGroup) null);
                ih1.d dVar = packageDeleteConfirmUI.f87413g;
                if (dVar == null) {
                    kotlin.jvm.internal.o.o("deviceInfo");
                    throw null;
                }
                if (dVar.f270022b == ih1.g.f270036h) {
                    ((TextView) viewInflate.findViewById(R.id.srd)).setText(R.string.o58);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.src);
                    Object[] objArr = new Object[2];
                    ih1.d dVar2 = packageDeleteConfirmUI.f87413g;
                    if (dVar2 == null) {
                        kotlin.jvm.internal.o.o("deviceInfo");
                        throw null;
                    }
                    objArr[0] = dVar2.b();
                    ih1.d dVar3 = packageDeleteConfirmUI.f87413g;
                    if (dVar3 == null) {
                        kotlin.jvm.internal.o.o("deviceInfo");
                        throw null;
                    }
                    objArr[1] = dVar3.b();
                    textView.setText(packageDeleteConfirmUI.getString(R.string.o56, objArr));
                    textView.setTextColor(packageDeleteConfirmUI.getColor(R.color.Red_100));
                } else {
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.srd);
                    Object[] objArr2 = new Object[1];
                    ih1.d dVar4 = packageDeleteConfirmUI.f87413g;
                    if (dVar4 == null) {
                        kotlin.jvm.internal.o.o("deviceInfo");
                        throw null;
                    }
                    objArr2[0] = dVar4.b();
                    textView2.setText(packageDeleteConfirmUI.getString(R.string.o57, objArr2));
                    ((TextView) viewInflate.findViewById(R.id.src)).setText(packageDeleteConfirmUI.getString(R.string.f48657o55));
                }
                ((Button) viewInflate.findViewById(R.id.sra)).setOnClickListener(new k2(packageDeleteConfirmUI, v1Var));
                ((Button) viewInflate.findViewById(R.id.srb)).setOnClickListener(new l2(packageDeleteConfirmUI, v1Var));
                v1Var.k(viewInflate);
                v1Var.q();
            }
        }
        return oh5.f0.f319900a;
    }
}
