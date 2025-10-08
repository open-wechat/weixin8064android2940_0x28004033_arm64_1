package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.HashSet;
import kotlin.Metadata;
import nt0.n8;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/voiceprint/ui/VoicePrintStateSettingUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes.dex */
public final class VoicePrintStateSettingUI extends MMActivity {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f166146g = 0;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f166147e = oh5.h.a(new f0(this));

    /* renamed from: f, reason: collision with root package name */
    public boolean f166148f;

    public static final void K6(VoicePrintStateSettingUI voicePrintStateSettingUI, boolean z16) {
        voicePrintStateSettingUI.getClass();
        m2.j("MicroMsg.VoicePrintStateSettingUI", "showSwitchView() called with: enable = " + z16, null);
        voicePrintStateSettingUI.N6().f215245b.setVisibility(8);
        voicePrintStateSettingUI.N6().f215249f.setVisibility(8);
        voicePrintStateSettingUI.N6().f215250g.setVisibility(0);
        voicePrintStateSettingUI.N6().f215246c.setCheck(z16);
        voicePrintStateSettingUI.N6().f215246c.setSwitchListener(new q0(voicePrintStateSettingUI));
        voicePrintStateSettingUI.N6().f215248e.setOnClickListener(new r0(voicePrintStateSettingUI));
        voicePrintStateSettingUI.N6().f215247d.setOnClickListener(new s0(voicePrintStateSettingUI));
    }

    public final void L6(int i16) {
        m2.j("MicroMsg.VoicePrintStateSettingUI", "checkState() called with: opCode = " + i16, null);
        r3 r3VarP = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.k9p), true, false, j0.f166202d);
        r3VarP.show();
        kotlinx.coroutines.l.d(us4.m.b(this), null, null, new i0(i16, this, r3VarP, null), 3, null);
    }

    public final void M6() throws ClassNotFoundException {
        m2.j("MicroMsg.VoicePrintStateSettingUI", "createLock() called", null);
        Intent intent = new Intent();
        intent.setClass(this, VoiceCreateUI.class);
        intent.putExtra("kscene_type", 71);
        intent.putExtra("trans_out_anim", R.anim.f34702dd);
        intent.putExtra("createVoicePrint", true);
        startActivityForResult(intent, 1);
        overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
    }

    public final dp.e N6() {
        return (dp.e) ((oh5.n) this.f166147e).getValue();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d4j;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.VoicePrintStateSettingUI", "onActivityResult() called with: requestCode = " + i16 + ", resultCode = " + i17 + ", data = " + intent, null);
        if (i16 == 1 && i17 == -1) {
            if (intent != null ? intent.getBooleanExtra("KIsCreateSuccess", false) : false) {
                L6(1);
                return;
            } else {
                this.f166148f = true;
                return;
            }
        }
        if (i16 == 2 && i17 == -1) {
            if (intent != null ? intent.getBooleanExtra("KIsCreateSuccess", false) : false) {
                L6(0);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        r2 r2VarQ = n8.b().q();
        y2 y2Var = y2.USERINFO_VOICEPRINT_MORE_TAB_DOT_SHOW_BOOLEAN;
        Boolean bool = Boolean.FALSE;
        r2VarQ.x(y2Var, bool);
        n8.b().q().x(y2.USERFINO_VOICEPRINT_SETTING_DOT_SHOW_BOOLEAN, bool);
        n8.b().q().x(y2.USERINFO_VOICEPRINT_SETTING_ACCOUNT_INFO_DOT_SHOW_BOOLEAN, bool);
        n8.b().q().x(y2.USERINFO_VOICEPRINT_SETTING_ACCOUNT_INFO_NEW_SHOW_BOOLEAN, bool);
        setBackBtn(new k0(this));
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        oj.p0(N6().f215251h.getPaint());
        L6(0);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        if (grantResults.length == 0) {
            m2.j("MicroMsg.VoicePrintStateSettingUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.VoicePrintStateSettingUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(grantResults[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 80) {
            if (grantResults[0] == 0) {
                M6();
            } else {
                tw4.e1.B(this, getString(R.string.hhn), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new l0(this), m0.f166207d);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.f166148f) {
            L6(0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(z.class);
    }
}
