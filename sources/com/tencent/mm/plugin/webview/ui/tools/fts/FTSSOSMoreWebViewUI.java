package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.widget.SOSEditTextView;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class FTSSOSMoreWebViewUI extends BaseSOSWebViewUI {
    public int H4;
    public View I4;

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, q35.m
    public boolean G0() {
        this.f174193s4.f();
        View view = this.I4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSMoreWebViewUI", "onSearchKeyDown", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSMoreWebViewUI", "onSearchKeyDown", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ca(true);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int J6() {
        if (!eo.h.c(23)) {
            return getActionbarColor();
        }
        qt4.d.f();
        return getResources().getColor(R.color.aaw);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b7, code lost:
    
        r3 = r5.optString("hotword");
     */
    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String M9() {
        /*
            r7 = this;
            int r0 = r7.M3
            r1 = 2
            r2 = 8
            if (r0 != r2) goto Lf
            boolean r3 = r7.E3
            if (r3 == 0) goto Lf
            r0 = 2131768703(0x7f10357f, float:1.916866E38)
            goto L57
        Lf:
            r3 = 1
            if (r0 == r3) goto L54
            if (r0 == r1) goto L50
            if (r0 == r2) goto L4c
            r2 = 16
            if (r0 == r2) goto L48
            r2 = 64
            if (r0 == r2) goto L44
            r2 = 128(0x80, float:1.8E-43)
            if (r0 == r2) goto L40
            r2 = 256(0x100, float:3.59E-43)
            if (r0 == r2) goto L3c
            r2 = 384(0x180, float:5.38E-43)
            if (r0 == r2) goto L3c
            r2 = 512(0x200, float:7.17E-43)
            if (r0 == r2) goto L38
            r2 = 1024(0x400, float:1.435E-42)
            if (r0 == r2) goto L34
            r0 = -1
            goto L57
        L34:
            r0 = 2131768699(0x7f10357b, float:1.9168652E38)
            goto L57
        L38:
            r0 = 2131768698(0x7f10357a, float:1.916865E38)
            goto L57
        L3c:
            r0 = 2131768687(0x7f10356f, float:1.9168627E38)
            goto L57
        L40:
            r0 = 2131768688(0x7f103570, float:1.916863E38)
            goto L57
        L44:
            r0 = 2131755637(0x7f100275, float:1.9142159E38)
            goto L57
        L48:
            r0 = 2131768700(0x7f10357c, float:1.9168654E38)
            goto L57
        L4c:
            r0 = 2131768702(0x7f10357e, float:1.9168658E38)
            goto L57
        L50:
            r0 = 2131775062(0x7f104e56, float:1.9181557E38)
            goto L57
        L54:
            r0 = 2131775063(0x7f104e57, float:1.918156E38)
        L57:
            if (r0 >= 0) goto Lc9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131756278(0x7f1004f6, float:1.914346E38)
            java.lang.String r2 = r2.getString(r3)
            r0.append(r2)
            int r2 = r7.M3
            java.lang.String r3 = ""
            android.os.Bundle r4 = new android.os.Bundle     // Catch: java.lang.Exception -> Lc1
            r4.<init>()     // Catch: java.lang.Exception -> Lc1
            java.lang.String r5 = "key"
            java.lang.String r6 = "educationTab"
            r4.putString(r5, r6)     // Catch: java.lang.Exception -> Lc1
            com.tencent.mm.plugin.webview.stub.v0 r5 = r7.B1     // Catch: java.lang.Exception -> Lc1
            android.os.Bundle r1 = r5.ma(r1, r4)     // Catch: java.lang.Exception -> Lc1
            java.lang.String r4 = "result"
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Exception -> Lc1
            java.lang.String r5 = "result_1"
            java.lang.String r1 = r1.getString(r5)     // Catch: java.lang.Exception -> Lc1
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lc1
            if (r1 != 0) goto L97
            goto L98
        L97:
            r4 = r1
        L98:
            r5.<init>(r4)     // Catch: java.lang.Exception -> Lc1
            java.lang.String r1 = "items"
            org.json.JSONArray r1 = r5.optJSONArray(r1)     // Catch: java.lang.Exception -> Lc1
            if (r1 != 0) goto La4
            goto Lc1
        La4:
            r4 = 0
        La5:
            int r5 = r1.length()     // Catch: java.lang.Exception -> Lc1
            if (r4 >= r5) goto Lc1
            org.json.JSONObject r5 = r1.optJSONObject(r4)     // Catch: java.lang.Exception -> Lc1
            java.lang.String r6 = "businessType"
            int r6 = r5.optInt(r6)     // Catch: java.lang.Exception -> Lc1
            if (r6 != r2) goto Lbe
            java.lang.String r1 = "hotword"
            java.lang.String r3 = r5.optString(r1)     // Catch: java.lang.Exception -> Lc1
            goto Lc1
        Lbe:
            int r4 = r4 + 1
            goto La5
        Lc1:
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            return r0
        Lc9:
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r1 = r1.getResources()
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r2 = r2.getResources()
            java.lang.String r0 = r2.getString(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r2 = 2131775061(0x7f104e55, float:1.9181555E38)
            java.lang.String r0 = r1.getString(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSMoreWebViewUI.M9():java.lang.String");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, q35.m
    public void R1(boolean z16) {
        super.R1(z16);
        if (!z16) {
            View view = this.f174189o4;
            view.setPadding(this.H4, 0, view.getPaddingRight(), 0);
            this.f174193s4.g();
        }
        this.f174193s4.f();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public void V9() throws JSONException {
        finish();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public void Z9() {
        super.Z9();
        View view = this.I4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSMoreWebViewUI", "onWebViewPageLoaded", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSMoreWebViewUI", "onWebViewPageLoaded", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cv9;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.I4 = findViewById(R.id.pil);
        SOSEditTextView sOSEditTextView = this.f174193s4;
        sOSEditTextView.getEditText().setOnFocusChangeListener(sOSEditTextView.H);
        this.f174193s4.f();
        this.f174193s4.g();
        this.H4 = is4.a.b(this, 48);
        if (this.K3 == 24) {
            View view = this.I4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSMoreWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSMoreWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        findViewById(R.id.m7g).setOnTouchListener(new r2(this));
        if (getIntent() != null && getIntent().getBooleanExtra("ftsneedkeyboard", false)) {
            getContentView().postDelayed(new s2(this), 128L);
        }
        C8(getResources().getColor(R.color.aaw), !oj.C());
        ImageButton clearBtn = this.f174193s4.getClearBtn();
        if (clearBtn != null) {
            clearBtn.getDrawable().setColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        }
    }
}
