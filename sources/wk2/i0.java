package wk2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes3.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final uk2.h1 f392912a;

    /* renamed from: b, reason: collision with root package name */
    public final View f392913b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f392914c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f392915d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f392916e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f392917f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f392918g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f392919h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f392920i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f392921j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f392922k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f392923l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f392924m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f392925n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f392926o;

    public i0(uk2.h1 internal, View root) {
        kotlin.jvm.internal.o.g(internal, "internal");
        kotlin.jvm.internal.o.g(root, "root");
        this.f392912a = internal;
        this.f392913b = root;
        this.f392914c = oh5.h.a(new t(this));
        this.f392915d = oh5.h.a(new g0(this));
        this.f392916e = oh5.h.a(new q(this));
        this.f392917f = oh5.h.a(new u(this));
        this.f392918g = oh5.h.a(new r(this));
        this.f392919h = oh5.h.a(new s(this));
        this.f392920i = oh5.h.a(new d0(this));
        this.f392921j = oh5.h.a(new h0(this));
        this.f392922k = oh5.h.a(new e0(this));
        this.f392923l = oh5.h.a(new f0(this));
        oh5.h.a(new c0(this));
        this.f392924m = oh5.h.a(new v(this));
        this.f392925n = oh5.h.a(new w(this));
        this.f392926o = oh5.h.a(new x(this));
    }

    public static final void a(i0 i0Var, int i16) throws JSONException {
        i0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.f434010o, jSONObject.toString(), null, 4, null);
    }

    public final View b() {
        return (View) ((oh5.n) this.f392918g).getValue();
    }

    public final ViewGroup c() {
        return (ViewGroup) ((oh5.n) this.f392914c).getValue();
    }

    public final TextView d() {
        return (TextView) ((oh5.n) this.f392917f).getValue();
    }

    public final ViewGroup e() {
        return (ViewGroup) ((oh5.n) this.f392915d).getValue();
    }

    public final TextView f() {
        return (TextView) ((oh5.n) this.f392924m).getValue();
    }
}
