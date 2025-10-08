package com.tencent.mm.repairer.config.webview;

import com.tencent.mm.repairer.group.RepairerGroupWebView;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/webview/RepairerConfigChooseFromWx;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigChooseFromWx extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_WebViewChooseFromWX";
    }

    @Override // ur4.g
    public String c() {
        return "\u662f\u5426\u4f7f\u7528\u5fae\u4fe1\u9009\u62e9\u5668\u9009\u62e9\u56fe\u7247\u53ca\u89c6\u9891";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupWebView.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_webview_use_wx_chooser_v2";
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
