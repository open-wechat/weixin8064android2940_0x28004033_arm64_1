package com.tencent.mm.plugin.wear.model;

/* loaded from: classes10.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public String f171373a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f171374b = 0;

    /* renamed from: c, reason: collision with root package name */
    public String f171375c = "";

    /* renamed from: d, reason: collision with root package name */
    public int f171376d = 0;

    /* renamed from: e, reason: collision with root package name */
    public z f171377e;

    public Object clone() {
        a0 a0Var = new a0();
        a0Var.f171374b = this.f171374b;
        a0Var.f171373a = this.f171373a;
        a0Var.f171375c = this.f171375c;
        a0Var.f171376d = this.f171376d;
        a0Var.f171377e = this.f171377e;
        return a0Var;
    }

    public String toString() {
        return "WearNotification [talker=" + this.f171373a + ", id=" + this.f171374b + ", md5=" + this.f171375c + ", ignoreInWatch=" + this.f171376d + ", status=" + this.f171377e + "]";
    }
}
