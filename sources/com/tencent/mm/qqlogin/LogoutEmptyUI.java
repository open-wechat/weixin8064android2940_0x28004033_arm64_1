package com.tencent.mm.qqlogin;

import android.content.Intent;
import android.os.Bundle;
import br4.b;
import br4.p;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WebViewExWindowCloseEvent;
import com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/qqlogin/LogoutEmptyUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "plugin-account_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class LogoutEmptyUI extends MMSecDataActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1) {
            new p().c();
            b bVar = b.f17524a;
            WebViewExWindowCloseEvent webViewExWindowCloseEvent = b.f17525b;
            if (webViewExWindowCloseEvent != null) {
                bVar.a(webViewExWindowCloseEvent);
            }
            b.f17525b = null;
        }
        finish();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        super.onCreate(bundle);
        Intent intent = new Intent(a3.f181960a, (Class<?>) RegByMobileSetPwdUI.class);
        intent.putExtra("kintent_hint", a3.f181960a.getString(R.string.hx9));
        startActivityForResult(intent, 5);
    }
}
