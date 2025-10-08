package rh1;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRequestUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f345954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PermissionRequestUI f345955e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f345956f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ih1.d f345957g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r3 r3Var, PermissionRequestUI permissionRequestUI, c0 c0Var, ih1.d dVar) {
        super(0);
        this.f345954d = r3Var;
        this.f345955e = permissionRequestUI;
        this.f345956f = c0Var;
        this.f345957g = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f345954d.dismiss();
        PermissionRequestUI permissionRequestUI = this.f345955e;
        String str = permissionRequestUI.f87365e;
        StringBuilder sb6 = new StringBuilder("save new device returned, isOk=");
        c0 c0Var = this.f345956f;
        sb6.append(c0Var.f292771d);
        sb6.append('.');
        m2.j(str, sb6.toString(), null);
        if (c0Var.f292771d) {
            Intent intentPutExtra = new Intent().putExtra("deviceId", this.f345957g.f270021a);
            o.f(intentPutExtra, "putExtra(...)");
            permissionRequestUI.setResult(-1, intentPutExtra);
            permissionRequestUI.finish();
        } else {
            AppCompatActivity context = permissionRequestUI.getContext();
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.d(R.string.mxt);
            b4Var.c();
        }
        return f0.f319900a;
    }
}
