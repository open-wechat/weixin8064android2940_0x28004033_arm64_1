package com.tencent.mm.wallet_core.model;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f200489d;

    /* renamed from: e */
    public final /* synthetic */ boolean f200490e;

    /* renamed from: f */
    public final /* synthetic */ e f200491f;

    public a(e eVar, d dVar, boolean z16) {
        this.f200491f = eVar;
        this.f200489d = dVar;
        this.f200490e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f200491f.e(this.f200489d, this.f200490e);
    }
}
