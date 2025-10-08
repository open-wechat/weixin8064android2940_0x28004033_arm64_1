package com.tencent.mm.plugin.webview.webcompt;

import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f177645a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f177646b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f177647c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f177648d;

    public k(int i16, boolean z16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 2) != 0 ? false : z16;
        z17 = (i17 & 4) != 0 ? false : z17;
        this.f177645a = i16;
        this.f177646b = z16;
        this.f177647c = z17;
        this.f177648d = new LinkedList();
    }

    public String toString() {
        return wk5.b0.b("[worker #" + this.f177645a + "]\n                preload: " + this.f177646b + "\n                recycled: " + this.f177647c + "\n\n                " + ph5.n0.e0(this.f177648d, "\n\n", null, null, 0, null, null, 62, null) + "\n                ");
    }
}
