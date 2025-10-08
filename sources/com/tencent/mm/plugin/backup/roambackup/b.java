package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f87146a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f87147b = new HashMap();

    public final synchronized oh5.l a(long j16) {
        return (oh5.l) f87147b.get(Long.valueOf(j16));
    }

    public final synchronized oh5.l b(long j16) {
        oh5.l lVar;
        lVar = (oh5.l) f87147b.remove(Long.valueOf(j16));
        StringBuilder sb6 = new StringBuilder("remove extState=");
        sb6.append(lVar != null ? (a) lVar.f319907d : null);
        sb6.append(" for pkgId=");
        sb6.append(j16);
        m2.j("ExtStateManager", sb6.toString(), null);
        return lVar;
    }

    public final synchronized void c(long j16, a state, Object obj) {
        kotlin.jvm.internal.o.g(state, "state");
        m2.j("ExtStateManager", "set ExtState=" + state + " for pkgId=" + j16, null);
        f87147b.put(Long.valueOf(j16), new oh5.l(state, obj));
    }
}
