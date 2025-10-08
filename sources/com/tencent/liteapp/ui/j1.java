package com.tencent.liteapp.ui;

/* loaded from: classes12.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27711e;

    public j1(WxaLiteAppUI wxaLiteAppUI, boolean z16) {
        this.f27711e = wxaLiteAppUI;
        this.f27710d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f27711e.f27556h.d(Boolean.valueOf(this.f27710d).booleanValue(), true);
    }
}
