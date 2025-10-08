package com.tencent.mm.ui.chatting;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.wework.api.IWWAPI;

@cv4.b
/* loaded from: classes7.dex */
public final class bc extends bv4.w implements d90.k1 {
    public void aa(Context context, com.tencent.mm.storage.i8 i8Var, IWWAPI.WWAppType wwAppType) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(wwAppType, "wwAppType");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((e45.d1) zVar.a((AppCompatActivity) context).a(e45.d1.class)).I3(i8Var, wwAppType);
    }
}
