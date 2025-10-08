package com.tencent.mm.plugin.webview.ui.tools.game;

import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.core.g3;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.g;
import kk4.c;
import kk4.d;
import kk4.f;
import yi1.h;

/* loaded from: classes6.dex */
public class GameChattingRoomWebViewUI extends WebViewUI {

    /* renamed from: q3 */
    public String f174715q3 = "";

    /* renamed from: r3 */
    public final int f174716r3 = 4;

    /* renamed from: s3 */
    public final int f174717s3 = 5;

    /* renamed from: t3 */
    public final g f174718t3 = new c(this);

    /* renamed from: u3 */
    public final g f174719u3 = new d(this);

    /* renamed from: v3 */
    public final g3 f174720v3 = new f(this);

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public c3 U6() {
        c3 c3VarU6 = super.U6();
        c3VarU6.F(this.f174720v3);
        return c3VarU6;
    }

    public void Z8(String str) {
        m2.j("MicroMsg.GameChattingRoomWebViewUI", "url = %s", str);
        this.f174715q3 = str;
        String stringExtra = getIntent().getStringExtra("action");
        if (stringExtra != null) {
            String stringExtra2 = getIntent().getStringExtra("app_name");
            String string = stringExtra2 == null ? getString(R.string.ig) : getString(R.string.bay, stringExtra2);
            String string2 = getString(R.string.bb5);
            boolean zEquals = stringExtra.equals("action_create");
            g gVar = this.f174719u3;
            g gVar2 = this.f174718t3;
            if (zEquals) {
                h.a(this.mController, getString(R.string.bly), string, string2, gVar2, gVar);
            } else if (stringExtra.equals("action_join")) {
                h.a(this.mController, getString(R.string.g6s), string, string2, gVar2, gVar);
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.C1.N0(this.f174720v3);
        super.onDestroy();
    }
}
