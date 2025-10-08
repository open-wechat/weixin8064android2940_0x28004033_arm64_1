package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.app.Instrumentation;
import android.content.Intent;
import java.util.List;

/* loaded from: classes8.dex */
public final class c5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j5 f74962d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(j5 j5Var) {
        super(1);
        this.f74962d = j5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Instrumentation.ActivityResult it = (Instrumentation.ActivityResult) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int resultCode = it.getResultCode();
        Intent resultData = it.getResultData();
        j5 j5Var = this.f74962d;
        if (resultCode == -1) {
            List stringArrayListExtra = resultData != null ? resultData.getStringArrayListExtra("RESULT_KEY_UPDATED_LIST") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = ph5.p0.f327427d;
            }
            if (stringArrayListExtra.isEmpty()) {
                j5Var.f75142h.f58997i = 2L;
                j5Var.f75143i.a();
            } else {
                j5Var.f75137c = w4.f75306d;
                j5Var.f75142h.f58997i = 1L;
                j5Var.h().b(stringArrayListExtra);
                j5Var.c(j5Var.h().f89253d);
            }
        } else {
            j5Var.f75143i.a();
        }
        return oh5.f0.f319900a;
    }
}
