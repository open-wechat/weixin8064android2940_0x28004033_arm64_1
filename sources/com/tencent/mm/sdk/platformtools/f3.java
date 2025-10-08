package com.tencent.mm.sdk.platformtools;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class f3 {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f182063a = new HashSet();

    public static boolean a(String str) {
        Set set = f182063a;
        if (((HashSet) set).contains(str)) {
            return false;
        }
        return ((HashSet) set).add(str);
    }

    public static void b(String str) {
        ((HashSet) f182063a).remove(str);
    }
}
