package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f178197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f178198e;

    public e(i iVar, int i16) {
        this.f178198e = iVar;
        this.f178197d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f178198e.g(null, 0, this.f178197d);
    }
}
