package bd4;

import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.floatcard.VoipFloatCardPermissionDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class f1 implements l3 {

    /* renamed from: a */
    public final /* synthetic */ VoipFloatCardPermissionDialog f14558a;

    /* renamed from: b */
    public final /* synthetic */ o3 f14559b;

    public f1(VoipFloatCardPermissionDialog voipFloatCardPermissionDialog, o3 o3Var) {
        this.f14558a = voipFloatCardPermissionDialog;
        this.f14559b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() throws IllegalAccessException, IllegalArgumentException {
        boolean zC = eo.h.c(23);
        o3 o3Var = this.f14559b;
        VoipFloatCardPermissionDialog voipFloatCardPermissionDialog = this.f14558a;
        if (zC) {
            try {
                Object obj = Settings.class.getField("ACTION_MANAGE_OVERLAY_PERMISSION").get(Settings.class);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                if (!x8.K0((String) obj)) {
                    VoipFloatCardPermissionDialog voipFloatCardPermissionDialog2 = this.f14558a;
                    Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + a3.f181961b));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(voipFloatCardPermissionDialog2, arrayList.toArray(), "com/tencent/mm/plugin/voip/floatcard/VoipFloatCardPermissionDialog$showDialog$dialog$1$2", "onClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    voipFloatCardPermissionDialog2.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(voipFloatCardPermissionDialog2, "com/tencent/mm/plugin/voip/floatcard/VoipFloatCardPermissionDialog$showDialog$dialog$1$2", "onClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    o3Var.z();
                    voipFloatCardPermissionDialog.finish();
                    return;
                }
            } catch (Exception e16) {
                m2.e("VoipFloatCardPermission", "getField:ACTION_MANAGE_OVERLAY_PERMISSION! Error:%s, etype:%s", e16.getMessage(), e16.getClass().getCanonicalName());
            }
        }
        String string = voipFloatCardPermissionDialog.getString(R.string.fb_);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Intent intent2 = new Intent();
        intent2.putExtra("rawUrl", string);
        intent2.putExtra("useJs", true);
        intent2.putExtra("vertical_scroll", true);
        oq4.l.j(voipFloatCardPermissionDialog, "webview", ".ui.tools.WebViewUI", intent2, null);
        o3Var.z();
        voipFloatCardPermissionDialog.finish();
    }
}
