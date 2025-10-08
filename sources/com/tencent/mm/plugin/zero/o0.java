package com.tencent.mm.plugin.zero;

import android.content.Context;

@cv4.b(dependencies = {n1.class})
/* loaded from: classes7.dex */
public class o0 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final String[] f178453d = {"wechatvoicesilk", "linebreak"};

    /* renamed from: e, reason: collision with root package name */
    public final String[] f178454e = new String[0];

    @Override // bv4.w
    public void onCreate(Context context) {
        for (String str : this.f178453d) {
            eo.d0.o(str);
        }
        for (String str2 : this.f178454e) {
            eo.d0.o(str2);
        }
    }
}
