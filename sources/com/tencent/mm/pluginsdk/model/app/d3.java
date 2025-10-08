package com.tencent.mm.pluginsdk.model.app;

/* loaded from: classes9.dex */
public class d3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f178634a;

    /* renamed from: b, reason: collision with root package name */
    public final int f178635b;

    public d3(String str, int i16) {
        this.f178634a = str;
        this.f178635b = i16;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof d3)) {
            return false;
        }
        d3 d3Var = (d3) obj;
        return d3Var.f178634a.equals(this.f178634a) && d3Var.f178635b == this.f178635b;
    }

    public String toString() {
        return this.f178634a + this.f178635b;
    }
}
