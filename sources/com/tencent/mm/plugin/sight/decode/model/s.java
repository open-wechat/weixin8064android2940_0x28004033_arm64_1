package com.tencent.mm.plugin.sight.decode.model;

import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.UIStatusChangedEvent;
import com.tencent.mm.memory.u;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jz;
import gb0.i1;
import hb0.k0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes4.dex */
public abstract class s {
    public static final Map H;
    public int C;
    public SightPlayController$ChattingUIStatusListener E;
    public volatile k F;
    public volatile l G;

    /* renamed from: b */
    public final int f152694b;

    /* renamed from: h */
    public Bitmap f152700h;

    /* renamed from: i */
    public WeakReference f152701i;

    /* renamed from: k */
    public long f152703k;

    /* renamed from: l */
    public final WeakReference f152704l;

    /* renamed from: m */
    public Animation f152705m;

    /* renamed from: n */
    public volatile n f152706n;

    /* renamed from: o */
    public volatile h f152707o;

    /* renamed from: p */
    public volatile p f152708p;

    /* renamed from: q */
    public volatile i f152709q;

    /* renamed from: r */
    public r f152710r;

    /* renamed from: s */
    public j f152711s;

    /* renamed from: a */
    public int f152693a = 0;

    /* renamed from: c */
    public String f152695c = "";

    /* renamed from: d */
    public String f152696d = "";

    /* renamed from: e */
    public int f152697e = -1;

    /* renamed from: f */
    public final Queue f152698f = new ConcurrentLinkedQueue();

    /* renamed from: g */
    public int f152699g = 41;

    /* renamed from: t */
    public final l f152712t = new b(this);

    /* renamed from: u */
    public boolean f152713u = true;

    /* renamed from: v */
    public boolean f152714v = true;

    /* renamed from: w */
    public boolean f152715w = false;

    /* renamed from: x */
    public boolean f152716x = false;

    /* renamed from: y */
    public boolean f152717y = false;

    /* renamed from: z */
    public boolean f152718z = true;
    public double A = -1.0d;
    public double B = -1.0d;
    public boolean D = false;

    /* renamed from: j */
    public final q3 f152702j = new q3(Looper.getMainLooper());

    static {
        new HashMap();
        H = new ConcurrentHashMap();
    }

    public s(int i16, View view) {
        this.f152694b = 0;
        this.f152694b = i16;
        this.f152704l = new WeakReference(view);
        m2.j("MicroMsg.SightPlayController", "new SightPlayController, drawType %d", Integer.valueOf(i16));
    }

    public static void a(s sVar) {
        WeakReference weakReference = sVar.f152704l;
        if (weakReference == null || !sVar.f152713u || sVar.f152716x) {
            return;
        }
        if (sVar.f152705m == null && weakReference.get() != null) {
            sVar.f152705m = AnimationUtils.loadAnimation(((View) weakReference.get()).getContext(), R.anim.dz);
        }
        if (sVar.f152711s == null) {
            sVar.f152711s = new j(sVar, null);
        }
        sVar.f152702j.post(sVar.f152711s);
    }

    public static boolean b(String str) {
        if (x8.K0(str)) {
            return false;
        }
        Integer num = (Integer) ((ConcurrentHashMap) H).get(str);
        return num == null || 2 != num.intValue();
    }

    public void c() {
        m2.j("MicroMsg.SightPlayController", "#0x%x do clear, remove render job, video id %d, runing %B", Integer.valueOf(hashCode()), Integer.valueOf(this.f152697e), Boolean.valueOf(h()));
        j(true);
        this.f152703k = 0L;
        e(this.f152698f);
        this.f152697e = -1;
        this.f152695c = "";
        this.f152696d = "ERROR#PATH";
        this.A = 0.0d;
        u.f64973d.n(this.f152700h);
        this.f152700h = null;
    }

