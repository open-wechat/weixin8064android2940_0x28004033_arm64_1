package mh4;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public final class b2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f305019a;

    /* renamed from: b, reason: collision with root package name */
    public final String f305020b;

    /* renamed from: c, reason: collision with root package name */
    public String f305021c;

    /* renamed from: d, reason: collision with root package name */
    public String f305022d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f305023e;

    public b2(int i16, String liteAppId, String liteappPage) {
        kotlin.jvm.internal.o.g(liteAppId, "liteAppId");
        kotlin.jvm.internal.o.g(liteappPage, "liteappPage");
        this.f305019a = liteAppId;
        this.f305020b = liteappPage;
    }

    public final String a() {
        return this.f305019a + this.f305020b;
    }

    public final boolean b(boolean z16) {
        String str = this.f305021c;
        if (str == null) {
            return false;
        }
        if (kotlin.jvm.internal.o.b(str, "clicfg_discover_search_use_liteapp")) {
            return true;
        }
        try {
            return x8.O(qy1.d.g().j(str, "0", z16, true), 0) != 0;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("webSearch", "exception = " + e16.getStackTrace(), null);
            return false;
        }
    }
}
