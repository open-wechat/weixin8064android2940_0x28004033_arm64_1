package nh;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class v extends com.tencent.matrix.lifecycle.g {

    /* renamed from: d */
    public q0 f311401d;

    /* renamed from: e */
    public q0 f311402e;

    /* renamed from: f */
    public q0 f311403f;

    /* renamed from: g */
    public q0 f311404g;

    /* renamed from: h */
    public q0 f311405h;

    /* renamed from: o */
    public final /* synthetic */ wg.u f311412o;

    /* renamed from: p */
    public final /* synthetic */ boolean f311413p;

    /* renamed from: b */
    public final byte[] f311399b = new byte[0];

    /* renamed from: c */
    public boolean f311400c = false;

    /* renamed from: i */
    public final Runnable f311406i = new w(this);

    /* renamed from: j */
    public final Runnable f311407j = new x(this);

    /* renamed from: k */
    public final Runnable f311408k = new y(this);

    /* renamed from: l */
    public final Runnable f311409l = new z(this);

    /* renamed from: m */
    public final Runnable f311410m = new a0(this);

    /* renamed from: n */
    public final Runnable f311411n = new b0(this);

    public v(wg.u uVar, boolean z16) {
        this.f311412o = uVar;
        this.f311413p = z16;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        this.f311400c = true;
        m2.j("Matrix.battery.LifeCycle", "AppExplicitBg = true", null);
        Map map = yh.a.f436653e;
        synchronized (map) {
            wg.u uVarE = d.e();
            if (uVarE != null) {
                uVarE.f391888h.f423266f.removeCallbacks(yh.a.f436650b);
            }
            ((HashMap) map).clear();
        }
        if (this.f311413p) {
            synchronized (this.f311399b) {
                this.f311412o.f391888h.f423266f.removeCallbacks(this.f311407j);
                this.f311403f = null;
                this.f311412o.f391888h.f423266f.removeCallbacks(this.f311406i);
                this.f311412o.f391888h.f423266f.postDelayed(this.f311408k, 600000L);
                this.f311412o.f391888h.f423266f.postDelayed(this.f311409l, 600000L);
                this.f311412o.f391888h.f423266f.postDelayed(this.f311410m, 30000L);
                q0 q0Var = this.f311401d;
                if (q0Var != null) {
                    q0Var.a();
                    this.f311401d = null;
                }
                ((sg.t) ((oh5.n) sg.t.f355769f).getValue()).c(0);
            }
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        this.f311400c = false;
        m2.j("Matrix.battery.LifeCycle", "AppExplicitBg = false", null);
        synchronized (yh.a.f436653e) {
            wg.u uVarE = d.e();
            if (uVarE != null) {
                uVarE.f391888h.f423266f.postDelayed(yh.a.f436650b, 5000L);
            }
        }
        if (this.f311413p) {
            synchronized (this.f311399b) {
                sg.t.f355768e = true;
                this.f311412o.f391888h.f423266f.removeCallbacks(this.f311410m);
                this.f311412o.f391888h.f423266f.removeCallbacks(this.f311411n);
                this.f311412o.f391888h.f423266f.removeCallbacks(this.f311409l);
                this.f311404g = null;
                this.f311412o.f391888h.f423266f.removeCallbacks(this.f311408k);
                this.f311412o.f391888h.f423266f.postDelayed(this.f311406i, 30000L);
                this.f311412o.f391888h.f423266f.postDelayed(this.f311407j, 30000L);
                q0 q0Var = this.f311402e;
                if (q0Var != null) {
                    q0Var.a();
                    this.f311402e = null;
                }
                ((sg.t) ((oh5.n) sg.t.f355769f).getValue()).a();
            }
        }
        ((rd5.t0) rd5.t0.f344539d).g(new v$$a());
    }
}
