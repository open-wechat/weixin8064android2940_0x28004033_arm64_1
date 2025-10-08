package com.tencent.mm.plugin.webview.luggage;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class c4 {

    /* renamed from: a */
    public final HashMap f172122a = new HashMap();

    /* renamed from: b */
    public final HashMap f172123b = new HashMap();

    /* renamed from: c */
    public final HashMap f172124c = new HashMap();

    /* renamed from: d */
    public final e0 f172125d;

    public c4(e0 e0Var) {
        this.f172125d = e0Var;
    }

    public final String a(String str) {
        int iIndexOf;
        return (!x8.K0(str) && (iIndexOf = str.indexOf("#")) >= 0) ? str.substring(0, iIndexOf) : str;
    }

    public String b() {
        String strU = this.f172125d.u();
        if (x8.K0(strU)) {
            return null;
        }
        return (String) this.f172122a.get(a(strU));
    }
}
