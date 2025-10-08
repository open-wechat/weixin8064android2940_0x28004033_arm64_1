package com.tencent.mm.plugin.finder.storage;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a10 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a10 f118936d = new a10();

    public a10() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(-1, "friend_n_r_p_o_interval", null);
        aVar.a("friend_no_reddot_prefetch_outter_interval", new ArrayList(ph5.c0.i(-1, 0, 10000, 10000, 30000, Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL))), ph5.c0.i("\u9ed8\u8ba4", "0s", "10s", "20s", "30s", "1min"));
        return aVar;
    }
}
