package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

/* loaded from: classes.dex */
public class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f89054d;

    public r1(String str) {
        this.f89054d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f89054d, 0).show();
    }
}
