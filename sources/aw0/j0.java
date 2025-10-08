package aw0;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;

/* loaded from: classes7.dex */
public class j0 {

    /* renamed from: l, reason: collision with root package name */
    public static final long f9786l = ho.c.k();

    /* renamed from: a, reason: collision with root package name */
    public Context f9787a = null;

    /* renamed from: b, reason: collision with root package name */
    public i0 f9788b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f9789c = null;

    /* renamed from: d, reason: collision with root package name */
    public int f9790d = 0;

    /* renamed from: e, reason: collision with root package name */
    public Intent f9791e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f9792f = null;

    /* renamed from: g, reason: collision with root package name */
    public String f9793g = null;

    /* renamed from: h, reason: collision with root package name */
    public String f9794h = null;

    /* renamed from: i, reason: collision with root package name */
    public String f9795i = null;

    /* renamed from: j, reason: collision with root package name */
    public String f9796j = null;

    /* renamed from: k, reason: collision with root package name */
    public final AsyncTask f9797k = new h0(this);

    public void a(Context context, Intent intent, String str, boolean z16, i0 i0Var) {
        this.f9787a = context;
        this.f9791e = intent;
        rj.l lVar = u2.f10015c;
        this.f9792f = a3.a(str);
        this.f9793g = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, this.f9792f, true);
        this.f9794h = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, this.f9792f, true);
        if (z16) {
            this.f9795i = this.f9792f + oa.b.ORIGIN;
            this.f9796j = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378990r, this.f9795i, true);
        }
        this.f9788b = i0Var;
        this.f9797k.execute(new String[0]);
    }
}
