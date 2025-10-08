package com.tencent.liteapp.ui;

/* loaded from: classes12.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27679d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27680e;

    public g1(WxaLiteAppUI wxaLiteAppUI, int i16) {
        this.f27680e = wxaLiteAppUI;
        this.f27679d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f27680e.S6(this.f27679d);
    }
}
