package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes10.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f93528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f93529e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f93530f;

    public v(d0 d0Var, String str, boolean z16) {
        this.f93530f = d0Var;
        this.f93528d = str;
        this.f93529e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0 d0Var = this.f93530f;
        if (d0Var.f93320a != null) {
            yv1.u.f439979d.c(this.f93528d, this.f93529e);
            return;
        }
        d0Var.f93320a = new yv1.r();
        yv1.r rVar = d0Var.f93320a;
        rVar.f439963d = new u(this, 0);
        rVar.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    public String toString() {
        return super.toString() + "|ranging";
    }
}
