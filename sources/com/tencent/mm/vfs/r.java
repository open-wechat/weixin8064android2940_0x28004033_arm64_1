package com.tencent.mm.vfs;

import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final List f199834a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f199835b;

    public r(List accountPaths, Map mainMountPoints, String myAccount, String myAccountSalt) {
        kotlin.jvm.internal.o.g(accountPaths, "accountPaths");
        kotlin.jvm.internal.o.g(mainMountPoints, "mainMountPoints");
        kotlin.jvm.internal.o.g(myAccount, "myAccount");
        kotlin.jvm.internal.o.g(myAccountSalt, "myAccountSalt");
        this.f199834a = accountPaths;
        this.f199835b = mainMountPoints;
    }
}
