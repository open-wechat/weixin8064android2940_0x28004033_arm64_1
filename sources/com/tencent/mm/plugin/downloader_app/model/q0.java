package com.tencent.mm.plugin.downloader_app.model;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class q0 extends vu2.d {

    /* renamed from: c */
    public int f91942c;

    /* renamed from: d */
    public int f91943d;

    /* renamed from: e */
    public boolean f91944e;

    /* renamed from: g */
    public String f91946g;

    /* renamed from: h */
    public String f91947h;

    /* renamed from: i */
    public String f91948i;

    /* renamed from: j */
    public String f91949j;

    /* renamed from: k */
    public String f91950k;

    /* renamed from: m */
    public ks1.c f91952m;

    /* renamed from: n */
    public js1.g f91953n;

    /* renamed from: o */
    public ks1.b f91954o;

    /* renamed from: p */
    public int f91955p;

    /* renamed from: q */
    public int f91956q;

    /* renamed from: a */
    public boolean f91940a = false;

    /* renamed from: b */
    public boolean f91941b = false;

    /* renamed from: f */
    public String f91945f = "";

    /* renamed from: l */
    public int f91951l = 0;

    public q0(int i16) {
        this.f91942c = i16;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        if (x8.K0(q0Var.f91945f) || x8.K0(this.f91945f)) {
            return false;
        }
        return q0Var.f91945f.equals(this.f91945f);
    }

    public q0() {
    }
}
