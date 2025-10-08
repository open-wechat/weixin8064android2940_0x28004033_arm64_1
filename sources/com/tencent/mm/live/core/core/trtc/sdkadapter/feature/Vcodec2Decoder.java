package com.tencent.mm.live.core.core.trtc.sdkadapter.feature;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import lb0.q;

/* loaded from: classes.dex */
public class Vcodec2Decoder {
    static {
        q.a();
        ArrayList arrayList = new ArrayList();
        arrayList.add("voipCodec");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/live/core/core/trtc/sdkadapter/feature/Vcodec2Decoder", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/live/core/core/trtc/sdkadapter/feature/Vcodec2Decoder", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static long a() {
        return getVideoDecodeFactoryInterfacePointer();
    }

    private static final native long getVideoDecodeFactoryInterfacePointer();
}
