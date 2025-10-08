package com.tencent.mm.plugin.lite;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001JH\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0087 \u00a2\u0006\u0004\b\r\u0010\u000e\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/lite/LiteAppLibPack;", "", "", "vmpbuffer", "", "vmpsize", "bufferinput", "bufferoutput", "buffersize", "iv", "Loh5/x;", "deviceid", "Loh5/f0;", "randomBuffer", "([BI[B[BI[BJ)V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class LiteAppLibPack {
    static {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("KJVM");
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/lite/LiteAppLibPack", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/mm/plugin/lite/LiteAppLibPack", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        } catch (Exception e16) {
            m2.n("libpack", e16, "loadLibrary failed:%s", e16.getMessage());
        }
    }

    public final native void randomBuffer(byte[] vmpbuffer, int vmpsize, byte[] bufferinput, byte[] bufferoutput, int buffersize, byte[] iv5, long deviceid);
}
