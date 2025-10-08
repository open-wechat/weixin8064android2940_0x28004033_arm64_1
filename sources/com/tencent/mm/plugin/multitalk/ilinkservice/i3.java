package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class i3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f140808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f140809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i4 f140810f;

    public i3(i4 i4Var, String str, String str2) {
        this.f140810f = i4Var;
        this.f140808d = str;
        this.f140809e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4.j(this.f140810f, new b3(this));
    }
}
