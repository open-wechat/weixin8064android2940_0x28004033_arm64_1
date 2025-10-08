package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Build;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class b0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ r0 f76880a;

    public b0(r0 r0Var) {
        this.f76880a = r0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 29) {
            arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
        } else {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        r0 r0Var = this.f76880a;
        r0Var.getClass();
        ma5.g gVarS = ma5.h.a().s(new a0(arrayList, r0Var));
        kotlin.jvm.internal.o.f(gVarS, "$ui(...)");
        e65.u.a(gVarS);
        return Boolean.FALSE;
    }
}
