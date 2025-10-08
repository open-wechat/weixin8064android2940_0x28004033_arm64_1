package com.google.protobuf;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mapsdk.internal.rv;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes14.dex */
public abstract class w6 {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f27264a = Charset.forName(rv.f32703b);

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f27265b = Charset.forName(KindaConfigCacheStg.SAVE_CHARSET);

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f27266c;

    static {
        byte[] bArr = new byte[0];
        f27266c = bArr;
        ByteBuffer.wrap(bArr);
        d0.i(bArr, 0, 0, false);
    }

    public static int a(boolean z16) {
        return z16 ? 1231 : 1237;
    }

    public static int b(long j16) {
        return (int) (j16 ^ (j16 >>> 32));
    }

    public static Object c(Object obj, Object obj2) {
        return ((o8) obj).toBuilder().mergeFrom((o8) obj2).buildPartial();
    }
}
