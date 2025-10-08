package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class o0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69726d;

    public o0(BaseLoginVoiceUI baseLoginVoiceUI) {
        this.f69726d = baseLoginVoiceUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IllegalAccessException, Resources.NotFoundException, UnsupportedEncodingException {
        String str;
        int itemId = menuItem.getItemId();
        BaseLoginVoiceUI baseLoginVoiceUI = this.f69726d;
        switch (itemId) {
            case TXLiteAVCode.WARNING_MICROPHONE_HOWLING_DETECTED /* 7002 */:
                baseLoginVoiceUI.I[4] = 1;
                Intent intent = new Intent(baseLoginVoiceUI, (Class<?>) MobileInputUI.class);
                intent.putExtra("mobile_input_purpose", 1);
                int[] iArr = new int[5];
                iArr[4] = 1;
                intent.putExtra("kv_report_login_method_data", iArr);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(baseLoginVoiceUI, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "switchUser", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                baseLoginVoiceUI.startActivity((Intent) arrayList.get(0));
                ie0.a.f(baseLoginVoiceUI, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "switchUser", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                break;
            case 7003:
                int i17 = BaseLoginVoiceUI.L;
                baseLoginVoiceUI.getClass();
                GateWayMobileUI.f69032o.a(baseLoginVoiceUI, new Intent(baseLoginVoiceUI, (Class<?>) RegByMobileRegAIOUI.class));
                break;
            case 7004:
                BaseLoginVoiceUI.L6(baseLoginVoiceUI);
                break;
            case 7009:
                BaseLoginVoiceUI.U6(baseLoginVoiceUI, baseLoginVoiceUI.getString(R.string.l8k) + com.tencent.mm.sdk.platformtools.k2.d());
                break;
            case 7010:
                String strD = com.tencent.mm.sdk.platformtools.k2.d();
                String str2 = vn.w0.k() + "_" + System.currentTimeMillis();
                String strE = com.tencent.mm.sdk.platformtools.k2.e();
                cv0.a aVarA = cv0.b.a(strE);
                if (aVarA != null) {
                    strE = aVarA.f206379b;
                    str = aVarA.f206380c;
                } else {
                    str = "";
                }
                BaseLoginVoiceUI.U6(baseLoginVoiceUI, baseLoginVoiceUI.getString(R.string.lse, strD, str2, strE, str));
                break;
            case 7011:
                ((sg1.s1) ((tt.v) bv4.n0.c(tt.v.class))).sa(baseLoginVoiceUI);
                break;
        }
    }
}
