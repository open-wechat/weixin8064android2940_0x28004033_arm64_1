package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.vfs.r6;
import java.util.Comparator;

/* loaded from: classes8.dex */
public final class a0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f139219d = new a0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return (int) (((r6) obj).y() - ((r6) obj2).y());
    }
}
