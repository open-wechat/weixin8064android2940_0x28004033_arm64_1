package com.tencent.mm.app;

/* loaded from: classes10.dex */
public class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f51220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f51221e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f51222f;

    public v2(x2 x2Var, int i16, String str) {
        this.f51220d = x2Var;
        this.f51221e = i16;
        this.f51222f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f51220d.b(this.f51221e, this.f51222f);
    }
}
