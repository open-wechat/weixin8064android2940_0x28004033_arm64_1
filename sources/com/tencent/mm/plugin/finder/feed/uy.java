package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class uy implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gz f105005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f105006e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f105007f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l75.a f105008g;

    public uy(gz gzVar, boolean z16, boolean z17, l75.a aVar) {
        this.f105005d = gzVar;
        this.f105006e = z16;
        this.f105007f = z17;
        this.f105008g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gz gzVar = this.f105005d;
        gzVar.g().M(this.f105006e, this.f105007f, this.f105008g);
        gzVar.getClass();
    }
}
