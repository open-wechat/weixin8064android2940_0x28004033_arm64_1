package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class yw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final yw f120724d = new yw();

    public yw() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1000, "Media\u5b57\u6570\u9650\u523615", null);
        aVar.b("FinderMediaPublishTextLimit");
        aVar.a("MEDIA_TEXT_LIMIT_CONFIG", ph5.b0.c(15), ph5.b0.c("Media\u5b57\u6570\u9650\u523615"));
        return aVar;
    }
}
