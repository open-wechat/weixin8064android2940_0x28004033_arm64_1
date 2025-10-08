package com.tencent.mm.plugin.appbrand.report;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes8.dex */
public final class a implements n3 {

    /* renamed from: d */
    public static final a f82727d = new a();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what != d.f82745c) {
            return true;
        }
        d.f(false);
        return true;
    }
}
