package com.tencent.mm.plugin.lite;

import com.tencent.mm.plugin.lite.logic.z0;

/* loaded from: classes9.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f134959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f134960e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f134961f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f134962g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f134963h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f134964i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f134965m;

    public e0(w wVar, String str, int i16, int i17, String str2, String str3, boolean z16, int i18) {
        this.f134959d = str;
        this.f134960e = i16;
        this.f134961f = i17;
        this.f134962g = str2;
        this.f134963h = str3;
        this.f134964i = z16;
        this.f134965m = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        z0.r().O(this.f134959d, this.f134960e, this.f134961f, this.f134962g, this.f134963h, this.f134964i, this.f134965m);
    }
}
