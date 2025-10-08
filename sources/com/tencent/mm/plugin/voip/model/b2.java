package com.tencent.mm.plugin.voip.model;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class b2 {

    /* renamed from: l, reason: collision with root package name */
    public static b2 f166271l;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f166277f;

    /* renamed from: i, reason: collision with root package name */
    public int f166280i;

    /* renamed from: j, reason: collision with root package name */
    public int f166281j;

    /* renamed from: a, reason: collision with root package name */
    public int f166272a = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f166274c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f166275d = false;

    /* renamed from: e, reason: collision with root package name */
    public long f166276e = -1;

    /* renamed from: g, reason: collision with root package name */
    public boolean f166278g = false;

    /* renamed from: h, reason: collision with root package name */
    public int f166279h = 0;

    /* renamed from: k, reason: collision with root package name */
    public final e4 f166282k = new e4(Looper.getMainLooper(), (d4) new x1(this), true);

    /* renamed from: b, reason: collision with root package name */
    public final v2protocal f166273b = new v2protocal(new q3(Looper.getMainLooper()));

    public static b2 a() {
        if (f166271l == null) {
            f166271l = new b2();
        }
        return f166271l;
    }

    public void b(a2 a2Var) {
        this.f166277f = new WeakReference(a2Var);
    }

    public void c(boolean z16) {
        a2 a2Var;
        if (z16) {
            v2protocal.f166774k2++;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipNetStatusChecker", "my network bad", null);
        } else {
            v2protocal.f166775l2++;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipNetStatusChecker", "otherside network bad", null);
        }
        this.f166279h = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f166274c) {
            return;
        }
        long j16 = this.f166276e;
        if (j16 == -1 || jCurrentTimeMillis - j16 >= 5000) {
            this.f166274c = true;
            this.f166276e = jCurrentTimeMillis;
            WeakReference weakReference = this.f166277f;
            if (weakReference == null || (a2Var = (a2) weakReference.get()) == null) {
                return;
            }
            a2Var.h(z16);
        }
    }

    public void d() {
        this.f166276e = -1L;
        this.f166278g = true;
        this.f166281j = 0;
        this.f166280i = 0;
        this.f166272a = 0;
        x3.i(new y1(this), 3000L);
    }

    public void e() {
        this.f166276e = -1L;
        this.f166274c = false;
        this.f166275d = false;
        this.f166278g = false;
        this.f166281j = 0;
        this.f166280i = 0;
        x3.h(new z1(this));
    }
}
