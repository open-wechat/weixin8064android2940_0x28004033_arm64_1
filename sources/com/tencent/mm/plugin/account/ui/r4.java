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
public class r4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69792d;

    public r4(LoginHistoryUI loginHistoryUI) {
        this.f69792d = loginHistoryUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IllegalAccessException, Resources.NotFoundException, UnsupportedEncodingException {
        String str;
        int itemId = menuItem.getItemId();
        LoginHistoryUI loginHistoryUI = this.f69792d;
        switch (itemId) {
            case TXLiteAVCode.WARNING_MICROPHONE_HOWLING_DETECTED /* 7002 */:
                loginHistoryUI.W[4] = 1;
                Intent intent = new Intent(loginHistoryUI, (Class<?>) MobileInputUI.class);
                intent.putExtra("mobile_input_purpose", 1);
                int[] iArr = new int[5];
                iArr[4] = 1;
                intent.putExtra("kv_report_login_method_data", iArr);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(loginHistoryUI, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "switchUser", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                loginHistoryUI.startActivity((Intent) arrayList.get(0));
                ie0.a.f(loginHistoryUI, "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "switchUser", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                break;
            case 7003:
                int i17 = LoginHistoryUI.Z;
                loginHistoryUI.getClass();
                GateWayMobileUI.f69032o.a(loginHistoryUI, new Intent(loginHistoryUI, (Class<?>) RegByMobileRegAIOUI.class));
                break;
            case 7004:
                LoginHistoryUI.K6(loginHistoryUI);
                break;
            case 7009:
                LoginHistoryUI.W6(loginHistoryUI, loginHistoryUI.getString(R.string.l8k) + com.tencent.mm.sdk.platformtools.k2.d());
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
                LoginHistoryUI.W6(loginHistoryUI, loginHistoryUI.getString(R.string.lse, strD, str2, strE, str));
                break;
            case 7011:
                ((sg1.s1) ((tt.v) bv4.n0.c(tt.v.class))).sa(loginHistoryUI);
                break;
        }
    }
}
