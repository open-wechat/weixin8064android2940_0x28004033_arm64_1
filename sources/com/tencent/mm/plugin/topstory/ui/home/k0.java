package com.tencent.mm.plugin.topstory.ui.home;

/* loaded from: classes9.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f165043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f165044e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f165045f;

    public k0(l0 l0Var, String str, long j16) {
        this.f165045f = l0Var;
        this.f165043d = str;
        this.f165044e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f165045f.f165051a.g(this.f165043d, this.f165044e);
    }
}
