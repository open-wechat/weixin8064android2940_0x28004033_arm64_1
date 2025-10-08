package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class gh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final gh f119722d = new gh();

    public gh() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(5, "ocr\u8bc6\u522b\u81ea\u52a8\u9690\u85cf\u63a7\u4ef6\u65f6\u957f", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_enable_ocr_alpha_duration, false, 2, null);
        aVar.a("FINDER_OCR_CHECK_COMPONENT_DURATION", ph5.c0.i(0, 5, 10), ph5.c0.i("0\u79d2", "5\u79d2\uff08\u9ed8\u8ba4\uff09", "10\u79d2"));
        return aVar;
    }
}
