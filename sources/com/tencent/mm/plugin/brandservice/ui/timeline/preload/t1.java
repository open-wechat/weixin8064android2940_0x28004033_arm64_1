package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

/* loaded from: classes6.dex */
public abstract class t1 {
    public static final String a(int i16, String uid) {
        kotlin.jvm.internal.o.g(uid, "uid");
        String str = uk1.l.i() + i16 + '_' + uid + ".html";
        oh5.g gVar = v1.f89085a;
        return str;
    }

    public static final String b(int i16, String uid, String file) {
        kotlin.jvm.internal.o.g(uid, "uid");
        kotlin.jvm.internal.o.g(file, "file");
        String str = uk1.l.i() + i16 + '_' + uid + '/' + file;
        oh5.g gVar = v1.f89085a;
        return str;
    }
}
