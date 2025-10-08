package com.tencent.mm.feature.performance;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes8.dex */
public final /* synthetic */ class c2$$j implements di5.l {
    @Override // di5.l
    public final Object invoke(Object obj) {
        String str = (String) obj;
        if (nl.o.a()) {
            if (System.currentTimeMillis() % ((long) 10) == 0) {
                zn.a.a(CodecError.CONFIG_SURFACE_NULL, "MediaStore", new Throwable(), null, "pathToUriMiss", str);
            }
        }
        return null;
    }
}
