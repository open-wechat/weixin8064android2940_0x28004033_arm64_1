package pl5;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes14.dex */
public final class p0 {
    public final int A;
    public int B;

    /* renamed from: a, reason: collision with root package name */
    public final z f328535a;

    /* renamed from: b, reason: collision with root package name */
    public final Proxy f328536b;

    /* renamed from: c, reason: collision with root package name */
    public List f328537c;

    /* renamed from: d, reason: collision with root package name */
    public final List f328538d;

    /* renamed from: e, reason: collision with root package name */
    public final List f328539e;

    /* renamed from: f, reason: collision with root package name */
    public final List f328540f;

    /* renamed from: g, reason: collision with root package name */
    public e0 f328541g;

    /* renamed from: h, reason: collision with root package name */
    public final ProxySelector f328542h;

    /* renamed from: i, reason: collision with root package name */
    public final y f328543i;

    /* renamed from: j, reason: collision with root package name */
    public j f328544j;

    /* renamed from: k, reason: collision with root package name */
    public rl5.m f328545k;

    /* renamed from: l, reason: collision with root package name */
    public final SocketFactory f328546l;

    /* renamed from: m, reason: collision with root package name */
    public final SSLSocketFactory f328547m;

    /* renamed from: n, reason: collision with root package name */
    public final zl5.c f328548n;

    /* renamed from: o, reason: collision with root package name */
    public final HostnameVerifier f328549o;

    /* renamed from: p, reason: collision with root package name */
    public final p f328550p;

    /* renamed from: q, reason: collision with root package name */
    public final c f328551q;

    /* renamed from: r, reason: collision with root package name */
    public final c f328552r;

    /* renamed from: s, reason: collision with root package name */
    public final t f328553s;

    /* renamed from: t, reason: collision with root package name */
    public final b0 f328554t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f328555u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f328556v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f328557w;

    /* renamed from: x, reason: collision with root package name */
    public final int f328558x;

    /* renamed from: y, reason: collision with root package name */
    public final int f328559y;

    /* renamed from: z, reason: collision with root package name */
    public final int f328560z;

    public p0() {
        this.f328539e = new ArrayList();
        this.f328540f = new ArrayList();
        this.f328535a = new z();
        this.f328537c = q0.I;
        this.f328538d = q0.f328561J;
        this.f328541g = new d0(f0.f328467a);
        ProxySelector proxySelector = ProxySelector.getDefault();
        this.f328542h = proxySelector;
        if (proxySelector == null) {
            this.f328542h = new yl5.a();
        }
        this.f328543i = y.f328661a;
        this.f328546l = SocketFactory.getDefault();
        this.f328549o = zl5.d.f446263a;
        this.f328550p = p.f328532c;
        c cVar = c.f328447a;
        this.f328551q = cVar;
        this.f328552r = cVar;
        this.f328553s = new t();
        this.f328554t = b0.f328443a;
        this.f328555u = true;
        this.f328556v = true;
        this.f328557w = true;
        this.f328558x = 0;
        this.f328559y = 10000;
        this.f328560z = 10000;
        this.A = 10000;
        this.B = 0;
    }

    public p0(q0 q0Var) {
        ArrayList arrayList = new ArrayList();
        this.f328539e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f328540f = arrayList2;
        this.f328535a = q0Var.f328562d;
        this.f328536b = q0Var.f328563e;
        this.f328537c = q0Var.f328564f;
        this.f328538d = q0Var.f328565g;
        arrayList.addAll(q0Var.f328566h);
        arrayList2.addAll(q0Var.f328567i);
        this.f328541g = q0Var.f328568m;
        this.f328542h = q0Var.f328569n;
        this.f328543i = q0Var.f328570o;
        this.f328545k = q0Var.f328572q;
        this.f328544j = q0Var.f328571p;
        this.f328546l = q0Var.f328573r;
        this.f328547m = q0Var.f328574s;
        this.f328548n = q0Var.f328575t;
        this.f328549o = q0Var.f328576u;
        this.f328550p = q0Var.f328577v;
        this.f328551q = q0Var.f328578w;
        this.f328552r = q0Var.f328579x;
        this.f328553s = q0Var.f328580y;
        this.f328554t = q0Var.f328581z;
        this.f328555u = q0Var.A;
        this.f328556v = q0Var.B;
        this.f328557w = q0Var.C;
        this.f328558x = q0Var.D;
        this.f328559y = q0Var.E;
        this.f328560z = q0Var.F;
        this.A = q0Var.G;
        this.B = q0Var.H;
    }
}
