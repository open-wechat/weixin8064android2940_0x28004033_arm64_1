package sh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import com.tencent.mm.ui.rc;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class a2 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356162a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f356163b;

    public a2(CreatePackageUI createPackageUI, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f356162a = createPackageUI;
        this.f356163b = v1Var;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        String stringExtra;
        ih1.d dVarE;
        if (i16 != -1 || intent == null || (stringExtra = intent.getStringExtra("deviceId")) == null || (dVarE = kh1.v.f289500a.e(stringExtra)) == null) {
            return;
        }
        WeakReference weakReference = CreatePackageUI.f87396v;
        this.f356162a.P6(dVarE);
        this.f356163b.o();
    }
}
