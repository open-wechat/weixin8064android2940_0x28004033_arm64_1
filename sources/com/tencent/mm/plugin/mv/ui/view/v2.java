package com.tencent.mm.plugin.mv.ui.view;

/* loaded from: classes3.dex */
public final class v2 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final long f143149d;

    /* renamed from: e, reason: collision with root package name */
    public final String f143150e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f143151f;

    public v2(long j16, String text, boolean z16) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f143149d = j16;
        this.f143150e = text;
        this.f143151f = z16;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        v2 entry = (v2) obj;
        kotlin.jvm.internal.o.g(entry, "entry");
        return (int) (this.f143149d - entry.f143149d);
    }
}
