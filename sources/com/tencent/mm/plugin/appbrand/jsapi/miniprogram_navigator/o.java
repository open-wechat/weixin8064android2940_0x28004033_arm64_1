package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.text.TextUtils;

/* loaded from: classes6.dex */
public class o implements g {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f77396a;

    /* renamed from: b */
    public final /* synthetic */ int f77397b;

    /* renamed from: c */
    public final /* synthetic */ r f77398c;

    public o(r rVar, com.tencent.mm.plugin.appbrand.y yVar, int i16) {
        this.f77398c = rVar;
        this.f77396a = yVar;
        this.f77397b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g
    public void a(boolean z16, String str) {
        String str2;
        String string;
        if (z16) {
            string = "ok";
        } else {
            StringBuilder sb6 = new StringBuilder("fail");
            if (TextUtils.isEmpty(str)) {
                str2 = "";
            } else {
                str2 = " " + str;
            }
            sb6.append(str2);
            string = sb6.toString();
        }
        this.f77396a.a(this.f77397b, this.f77398c.o(string));
    }
}
