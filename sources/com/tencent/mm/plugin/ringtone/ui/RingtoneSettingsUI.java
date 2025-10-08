package com.tencent.mm.plugin.ringtone.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ringtone.uic.BaseRingtoneUI;
import com.tencent.mm.plugin.ringtone.uic.b0;
import com.tencent.mm.plugin.ringtone.uic.k1;
import com.tencent.mm.plugin.ringtone.uic.v;
import com.tencent.mm.plugin.ringtone.uic.v0;
import com.tencent.mm.plugin.ringtone.uic.x1;
import com.tencent.mm.plugin.ringtone.uic.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.o3;
import hm3.n;
import hm3.p;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.q1;
import ph5.z;
import tl3.s;
import tl3.u;
import u3.f;
import u3.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ringtone/ui/RingtoneSettingsUI;", "Lcom/tencent/mm/plugin/ringtone/uic/BaseRingtoneUI;", "<init>", "()V", "plugin-ringtone_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RingtoneSettingsUI extends BaseRingtoneUI {
    public final void L6() {
        super.finish();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.clu;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, z.y0(new Class[]{z1.class, v.class, v0.class, b0.class, k1.class, x1.class}));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        boolean z16 = true;
        if (i16 != 5) {
            if (i16 == 8 && i17 == -1 && intent != null) {
                String stringExtra = intent.getStringExtra("Select_Contact");
                if (stringExtra != null && stringExtra.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    s.a(u.f365573f, this, 2, stringExtra, ((v) d05.z.f207384a.a(this).a(v.class)).f149166e, false, null, 48, null);
                    return;
                }
                m2.s("MicroMsg.SettingsNewRingtoneUI", "empty or null contact: " + stringExtra, null);
                return;
            }
            return;
        }
        if (i17 != 6) {
            return;
        }
        String stringExtra2 = intent != null ? intent.getStringExtra("exclusvie_name") : null;
        if (stringExtra2 != null && stringExtra2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        r4 r4VarH = r4.H("mmkv_ringtone_info");
        o.f(r4VarH, "getMMKV(...)");
        if (r4VarH.getBoolean("ringtone_exclusive_has_been_educated", false)) {
            return;
        }
        o3 o3Var = new o3(this, 2, 3, false);
        o3Var.w(getResources().getText(R.string.i2t));
        o3Var.i(R.layout.cgv);
        o3Var.F = new n(o3Var);
        o3Var.A();
    }

    @Override // com.tencent.mm.plugin.ringtone.uic.BaseRingtoneUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.ixs);
        setBackBtn(new hm3.o(this));
        addTextOptionMenu(0, "\u5386\u53f2\u8bb0\u5f55", new p(this));
        setBackGroundColorResource(R.color.f35330a);
        AppCompatActivity context = getContext();
        Object obj = j.f369215a;
        setActionbarColor(f.a(context, R.color.f35330a));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
