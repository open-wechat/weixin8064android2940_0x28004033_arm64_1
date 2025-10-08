package com.tencent.mm.ui.chatting.gallery;

import java.util.HashMap;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f189055a = new k();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f189056b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f189057c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static Long f189058d;

    public final t64.k a(long j16) {
        return (t64.k) f189056b.get(Long.valueOf(j16));
    }

    public final boolean b(long j16) {
        Boolean bool = (Boolean) f189057c.get(Long.valueOf(j16));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final t64.k c(long j16) {
        return (t64.k) f189056b.remove(Long.valueOf(j16));
    }
}
