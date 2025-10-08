package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.LauncherUI;
import dl.x00;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class VoipAddressUI extends MMBaseSelectContactUI {
    public List D;
    public boolean E = false;
    public boolean F = false;
    public String G = "";
    public final IListener H = new IListener<VoipEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.ui.contact.VoipAddressUI.1
        {
            this.__eventId = -797557590;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = ((VoipEvent) iEvent).f52286g.f214525b;
            VoipAddressUI voipAddressUI = VoipAddressUI.this;
            if (i16 == 7) {
                voipAddressUI.finish();
                return false;
            }
            if (i16 != 8) {
                return false;
            }
            voipAddressUI.finish();
            return false;
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public static void p7(Context context) {
        boolean z16 = 1 == com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("VOIPCallType"), 0) ? 1 : 0;
        Intent intent = new Intent(context, (Class<?>) VoipAddressUI.class);
        intent.putExtra("Add_address_titile", context.getString(R.string.f45901fx));
        intent.putExtra("voip_video", z16);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/contact/VoipAddressUI", "inviteVoip", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/contact/VoipAddressUI", "inviteVoip", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11034, 1, Integer.valueOf(!z16));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        i0 i0Var = new i0();
        i0Var.f193861b = true;
        i0Var.f193860a = true;
        return new h0(this, this.D, true, false, i0Var);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return new e5(this, this.D, false, this.B);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        return new int[]{131072};
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        String stringExtra = getIntent().getStringExtra("Add_address_titile");
        return !com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) ? getString(R.string.f45901fx) : stringExtra;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        com.tencent.mm.ui.contact.item.d dVar = (com.tencent.mm.ui.contact.item.d) this.f193522e.getAdapter().getItem(i16);
        if (dVar == null || (str = dVar.f193927r) == null) {
            return;
        }
        this.G = str;
        if (this.F) {
            o7();
        } else {
            n7();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        String stringExtra = getIntent().getStringExtra("LauncherUI.Shortcut.LaunchType");
        this.F = getIntent().getBooleanExtra("voip_video", true);
        if (stringExtra != null) {
            this.E = true;
            if (stringExtra.equals("launch_type_voip")) {
                this.F = true;
            } else if (stringExtra.equals("launch_type_voip_audio")) {
                this.F = false;
            }
        }
        ArrayList arrayList = new ArrayList();
        this.D = arrayList;
        arrayList.addAll(h5.b());
        this.D.addAll(nt0.b2.g());
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void g7() {
        if (this.E) {
            Intent intent = new Intent(this, (Class<?>) LauncherUI.class);
            intent.addFlags(67108864);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/contact/VoipAddressUI", "onBackBtnPress", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/ui/contact/VoipAddressUI", "onBackBtnPress", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        hideVKB();
        finish();
    }

    public void n7() {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(this, "android.permission.RECORD_AUDIO", 82, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipAddressUI", "summerper checkPermission checkmicrophone[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), this);
        if (zA) {
            VoipEvent voipEvent = new VoipEvent();
            x00 x00Var = voipEvent.f52286g;
            x00Var.f214525b = 5;
            x00Var.f214528e = this.G;
            x00Var.f214527d = this;
            int i16 = this.E ? 2 : 1;
            x00Var.f214529f = 3;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11033, Integer.valueOf(i16), 2, 0);
            voipEvent.e();
            hideVKB();
        }
    }

    public final void o7() {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(this, "android.permission.CAMERA", 19, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipAddressUI", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), this);
        if (zA) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            boolean zA2 = pp4.u.a(this, "android.permission.RECORD_AUDIO", 19, "", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipAddressUI", "summerper checkPermission checkmicrophone[%b], stack[%s], activity[%s]", Boolean.valueOf(zA2), new com.tencent.mm.sdk.platformtools.c4(), this);
            if (zA2) {
                VoipEvent voipEvent = new VoipEvent();
                x00 x00Var = voipEvent.f52286g;
                x00Var.f214525b = 5;
                x00Var.f214528e = this.G;
                x00Var.f214527d = this;
                int i16 = this.E ? 2 : 1;
                x00Var.f214529f = 2;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11033, Integer.valueOf(i16), 1, 0);
                voipEvent.e();
                hideVKB();
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.H.alive();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.H.dead();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipAddressUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipAddressUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 19) {
            if (i16 != 82) {
                return;
            }
            if (iArr[0] == 0) {
                n7();
                return;
            } else {
                tw4.e1.B(this, getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new gc(this), null);
                return;
            }
        }
        if (iArr[0] == 0) {
            o7();
            return;
        }
        int i17 = "android.permission.CAMERA".equals(strArr[0]) ? R.string.hh8 : R.string.hhn;
        if (iArr[0] == 0) {
            return;
        }
        tw4.e1.B(this, getString(i17), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new ec(this), new fc(this));
    }
}
