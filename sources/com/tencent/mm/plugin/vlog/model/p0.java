package com.tencent.mm.plugin.vlog.model;

import java.util.List;

/* loaded from: classes13.dex */
public abstract class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f165636a;

    /* renamed from: b, reason: collision with root package name */
    public final long f165637b;

    /* renamed from: c, reason: collision with root package name */
    public final String f165638c;

    public p0(x0 scaleType, a0 filter, e1 transition, long j16, long j17, long j18, String path, List list, List list2, int i16, kotlin.jvm.internal.i iVar) {
        scaleType = (i16 & 1) != 0 ? x0.f165710e : scaleType;
        filter = (i16 & 2) != 0 ? a0.f165471d : filter;
        transition = (i16 & 4) != 0 ? e1.f165516d : transition;
        path = (i16 & 64) != 0 ? "" : path;
        kotlin.jvm.internal.o.g(scaleType, "scaleType");
        kotlin.jvm.internal.o.g(filter, "filter");
        kotlin.jvm.internal.o.g(transition, "transition");
        kotlin.jvm.internal.o.g(path, "path");
        this.f165636a = j16;
        this.f165637b = j17;
        this.f165638c = path;
    }
}
