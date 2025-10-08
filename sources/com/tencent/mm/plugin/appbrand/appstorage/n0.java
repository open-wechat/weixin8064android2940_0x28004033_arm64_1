package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import java.util.Comparator;

/* loaded from: classes8.dex */
public final class n0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f71877d = new n0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return (int) (((r6) obj).y() - ((r6) obj2).y());
    }
}
