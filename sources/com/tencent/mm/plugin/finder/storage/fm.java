package com.tencent.mm.plugin.finder.storage;

import com.tencent.thumbplayer.api.TPOptionalID;

/* loaded from: classes6.dex */
public final class fm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final fm f119671d = new fm();

    public fm() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(300, "\u53cc\u6307\u5916\u6269 fling\u89e6\u53d1\u65f6\u7684\u901f\u5ea6\u9608\u503c", null);
        aVar.a("FINDER_SCALE_SPEED_FLING_CONFIG", ph5.c0.i(300, 200, 250, 300, Integer.valueOf(TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE), 400, 450, 500), ph5.c0.i("300", "200", "250", "300", "350", "450", "500"));
        return aVar;
    }
}
