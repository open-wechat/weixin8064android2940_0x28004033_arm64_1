package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes6.dex */
public class cd implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc f75673d;

    public cd(wc wcVar) {
        this.f75673d = wcVar;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (r11.b.DESTROYED == bVar) {
            ((wc$$a) this.f75673d.f78799h).dead();
        }
    }
}
