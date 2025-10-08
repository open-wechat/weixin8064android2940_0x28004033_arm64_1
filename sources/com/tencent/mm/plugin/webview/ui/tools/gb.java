package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class gb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f174743d;

    public gb(WebViewUI webViewUI) {
        this.f174743d = webViewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        intent.setClassName(this.f174743d, "com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUI");
        intent.putExtra("entry_fix_tools", 1);
        WebViewUI webViewUI = this.f174743d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(webViewUI, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$39", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        webViewUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(webViewUI, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI$39", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
