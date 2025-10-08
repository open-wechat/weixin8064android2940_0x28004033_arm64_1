package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import wq4.al2;

/* loaded from: classes2.dex */
public final class z9 {

    /* renamed from: g */
    public static final y9 f102640g = new y9(null);

    /* renamed from: h */
    public static final ConcurrentHashMap f102641h = new ConcurrentHashMap();

    /* renamed from: i */
    public static final oh5.g f102642i = oh5.h.a(v9.f102537d);

    /* renamed from: j */
    public static final oh5.g f102643j = oh5.h.a(w9.f102563d);

    /* renamed from: a */
    public com.tencent.mm.protobuf.g f102644a;

    /* renamed from: b */
    public al2 f102645b;

    /* renamed from: c */
    public s9 f102646c;

    /* renamed from: d */
    public s9 f102647d;

    /* renamed from: e */
    public long f102648e;

    /* renamed from: f */
    public final HashMap f102649f = new HashMap();

    static {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f118981cb).getValue()).p()).intValue() == 1) {
            ProcessDeepBackgroundOwner.INSTANCE.addLifecycleCallback(new u9());
        }
    }

    public final s9 a(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        return (s9) this.f102649f.get(key);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011a A[LOOP:0: B:73:0x005f->B:104:0x011a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00db A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.tencent.mm.plugin.finder.feed.model.s9 r23, android.content.Intent r24) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.z9.b(com.tencent.mm.plugin.finder.feed.model.s9, android.content.Intent):void");
    }
}
