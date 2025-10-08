package qy4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f340946a = new LinkedHashMap();

    public static final void a(String message, di5.a block) {
        o.g(message, "message");
        o.g(block, "block");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MvvmMsgDataSource", message + " start:[" + jCurrentTimeMillis + ']', null);
        block.invoke();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        f340946a.put(message, Long.valueOf(jCurrentTimeMillis2));
        m2.j("MvvmMsgDataSource", message + " cost:[" + jCurrentTimeMillis2 + ']', null);
    }
}
