package lx1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static volatile c f301257b;

    /* renamed from: a, reason: collision with root package name */
    public final a f301258a = new d();

    public c() {
        if (fx1.b.o()) {
            m2.j("HABBYGE-MALI.ActivityDao_MMKV", "ActivityDao_MMKV reset", null);
            gx1.c.d("hell_aty_action_mmkv_key", new byte[0]);
        }
    }

    public static c a() {
        if (f301257b == null) {
            synchronized (c.class) {
                if (f301257b == null) {
                    f301257b = new c();
                }
            }
        }
        return f301257b;
    }
}
