package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class kw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final kw f119945d = new kw();

    public kw() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        jw jwVar = new jw();
        jwVar.g(3901, "timeline_tab_cache_time_value");
        jwVar.a("KEEP_URL_VALID_TIME", ph5.c0.i(259200, 60), ph5.c0.i("\u9ed8\u8ba43\u5929", "1\u5206\u949f"));
        return jwVar;
    }
}
