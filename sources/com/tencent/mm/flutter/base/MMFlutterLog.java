package com.tencent.mm.flutter.base;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.i;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/flutter/base/MMFlutterLog;", "", "()V", "Companion", "mm_foundation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MMFlutterLog {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private byte _hellAccFlag_;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002H\u0087 \u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/flutter/base/MMFlutterLog$Companion;", "", "", "getLogHandler", "mm_foundation_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        public Companion(i iVar) {
        }

        public final long getLogHandler() {
            return MMFlutterLog.getLogHandler();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("mm_foundation_lib");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/flutter/base/MMFlutterLog", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/flutter/base/MMFlutterLog", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static final native long getLogHandler();
}
