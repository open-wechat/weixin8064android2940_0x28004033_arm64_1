package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Build;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class e0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ kotlin.jvm.internal.c0 f76930a;

    /* renamed from: b */
    public final /* synthetic */ r0 f76931b;

    public e0(kotlin.jvm.internal.c0 c0Var, r0 r0Var) {
        this.f76930a = c0Var;
        this.f76931b = r0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String str = Build.VERSION.SDK_INT >= 29 ? "android.permission.READ_EXTERNAL_STORAGE" : "android.permission.WRITE_EXTERNAL_STORAGE";
        r0 r0Var = this.f76931b;
        boolean zB = ue.u.b(r0Var.f77175a.getF139119d(), r0Var.f77175a, str);
        kotlin.jvm.internal.c0 c0Var = this.f76930a;
        c0Var.f292771d = zB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ChooseMediaWorkFlow", "has external storage permission: " + c0Var.f292771d, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.RECORD_AUDIO");
        arrayList.add("android.permission.CAMERA");
        ma5.g gVarS = ma5.h.a().s(new a0(arrayList, r0Var));
        kotlin.jvm.internal.o.f(gVarS, "$ui(...)");
        e65.u.a(gVarS);
        return Boolean.FALSE;
    }
}
