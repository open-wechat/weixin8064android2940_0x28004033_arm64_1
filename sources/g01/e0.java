package g01;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.security.ui.SecurityAccountIntroUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import vr.v1;

/* loaded from: classes4.dex */
public class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SecurityAccountIntroUI f234527d;

    public e0(SecurityAccountIntroUI securityAccountIntroUI) {
        this.f234527d = securityAccountIntroUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/security/ui/SecurityAccountIntroUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String strE = a3.e();
        SecurityAccountIntroUI securityAccountIntroUI = this.f234527d;
        String strN = k2.n(securityAccountIntroUI.getSharedPreferences(strE, 0), securityAccountIntroUI);
        Intent intent = new Intent();
        if (x8.K0(securityAccountIntroUI.f68984i)) {
            intent.putExtra("rawUrl", String.format(SecurityAccountIntroUI.f68980q, strN));
        } else {
            intent.putExtra("rawUrl", securityAccountIntroUI.f68984i);
        }
        intent.putExtra("useJs", true);
        intent.putExtra("vertical_scroll", true);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, securityAccountIntroUI.getString(R.string.i7y));
        intent.putExtra("show_bottom", false);
        intent.putExtra("showShare", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent, securityAccountIntroUI);
        ie0.a.h(this, "com/tencent/mm/plugin/account/security/ui/SecurityAccountIntroUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
