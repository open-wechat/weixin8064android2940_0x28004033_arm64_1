package at2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f9109a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f9110b = new HashMap();

    public final void a(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        HashMap map = f9110b;
        map.remove(sessionId);
        m2.j("MicroMsg.AlbumResultDispatcher", "unregisterCallback: count " + map.size(), null);
    }
}
