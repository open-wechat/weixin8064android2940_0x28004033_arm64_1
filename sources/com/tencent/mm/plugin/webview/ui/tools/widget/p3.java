package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class p3 {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f177329b = Pattern.compile(".*#.*wechat_redirect");

    /* renamed from: a, reason: collision with root package name */
    public final String f177330a;

    public p3(String str) {
        this.f177330a = null;
        this.f177330a = str;
    }

    public int a(String str, boolean z16) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWebViewClient", "getReason fail, url is null", null);
            return 0;
        }
        if (str.equals(this.f177330a) && z16) {
            return 0;
        }
        return f177329b.matcher(str).find() ? 2 : 1;
    }
}
