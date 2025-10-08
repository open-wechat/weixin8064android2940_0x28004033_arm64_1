package com.tencent.mm.sdk.platformtools;

import android.content.Context;

/* loaded from: classes6.dex */
public class w6 extends c7 {

    /* renamed from: a */
    public final /* synthetic */ c7 f182564a;

    /* renamed from: b */
    public final /* synthetic */ String f182565b;

    /* renamed from: c */
    public final /* synthetic */ Context f182566c;

    public w6(c7 c7Var, String str, Context context) {
        this.f182564a = c7Var;
        this.f182565b = str;
        this.f182566c = context;
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public void a(e7 e7Var) {
        String str = "/" + this.f182566c.getPackageName() + "/";
        String str2 = this.f182565b;
        if (str2.contains(str)) {
            b(new d7(str2));
        } else {
            super.a(e7Var);
            this.f182564a.a(e7Var);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public void b(e7 e7Var) {
        this.f182564a.b(e7Var);
    }
}
