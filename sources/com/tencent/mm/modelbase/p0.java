package com.tencent.mm.modelbase;

import wq4.b4;

/* loaded from: classes7.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final b4 f66635a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f66636b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f66637c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f66638d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f66639e;

    /* renamed from: f, reason: collision with root package name */
    public final long f66640f;

    /* renamed from: g, reason: collision with root package name */
    public Object f66641g;

    /* renamed from: h, reason: collision with root package name */
    public int f66642h;

    public p0(b4 b4Var, boolean z16, boolean z17, boolean z18) {
        this.f66636b = false;
        this.f66637c = false;
        this.f66638d = false;
        this.f66639e = false;
        this.f66640f = 0L;
        this.f66635a = b4Var;
        this.f66636b = z16;
        this.f66637c = z17;
        this.f66638d = z18;
    }

    public String toString() {
        return String.format("AddMsgInfo(%d), get[%b], fault[%b], up[%b] fixTime[%s]", Integer.valueOf(hashCode()), Boolean.valueOf(this.f66636b), Boolean.valueOf(this.f66637c), Boolean.valueOf(this.f66638d), Long.valueOf(this.f66640f));
    }

    public p0(b4 b4Var, boolean z16, boolean z17, boolean z18, long j16) {
        this.f66636b = false;
        this.f66637c = false;
        this.f66638d = false;
        this.f66639e = false;
        this.f66640f = 0L;
        this.f66635a = b4Var;
        this.f66636b = z16;
        this.f66637c = z17;
        this.f66638d = z18;
        this.f66640f = j16;
    }

    public p0(b4 b4Var, Object obj) {
        this.f66636b = false;
        this.f66637c = false;
        this.f66638d = false;
        this.f66639e = false;
        this.f66640f = 0L;
        this.f66635a = b4Var;
        this.f66641g = obj;
    }

    public p0(b4 b4Var, boolean z16, Object obj) {
        this.f66636b = false;
        this.f66637c = false;
        this.f66638d = false;
        this.f66639e = false;
        this.f66640f = 0L;
        this.f66635a = b4Var;
        this.f66641g = obj;
    }

    public p0(b4 b4Var, boolean z16, long j16) {
        this.f66636b = false;
        this.f66637c = false;
        this.f66638d = false;
        this.f66639e = false;
        this.f66640f = 0L;
        this.f66635a = b4Var;
        this.f66639e = z16;
        this.f66640f = j16;
    }
}
