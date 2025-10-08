package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.HashSet;
import wq4.lk2;

/* loaded from: classes2.dex */
public final class ba {

    /* renamed from: a, reason: collision with root package name */
    public static final ba f99619a = new ba();

    /* renamed from: b, reason: collision with root package name */
    public static HashSet f99620b;

    public final boolean a(ra raVar) {
        lk2 lk2Var;
        HashSet hashSet = f99620b;
        if (hashSet == null || hashSet.isEmpty()) {
            return false;
        }
        long j16 = (raVar == null || (lk2Var = raVar.field_ctrInfo) == null) ? 0L : lk2Var.C;
        HashSet hashSet2 = f99620b;
        return hashSet2 != null && hashSet2.contains(Long.valueOf(j16));
    }
}
