package com.tencent.mm.sdk.platformtools;

import android.content.Context;

/* loaded from: classes6.dex */
public class x6 extends c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c7 f182591a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f182592b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f182593c;

    public x6(c7 c7Var, String str, Context context) {
        this.f182591a = c7Var;
        this.f182592b = str;
        this.f182593c = context;
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public void a(e7 e7Var) {
        String str = "/" + this.f182593c.getPackageName() + "/";
        String str2 = this.f182592b;
        if (str2.contains(str)) {
            b(new d7(str2));
        } else {
            super.a(e7Var);
            this.f182591a.a(e7Var);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public void b(e7 e7Var) {
        this.f182591a.b(e7Var);
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public boolean c() {
        return true;
    }
}
