package com.tencent.mm.plugin.finder.storage;

import com.tencent.thumbplayer.api.TPOptionalID;

/* loaded from: classes6.dex */
public final class em extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final em f119596d = new em();

    public em() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(200, "\u53cc\u6307\u5916\u6269 fling\u89e6\u53d1\u65f6\u7684\u8ddd\u79bb\u9608\u503c", null);
        aVar.a("FINDER_SCALE_SPEED_FLING_CONFIG", ph5.c0.i(200, 100, 150, 200, 250, 300, Integer.valueOf(TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE)), ph5.c0.i("200", "100", "150", "200", "250", "300", "350"));
        return aVar;
    }
}
