package sh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import com.tencent.mm.ui.rc;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class b1 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356168a;

    public b1(CreatePackageUI createPackageUI) {
        this.f356168a = createPackageUI;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        String stringExtra;
        ih1.d dVarE;
        if (i16 != -1 || intent == null || (stringExtra = intent.getStringExtra("deviceId")) == null || (dVarE = kh1.v.f289500a.e(stringExtra)) == null) {
            return;
        }
        WeakReference weakReference = CreatePackageUI.f87396v;
        this.f356168a.P6(dVarE);
    }
}
