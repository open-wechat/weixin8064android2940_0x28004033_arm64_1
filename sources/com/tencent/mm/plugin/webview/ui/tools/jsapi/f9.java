package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class f9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShareToQQWeiboUI f175005d;

    public f9(ShareToQQWeiboUI shareToQQWeiboUI) {
        this.f175005d = shareToQQWeiboUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShareToQQWeiboUI shareToQQWeiboUI = this.f175005d;
        int intExtra = shareToQQWeiboUI.getIntent().getIntExtra("type", 0);
        String stringExtra = shareToQQWeiboUI.getIntent().getStringExtra("shortUrl");
        String string = shareToQQWeiboUI.f174843f.getText().toString();
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.e1 e1Var = new com.tencent.mm.modelsimple.e1(intExtra, stringExtra, string);
        rg0.j1.d().g(e1Var);
        shareToQQWeiboUI.f174842e = tw4.e1.P(shareToQQWeiboUI.getContext(), shareToQQWeiboUI.getString(R.string.yv), shareToQQWeiboUI.getString(R.string.lb6), true, true, new e9(this, e1Var));
        return true;
    }
}
