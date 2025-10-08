package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f50861d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f50862e;

    public i2(j2 j2Var, String str) {
        this.f50862e = j2Var;
        this.f50861d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f50862e.f50871d.onAppBackground(this.f50861d);
    }
}
