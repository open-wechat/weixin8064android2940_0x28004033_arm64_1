package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r1 f120313d = new r1();

    public r1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "\u662f\u5426\u57fa\u4e8e\u89c6\u9891\u6587\u4ef6\u89c4\u683c\u7b5b\u9009", null);
        aVar.c(iw1.d0.clicfg_channel_sharpen_android_fileformat_limit, false);
        aVar.a("ENABLE_FILEFORMAT_LIMIT", new ArrayList(ph5.c0.i(0, 1)), ph5.c0.i("\u5173\u95ed", "\u6253\u5f00"));
        return aVar;
    }
}
