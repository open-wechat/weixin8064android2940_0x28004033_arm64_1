package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.List;

/* loaded from: classes2.dex */
public final class b1 {

    /* renamed from: e, reason: collision with root package name */
    public static final a1 f102094e = new a1(null);

    /* renamed from: a, reason: collision with root package name */
    public final int f102095a;

    /* renamed from: b, reason: collision with root package name */
    public final List f102096b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f102097c;

    /* renamed from: d, reason: collision with root package name */
    public Object f102098d;

    public b1(int i16, List list, boolean z16, Object obj) {
        this.f102095a = i16;
        this.f102096b = list;
        this.f102097c = z16;
        this.f102098d = obj;
    }

    public /* synthetic */ b1(int i16, List list, boolean z16, Object obj, int i17, kotlin.jvm.internal.i iVar) {
        this(i16, list, (i17 & 4) != 0 ? true : z16, (i17 & 8) != 0 ? null : obj);
    }
}
