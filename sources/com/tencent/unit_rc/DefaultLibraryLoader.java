package com.tencent.unit_rc;

import com.tencent.cso.CsoLoader;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\b"}, d2 = {"Lcom/tencent/unit_rc/DefaultLibraryLoader;", "Lcom/tencent/unit_rc/LibraryLoader;", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "Loh5/f0;", "loadLibrary", "<init>", "()V", "unit_rc_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes.dex */
public final class DefaultLibraryLoader implements LibraryLoader {
    private byte _hellAccFlag_;

    @Override // com.tencent.unit_rc.LibraryLoader
    public void loadLibrary(String name) {
        o.g(name, "name");
        ArrayList arrayList = new ArrayList();
        arrayList.add(name);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/unit_rc/DefaultLibraryLoader", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/unit_rc/DefaultLibraryLoader", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }
}
