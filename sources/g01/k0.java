package g01;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.security.ui.SecurityAccountVerifyUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.ArrayList;
import rg0.j1;
import rg0.m;
import vr.v1;

/* loaded from: classes7.dex */
public class k0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SecurityAccountVerifyUI f234539d;

    public k0(SecurityAccountVerifyUI securityAccountVerifyUI) {
        this.f234539d = securityAccountVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/security/ui/SecurityAccountVerifyUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder();
        j1.b();
        sb6.append(m.e());
        sb6.append(",");
        sb6.append(k0.class.getName());
        sb6.append(",L600_300,");
        j1.b();
        sb6.append(m.f("L600_300"));
        sb6.append(",1");
        l01.a.b(10645, sb6.toString());
        String strE = a3.e();
        SecurityAccountVerifyUI securityAccountVerifyUI = this.f234539d;
        String strN = k2.n(securityAccountVerifyUI.getSharedPreferences(strE, 0), securityAccountVerifyUI);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", String.format(SecurityAccountVerifyUI.f68989t, strN));
        intent.putExtra("useJs", true);
        intent.putExtra("vertical_scroll", true);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, securityAccountVerifyUI.getString(R.string.i7y));
        intent.putExtra("show_bottom", false);
        intent.putExtra("showShare", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent, securityAccountVerifyUI);
        ie0.a.h(this, "com/tencent/mm/plugin/account/security/ui/SecurityAccountVerifyUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
