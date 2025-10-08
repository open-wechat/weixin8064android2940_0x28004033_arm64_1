package com.tencent.mm.plugin.voip.floatcard;

import android.os.Bundle;
import bd4.d1;
import bd4.e1;
import bd4.f1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.widget.dialog.o3;
import eo.h;
import g70.f;
import h70.j;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/voip/floatcard/VoipFloatCardPermissionDialog;", "Lcom/tencent/mm/ui/MMBaseActivity;", "<init>", "()V", "bd4/d1", "plugin-voip_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class VoipFloatCardPermissionDialog extends MMBaseActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final d1 f166230f = new d1(null);

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("VoipFloatCardPermission", "showDialog: ", null);
        if (((f) ((j) n0.c(j.class))).ya(this)) {
            finish();
            m2.j("VoipFloatCardPermission", "showDialog: has permission", null);
            return;
        }
        r4 r4VarH = r4.H("voip_float_card_config");
        if (r4VarH != null && r4VarH.getBoolean("has_showed_dialog", false)) {
            m2.j("VoipFloatCardPermission", "showDialog: finish", null);
            finish();
            return;
        }
        o3 o3Var = new o3(this, 2, 1);
        o3Var.v(0);
        o3Var.w(h.c(23) ? getText(R.string.kbq) : getText(R.string.kbr));
        o3Var.i(R.layout.d4r);
        o3Var.l(new e1(this));
        o3Var.F = new f1(this, o3Var);
        o3Var.A();
        m2.j("VoipFloatCardPermission", "showDialog: show", null);
        r4VarH.putBoolean("has_showed_dialog", true);
    }
}
