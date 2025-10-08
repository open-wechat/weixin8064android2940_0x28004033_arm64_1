package sh1;

import android.widget.Button;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;

/* loaded from: classes7.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356332e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(CreatePackageUI createPackageUI, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        super(0);
        this.f356331d = createPackageUI;
        this.f356332e = r3Var;
    }

    @Override // di5.a
    public Object invoke() {
        CreatePackageUI createPackageUI = this.f356331d;
        Button button = createPackageUI.f87404o;
        if (button == null) {
            kotlin.jvm.internal.o.o("createBtn");
            throw null;
        }
        button.setEnabled(true);
        this.f356332e.dismiss();
        Toast.makeText(createPackageUI.getContext(), R.string.mxh, 1).show();
        return oh5.f0.f319900a;
    }
}
