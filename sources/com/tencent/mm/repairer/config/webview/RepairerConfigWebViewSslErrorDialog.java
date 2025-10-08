package com.tencent.mm.repairer.config.webview;

import com.tencent.mm.repairer.group.RepairerGroupWebView;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/webview/RepairerConfigWebViewSslErrorDialog;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigWebViewSslErrorDialog extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_WebViewSslErrorDialog";
    }

    @Override // ur4.g
    public String c() {
        return "\u662f\u5426\u5f00\u542f\u4e09\u65b9\u7f51\u9875SSL\u9519\u8bef\u5f39\u7a97";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupWebView.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_webview_ssl_error_dialog";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u5173\u95ed", "\u542f\u7528");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1");
    }
}
