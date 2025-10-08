package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.feed.i00;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class hl implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicFeedUI f104375d;

    public hl(FinderTopicFeedUI finderTopicFeedUI) {
        this.f104375d = finderTopicFeedUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 10004) {
            FinderTopicFeedUI context = this.f104375d;
            i00 i00Var = context.f103835s;
            if (i00Var == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            String str = i00Var.H;
            if (str != null) {
                kotlin.jvm.internal.o.g(context, "context");
                String str2 = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=%d&wechat_real_lang=%s&topic_wording=%s", Arrays.copyOf(new Object[]{64, com.tencent.mm.sdk.platformtools.k2.d(), str}, 3));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                Intent intent = new Intent();
                intent.putExtra("rawUrl", str2);
                oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            }
        }
    }
}
