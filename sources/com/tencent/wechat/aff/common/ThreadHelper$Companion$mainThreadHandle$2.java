package com.tencent.wechat.aff.common;

import android.os.Handler;
import android.os.Looper;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/Handler;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ThreadHelper$Companion$mainThreadHandle$2 extends q implements a {
    public static final ThreadHelper$Companion$mainThreadHandle$2 INSTANCE = new ThreadHelper$Companion$mainThreadHandle$2();

    public ThreadHelper$Companion$mainThreadHandle$2() {
        super(0);
    }

    @Override // di5.a
    public final Handler invoke() {
        return new Handler(Looper.getMainLooper());
    }
}
