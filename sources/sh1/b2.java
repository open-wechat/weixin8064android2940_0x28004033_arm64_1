package sh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.ui.device.AddNewDeviceListUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import com.tencent.mm.ui.tc;

/* loaded from: classes7.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CreatePackageUI f356169d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f356170e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(CreatePackageUI createPackageUI, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        super(0);
        this.f356169d = createPackageUI;
        this.f356170e = v1Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "Go to add new device ui.", null);
        CreatePackageUI createPackageUI = this.f356169d;
        ((tc) createPackageUI.startActivityForResult(new Intent(createPackageUI.getContext(), (Class<?>) AddNewDeviceListUI.class))).f196675a = new a2(createPackageUI, this.f356170e);
        return oh5.f0.f319900a;
    }
}
