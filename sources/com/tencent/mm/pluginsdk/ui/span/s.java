package com.tencent.mm.pluginsdk.ui.span;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes2.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final Object f180813a;

    /* renamed from: b, reason: collision with root package name */
    public final int f180814b;

    /* renamed from: c, reason: collision with root package name */
    public final int f180815c;

    /* renamed from: d, reason: collision with root package name */
    public int f180816d = a3.f181960a.getResources().getColor(R.color.f35365a5);

    /* renamed from: e, reason: collision with root package name */
    public int f180817e = a3.f181960a.getResources().getColor(R.color.Link_Alpha_0_6);

    /* renamed from: f, reason: collision with root package name */
    public r f180818f;

    public s(Object obj, int i16, int i17) {
        this.f180813a = obj;
        this.f180814b = i16;
        this.f180815c = i17;
    }

    public final int a() {
        return this.f180817e;
    }

    public final r b() {
        return this.f180818f;
    }

    public final int c() {
        return this.f180816d;
    }

    public final int d() {
        return this.f180815c;
    }

    public final int e() {
        return this.f180814b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.o.b(this.f180813a, sVar.f180813a) && this.f180814b == sVar.f180814b && this.f180815c == sVar.f180815c;
    }

    public final void f(int i16) {
        this.f180817e = i16;
    }

    public final void g(r rVar) {
        this.f180818f = rVar;
    }

    public final void h(int i16) {
        this.f180816d = i16;
    }

    public int hashCode() {
        Object obj = this.f180813a;
        return ((((obj == null ? 0 : obj.hashCode()) * 31) + Integer.hashCode(this.f180814b)) * 31) + Integer.hashCode(this.f180815c);
    }

    public String toString() {
        return "LinkSpanObj(content=" + this.f180813a + ", start=" + this.f180814b + ", end=" + this.f180815c + ')';
    }
}
