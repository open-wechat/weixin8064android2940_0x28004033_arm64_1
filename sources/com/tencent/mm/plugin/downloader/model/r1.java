package com.tencent.mm.plugin.downloader.model;

/* loaded from: classes9.dex */
public class r1 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ os1.a f91770a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f91771b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91772c;

    public r1(os1.a aVar, boolean z16, hx.z1 z1Var) {
        this.f91770a = aVar;
        this.f91771b = z16;
        this.f91772c = z1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        j1.g(this.f91770a, false, this.f91771b, false, this.f91772c);
    }
}
