package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes13.dex */
public class f0 {

    /* renamed from: c, reason: collision with root package name */
    public List f174385c;

    /* renamed from: d, reason: collision with root package name */
    public int f174386d;

    /* renamed from: a, reason: collision with root package name */
    public String f174383a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f174384b = "";

    /* renamed from: e, reason: collision with root package name */
    public Map f174387e = new HashMap();

    public f0(BaseSOSWebViewUI baseSOSWebViewUI) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return f0Var.f174386d == this.f174386d && f0Var.f174384b.equals(this.f174384b);
    }
}