    public void d(Bitmap bitmap) {
        k0 k0Var = (k0) n0.c(k0.class);
        r rVar = this.f152710r;
        ((i1) k0Var).getClass();
        aw0.m2.Ia(rVar);
        if (this.f152710r == null) {
            this.f152710r = new r(this, null);
        }
        this.f152710r.f152691d = new WeakReference(bitmap);
        k0 k0Var2 = (k0) n0.c(k0.class);
        r rVar2 = this.f152710r;
        ((i1) k0Var2).getClass();
        aw0.m2.Fa(rVar2, 0L);
    }

    public final void e(Queue queue) {
        while (true) {
            Integer num = (Integer) queue.poll();
            if (num == null) {
                return;
            }
            int iIntValue = num.intValue();
            k0 k0Var = (k0) n0.c(k0.class);
            d dVar = new d(this, iIntValue);
            ((i1) k0Var).getClass();
            aw0.m2.Fa(dVar, 0L);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.sight.decode.model.SightPlayController$ChattingUIStatusListener] */
    public IListener f() {
        if (this.E == null) {
            this.E = new IListener<UIStatusChangedEvent>(this) { // from class: com.tencent.mm.plugin.sight.decode.model.SightPlayController$ChattingUIStatusListener

                /* renamed from: d, reason: collision with root package name */
                public int f152665d;

                /* renamed from: e, reason: collision with root package name */
                public int f152666e;

                /* renamed from: f, reason: collision with root package name */
                public int f152667f;

                /* renamed from: g, reason: collision with root package name */
                public final WeakReference f152668g;

                {
                    super(b0.f50648d);
                    this.f152665d = 0;
                    this.f152666e = 0;
                    this.f152667f = 0;
                    this.f152668g = new WeakReference(this);
                    this.__eventId = 2023294236;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    UIStatusChangedEvent uIStatusChangedEvent = (UIStatusChangedEvent) iEvent;
                    WeakReference weakReference = this.f152668g;
                    if (weakReference.get() != null) {
                        ((s) weakReference.get()).hashCode();
                        int i16 = uIStatusChangedEvent.f52246g.f213363a;
                        int i17 = ((s) weakReference.get()).C;
                        jz jzVar = uIStatusChangedEvent.f52246g;
                        int i18 = jzVar.f213364b;
                        boolean z16 = ((s) weakReference.get()).D;
                        int i19 = jzVar.f213363a;
                        if (i19 == 0) {
                            this.f152665d = jzVar.f213366d;
                            this.f152666e = jzVar.f213364b;
                            this.f152667f = jzVar.f213365c;
                            if (d() && !((s) weakReference.get()).D) {
                                ((s) weakReference.get()).i();
                            }
                        } else if (i19 == 1) {
                            ((s) weakReference.get()).j(false);
                        } else if (i19 == 3) {
                            ((s) weakReference.get()).c();
                        } else if (i19 == 5) {
                            this.f152665d = jzVar.f213366d;
                            this.f152666e = jzVar.f213364b;
                            this.f152667f = jzVar.f213365c;
                            if (!d() || ((s) weakReference.get()).D) {
                                ((s) weakReference.get()).c();
                            } else {
                                if (!"ERROR#PATH".equals(((s) weakReference.get()).f152696d) && !((s) weakReference.get()).f152695c.equals(((s) weakReference.get()).f152696d)) {
                                    String str = ((s) weakReference.get()).f152695c;
                                    String str2 = ((s) weakReference.get()).f152696d;
                                    String str3 = ((s) weakReference.get()).f152696d == null ? "" : ((s) weakReference.get()).f152696d;
                                    ((s) weakReference.get()).c();
                                    ((s) weakReference.get()).f152695c = str3;
                                    ((s) weakReference.get()).f152696d = "ERROR#PATH";
                                }
                                ((s) weakReference.get()).i();
                            }
                        } else if (i19 == 6) {
                            ((s) weakReference.get()).D = true;
                            ((s) weakReference.get()).j(false);
                        } else if (i19 == 7 && ((s) weakReference.get()).D) {
                            ((s) weakReference.get()).D = false;
                            this.f152665d = jzVar.f213366d;
                            this.f152666e = jzVar.f213364b;
                            this.f152667f = jzVar.f213365c;
                            if (d()) {
                                ((s) weakReference.get()).i();
                            }
                        }
                    }
                    return false;
                }

                public boolean d() {
                    int i16;
                    WeakReference weakReference = this.f152668g;
                    return weakReference.get() != null && (i16 = ((s) weakReference.get()).C + this.f152665d) >= this.f152666e && i16 <= this.f152667f;
                }
            };
        }
        return this.E;
    }

    public final boolean g() {
        if (!this.f152717y && this.f152693a >= 3) {
            this.f152693a = 0;
        }
        return false;
    }

    public boolean h() {
        return 1 == this.f152694b ? (this.f152707o == null || this.f152707o.f152675d) ? false : true : (this.f152709q == null || this.f152709q.f152678d || this.f152707o == null || this.f152707o.f152675d) ? false : true;
    }

    public void i() {
        m2.j("MicroMsg.SightPlayController", "#0x%x restart, canPlay %B, videoPath %s, videoId %d", Integer.valueOf(hashCode()), Boolean.valueOf(this.f152714v), this.f152695c, Integer.valueOf(this.f152697e));
        if (!this.f152714v) {
            c();
            return;
        }
        if (h()) {
            m2.s("MicroMsg.SightPlayController", "#0x%x is runing, do nothing when restart request asked, videoPath %s", Integer.valueOf(hashCode()), this.f152695c);
            return;
        }
        j(this.f152697e < 0);
        this.f152703k = 0L;
        g();
        if (this.f152697e < 0) {
            m2.s("MicroMsg.SightPlayController", "#0x%x restart match error video id, try reopen video, videoPath %s", Integer.valueOf(hashCode()), this.f152695c);
            if (x8.K0(this.f152695c)) {
                return;
            }
            if (!b(this.f152695c)) {
                m2.s("MicroMsg.SightPlayController", "Check Sight Fail!!! return", null);
                c();
                return;
            }
            this.f152706n = new n(this, null);
            k0 k0Var = (k0) n0.c(k0.class);
            n nVar = this.f152706n;
            ((i1) k0Var).getClass();
            aw0.m2.Fa(nVar, 0L);
            return;
        }
        if (1 == this.f152694b) {
            this.f152707o = new h(this, null);
            this.f152709q = null;
            k0 k0Var2 = (k0) n0.c(k0.class);
            h hVar = this.f152707o;
            ((i1) k0Var2).getClass();
            aw0.m2.Fa(hVar, 0L);
            return;
        }
        this.f152707o = new h(this, null);
        this.f152709q = new i(this);
        this.f152707o.f152676e = this.f152709q;
        this.f152709q.f152679e = this.f152707o;
        k0 k0Var3 = (k0) n0.c(k0.class);
        h hVar2 = this.f152707o;
        ((i1) k0Var3).getClass();
        aw0.m2.Fa(hVar2, 0L);
    }

    public void j(boolean z16) {
        if (this.f152706n != null) {
            k0 k0Var = (k0) n0.c(k0.class);
            n nVar = this.f152706n;
            ((i1) k0Var).getClass();
            aw0.m2.Ia(nVar);
            this.f152706n.f152682d = true;
        }
        if (this.f152709q != null) {
            this.f152702j.removeCallbacks(this.f152709q);
            this.f152709q.f152678d = true;
        }
        if (this.f152707o != null) {
            k0 k0Var2 = (k0) n0.c(k0.class);
            h hVar = this.f152707o;
            ((i1) k0Var2).getClass();
            aw0.m2.Ia(hVar);
            this.f152707o.f152675d = true;
        }
        if (this.f152708p != null) {
            this.f152708p.f152686e = z16 ? 0 : 2;
            k0 k0Var3 = (k0) n0.c(k0.class);
            p pVar = this.f152708p;
            ((i1) k0Var3).getClass();
            aw0.m2.Fa(pVar, 0L);
        }
    }
}
