package com.tencent.mm.plugin.messenger.foundation;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import r53.c3;

@cv4.b
/* loaded from: classes9.dex */
public class u extends bv4.w implements c3 {
    public void aa(Context context, di5.l callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            kotlinx.coroutines.l.d(us4.m.b(appCompatActivity), kotlinx.coroutines.p1.f293214a, null, new v53.f(callback, null), 2, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BatchGetContactHelper", "tryRequest not lifeCycleOwner", null);
            callback.invoke(Boolean.FALSE);
        }
    }
}
