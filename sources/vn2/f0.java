package vn2;

import com.tencent.mm.feature.finder.live.v4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final f0 f385027d = new f0();

    public f0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Iterator it = ((ArrayList) ((v4) bv4.n0.c(v4.class)).Wc().x0()).iterator();
        while (it.hasNext()) {
            z52.h hVar = (z52.h) it.next();
            kotlin.jvm.internal.o.d(mapSynchronizedMap);
            mapSynchronizedMap.put(hVar.field_rewardProductId, hVar);
        }
        return mapSynchronizedMap;
    }
}
