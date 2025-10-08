package com.tencent.mm.sdk.platformtools;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes6.dex */
public final class q8 {

    /* renamed from: a, reason: collision with root package name */
    public static final q8 f182454a = new q8();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f182455b = oh5.h.b(oh5.i.f319903d, p8.f182433d);

    /* renamed from: c, reason: collision with root package name */
    public static di5.l f182456c;

    public final void a(Uri uri, String path) {
        kotlin.jvm.internal.o.g(uri, "uri");
        kotlin.jvm.internal.o.g(path, "path");
        if (path.length() > 0) {
            oh5.g gVar = f182455b;
            synchronized (((Map) gVar.getValue())) {
                Map map = (Map) gVar.getValue();
                String strO = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(path)).o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                String string = uri.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                map.put(strO, string);
            }
        }
    }

    public final void b(di5.l lVar) {
        f182456c = lVar;
    }
}
