package sx;

import ah0.v;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f359444a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f359445b = oh5.h.a(e.f359443d);

    /* renamed from: c, reason: collision with root package name */
    public static boolean f359446c = true;

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f359447d = oh5.h.a(b.f359439d);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f359448e = new ConcurrentHashMap();

    public static void a(f fVar, int i16, Bundle bundle, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            bundle = null;
        }
        fVar.getClass();
        if (((Boolean) ((oh5.n) f359445b).getValue()).booleanValue()) {
            if (i16 != 1 || !f359446c) {
                v.K("MicroMsg.EcsInitCgiHandler", true, new d(i16, bundle));
            } else {
                m2.j("MicroMsg.EcsInitCgiHandler", "isFirstAppForeground true , coincides with SceneProcessBoot", null);
                f359446c = false;
            }
        }
    }
}
