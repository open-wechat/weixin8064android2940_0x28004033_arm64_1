package rh1;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRegainUI;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import kotlin.jvm.internal.q;
import oh5.f0;
import yg1.o;

/* loaded from: classes.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f345943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f345944e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PermissionRegainUI f345945f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(r3 r3Var, o oVar, PermissionRegainUI permissionRegainUI) {
        super(0);
        this.f345943d = r3Var;
        this.f345944e = oVar;
        this.f345945f = permissionRegainUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        this.f345943d.dismiss();
        o oVar = this.f345944e;
        int iOrdinal = oVar.ordinal();
        PermissionRegainUI permissionRegainUI = this.f345945f;
        if (iOrdinal == 1) {
            i16 = R.string.mym;
        } else {
            if (iOrdinal != 3) {
                Intent intent = new Intent();
                intent.putExtra(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, oVar);
                permissionRegainUI.setResult(-1, intent);
                permissionRegainUI.finish();
                return f0.f319900a;
            }
            i16 = R.string.mzv;
        }
        int i17 = c4.f198366n;
        b4 b4Var = new b4(permissionRegainUI);
        b4Var.d(i16);
        b4Var.b(R.raw.exclamation_mark_circle_regular);
        b4Var.c();
        return f0.f319900a;
    }
}
