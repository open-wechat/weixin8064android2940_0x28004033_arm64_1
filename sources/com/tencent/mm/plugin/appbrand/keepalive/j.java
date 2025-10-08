package com.tencent.mm.plugin.appbrand.keepalive;

import android.text.TextUtils;
import com.tencent.mm.app.z;
import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public enum j {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final Set f79226d = Collections.newSetFromMap(new ConcurrentHashMap());

    j() {
    }

    public static void a(Runnable runnable) {
        String str = z.f51272c;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        l.a(z9.f182649a, new IPCString(str), h.class, new g(runnable));
    }
}
