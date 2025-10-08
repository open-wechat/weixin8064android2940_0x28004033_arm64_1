package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UIStatusChangedEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jz;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public abstract class u {
    public static final Map E;
    public AdlandingSightPlayController$ChattingUIStatusListener B;
    public l C;
    public m D;

    /* renamed from: b */
    public final int f155935b;

    /* renamed from: g */
    public Bitmap f155940g;

    /* renamed from: h */
    public WeakReference f155941h;

    /* renamed from: i */
    public WeakReference f155942i;

    /* renamed from: k */
    public long f155944k;

    /* renamed from: l */
    public final WeakReference f155945l;

    /* renamed from: m */
    public Animation f155946m;

    /* renamed from: n */
    public volatile o f155947n;

    /* renamed from: o */
    public volatile i f155948o;

    /* renamed from: p */
    public volatile q f155949p;

    /* renamed from: q */
    public volatile j f155950q;

    /* renamed from: r */
    public t f155951r;

    /* renamed from: s */
    public r f155952s;

    /* renamed from: t */
    public k f155953t;

    /* renamed from: z */
    public int f155959z;

    /* renamed from: a */
    public int f155934a = 0;

    /* renamed from: c */
    public String f155936c = "";

    /* renamed from: d */
    public String f155937d = "";

    /* renamed from: e */
    public int f155938e = -1;

    /* renamed from: f */
    public int f155939f = 41;

    /* renamed from: u */
    public boolean f155954u = true;

    /* renamed from: v */
    public boolean f155955v = false;

    /* renamed from: w */
    public boolean f155956w = true;

    /* renamed from: x */
    public double f155957x = -1.0d;

    /* renamed from: y */
    public double f155958y = -1.0d;
    public boolean A = false;

    /* renamed from: j */
    public final q3 f155943j = new q3(Looper.getMainLooper());

    static {
        new HashMap();
        E = new ConcurrentHashMap();
    }

    public u(int i16, View view) {
        this.f155935b = 0;
        this.f155935b = i16;
        this.f155945l = new WeakReference(view);
        m2.j("MicroMsg.SightPlayController", "new SightPlayController, drawType %d", Integer.valueOf(i16));
    }

    public static /* synthetic */ q3 a(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        q3 q3Var = uVar.f155943j;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return q3Var;
    }

    public static /* synthetic */ long b(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        long j16 = uVar.f155944k;
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return j16;
    }

    public static /* synthetic */ long c(u uVar, long j16) {
        SnsMethodCalculate.markStartTimeMs("access$1302", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        uVar.f155944k = j16;
        SnsMethodCalculate.markEndTimeMs("access$1302", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return j16;
    }

    public static /* synthetic */ String d(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        String str = uVar.f155937d;
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return str;
    }

    public static /* synthetic */ i e(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        i iVar = uVar.f155948o;
        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return iVar;
    }

    public static /* synthetic */ Surface f(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        uVar.getClass();
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return null;
    }

    public static /* synthetic */ double g(u uVar, double d16) {
        SnsMethodCalculate.markStartTimeMs("access$2702", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        uVar.f155958y = d16;
        SnsMethodCalculate.markEndTimeMs("access$2702", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return d16;
    }

    public static /* synthetic */ n h(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        uVar.getClass();
        SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return null;
    }

    public static /* synthetic */ q i(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$2900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        q qVar = uVar.f155949p;
        SnsMethodCalculate.markEndTimeMs("access$2900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return qVar;
    }

    public static /* synthetic */ String j(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        String str = uVar.f155936c;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return str;
    }

    public static /* synthetic */ boolean k(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        uVar.getClass();
        SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return false;
    }

    public static /* synthetic */ m l(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        m mVar = uVar.D;
        SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return mVar;
    }

    public static void m(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        uVar.getClass();
        SnsMethodCalculate.markStartTimeMs("showLoopAnim", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        WeakReference weakReference = uVar.f155945l;
        if (weakReference != null) {
            SnsMethodCalculate.markStartTimeMs("getLoopAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayImageView$SightImageViewController");
            SnsMethodCalculate.markEndTimeMs("getLoopAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayImageView$SightImageViewController");
            if (uVar.f155946m == null && weakReference.get() != null) {
                Context context = ((View) weakReference.get()).getContext();
                SnsMethodCalculate.markStartTimeMs("getLoopAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayImageView$SightImageViewController");
                SnsMethodCalculate.markEndTimeMs("getLoopAnimation", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayImageView$SightImageViewController");
                uVar.f155946m = AnimationUtils.loadAnimation(context, R.anim.dz);
            }
            if (uVar.f155953t == null) {
                uVar.f155953t = new k(uVar, null);
            }
            uVar.f155943j.post(uVar.f155953t);
            SnsMethodCalculate.markEndTimeMs("showLoopAnim", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        } else {
            SnsMethodCalculate.markEndTimeMs("showLoopAnim", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        }
        SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
    }

    public static /* synthetic */ boolean n(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$3900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        boolean z16 = uVar.A;
        SnsMethodCalculate.markEndTimeMs("access$3900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return z16;
    }

    public static /* synthetic */ l o(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        l lVar = uVar.C;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return lVar;
    }

    public static /* synthetic */ int p(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        int i16 = uVar.f155938e;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return i16;
    }

    public static /* synthetic */ int q(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        int i16 = uVar.f155935b;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return i16;
    }

    public static boolean r(String str) {
        SnsMethodCalculate.markStartTimeMs("checkSight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("checkSight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            return false;
        }
        Integer num = (Integer) ((ConcurrentHashMap) E).get(str);
        if (num == null || 2 != num.intValue()) {
            SnsMethodCalculate.markEndTimeMs("checkSight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("checkSight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return false;
    }

    public void s() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        m2.j("MicroMsg.SightPlayController", "#0x%x do clear, remove render job, video id %d, runing %B", Integer.valueOf(hashCode()), Integer.valueOf(this.f155938e), Boolean.valueOf(w()));
        z(true);
        this.f155944k = 0L;
        int i16 = this.f155938e;
        SnsMethodCalculate.markStartTimeMs("freeVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        aw0.m2.Fa(new e(this, i16), 0L);
        SnsMethodCalculate.markEndTimeMs("freeVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        this.f155938e = -1;
        this.f155936c = "";
        this.f155937d = "ERROR#PATH";
        this.f155957x = 0.0d;
        com.tencent.mm.memory.u.f64973d.n(this.f155940g);
        this.f155940g = null;
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
    }

    public void t(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("drawSurfaceThumb", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        aw0.m2.Ia(this.f155951r);
        if (this.f155951r == null) {
            this.f155951r = new t(this, null);
        }
        this.f155951r.f155932d = new WeakReference(bitmap);
        aw0.m2.Fa(this.f155951r, 0L);
        SnsMethodCalculate.markEndTimeMs("drawSurfaceThumb", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener] */
    public IListener u() {
        SnsMethodCalculate.markStartTimeMs("getUIStatusListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        if (this.B == null) {
            this.B = new IListener<UIStatusChangedEvent>(this) { // from class: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener

                /* renamed from: d, reason: collision with root package name */
                public int f155890d;

                /* renamed from: e, reason: collision with root package name */
                public int f155891e;

                /* renamed from: f, reason: collision with root package name */
                public int f155892f;

                /* renamed from: g, reason: collision with root package name */
                public final WeakReference f155893g;

                {
                    super(com.tencent.mm.app.b0.f50648d);
                    this.f155890d = 0;
                    this.f155891e = 0;
                    this.f155892f = 0;
                    this.f155893g = new WeakReference(this);
                    this.__eventId = 2023294236;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                    UIStatusChangedEvent uIStatusChangedEvent = (UIStatusChangedEvent) iEvent;
                    SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                    WeakReference weakReference = this.f155893g;
                    if (weakReference.get() == null) {
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                    } else {
                        ((u) weakReference.get()).hashCode();
                        int i16 = uIStatusChangedEvent.f52246g.f213363a;
                        u uVar = (u) weakReference.get();
                        Map map = u.E;
                        SnsMethodCalculate.markStartTimeMs("access$3800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                        int i17 = uVar.f155959z;
                        SnsMethodCalculate.markEndTimeMs("access$3800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                        jz jzVar = uIStatusChangedEvent.f52246g;
                        int i18 = jzVar.f213364b;
                        u.n((u) weakReference.get());
                        int i19 = jzVar.f213363a;
                        if (i19 == 0) {
                            SnsMethodCalculate.markStartTimeMs("updatePosStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                            this.f155890d = jzVar.f213366d;
                            this.f155891e = jzVar.f213364b;
                            this.f155892f = jzVar.f213365c;
                            SnsMethodCalculate.markEndTimeMs("updatePosStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                            if (d() && !u.n((u) weakReference.get())) {
                                ((u) weakReference.get()).y();
                            }
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                        } else if (i19 == 1) {
                            ((u) weakReference.get()).z(false);
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                        } else {
                            if (i19 == 3) {
                                ((u) weakReference.get()).s();
                            } else if (i19 == 5) {
                                SnsMethodCalculate.markStartTimeMs("updatePosStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                                this.f155890d = jzVar.f213366d;
                                this.f155891e = jzVar.f213364b;
                                this.f155892f = jzVar.f213365c;
                                SnsMethodCalculate.markEndTimeMs("updatePosStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                                if (!d() || u.n((u) weakReference.get())) {
                                    ((u) weakReference.get()).s();
                                } else {
                                    if (!"ERROR#PATH".equals(u.d((u) weakReference.get())) && !u.j((u) weakReference.get()).equals(u.d((u) weakReference.get()))) {
                                        u.j((u) weakReference.get());
                                        u.d((u) weakReference.get());
                                        String strD = u.d((u) weakReference.get()) == null ? "" : u.d((u) weakReference.get());
                                        ((u) weakReference.get()).s();
                                        u uVar2 = (u) weakReference.get();
                                        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                                        uVar2.f155936c = strD;
                                        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                                        u uVar3 = (u) weakReference.get();
                                        SnsMethodCalculate.markStartTimeMs("access$1502", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                                        uVar3.f155937d = "ERROR#PATH";
                                        SnsMethodCalculate.markEndTimeMs("access$1502", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                                    }
                                    ((u) weakReference.get()).y();
                                }
                            } else if (i19 == 6) {
                                u uVar4 = (u) weakReference.get();
                                SnsMethodCalculate.markStartTimeMs("access$3902", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                                uVar4.A = true;
                                SnsMethodCalculate.markEndTimeMs("access$3902", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                                ((u) weakReference.get()).z(false);
                            } else if (i19 == 7 && u.n((u) weakReference.get())) {
                                u uVar5 = (u) weakReference.get();
                                SnsMethodCalculate.markStartTimeMs("access$3902", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                                uVar5.A = false;
                                SnsMethodCalculate.markEndTimeMs("access$3902", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                                SnsMethodCalculate.markStartTimeMs("updatePosStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                                this.f155890d = jzVar.f213366d;
                                this.f155891e = jzVar.f213364b;
                                this.f155892f = jzVar.f213365c;
                                SnsMethodCalculate.markEndTimeMs("updatePosStatus", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                                if (d()) {
                                    ((u) weakReference.get()).y();
                                }
                            }
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                    return false;
                }

                public boolean d() {
                    SnsMethodCalculate.markStartTimeMs("isShowPos", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                    WeakReference weakReference = this.f155893g;
                    if (weakReference.get() == null) {
                        SnsMethodCalculate.markEndTimeMs("isShowPos", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                        return false;
                    }
                    u uVar = (u) weakReference.get();
                    Map map = u.E;
                    SnsMethodCalculate.markStartTimeMs("access$3800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                    int i16 = uVar.f155959z;
                    SnsMethodCalculate.markEndTimeMs("access$3800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                    int i17 = i16 + this.f155890d;
                    if (i17 < this.f155891e || i17 > this.f155892f) {
                        SnsMethodCalculate.markEndTimeMs("isShowPos", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                        return false;
                    }
                    SnsMethodCalculate.markEndTimeMs("isShowPos", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$ChattingUIStatusListener");
                    return true;
                }
            };
        }
        AdlandingSightPlayController$ChattingUIStatusListener adlandingSightPlayController$ChattingUIStatusListener = this.B;
        SnsMethodCalculate.markEndTimeMs("getUIStatusListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return adlandingSightPlayController$ChattingUIStatusListener;
    }

    public final boolean v() {
        SnsMethodCalculate.markStartTimeMs("isBadFPS", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        if (this.f155955v) {
            SnsMethodCalculate.markEndTimeMs("isBadFPS", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            return false;
        }
        if (this.f155934a >= 3) {
            this.f155934a = 0;
        }
        SnsMethodCalculate.markEndTimeMs("isBadFPS", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return false;
    }

    public boolean w() {
        SnsMethodCalculate.markStartTimeMs("isRuning", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        boolean z16 = false;
        if (1 == this.f155935b) {
            if (this.f155948o != null && !this.f155948o.f155915d) {
                z16 = true;
            }
            SnsMethodCalculate.markEndTimeMs("isRuning", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            return z16;
        }
        if (this.f155950q != null && !this.f155950q.f155918d && this.f155948o != null && !this.f155948o.f155915d) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isRuning", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        return z16;
    }

    public abstract void x(Bitmap bitmap);

    public void y() {
        SnsMethodCalculate.markStartTimeMs("restart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        m2.j("MicroMsg.SightPlayController", "#0x%x restart, canPlay %B, videoPath %s, videoId %d", Integer.valueOf(hashCode()), Boolean.valueOf(this.f155954u), this.f155936c, Integer.valueOf(this.f155938e));
        if (!this.f155954u) {
            s();
            SnsMethodCalculate.markEndTimeMs("restart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            return;
        }
        if (w()) {
            m2.s("MicroMsg.SightPlayController", "#0x%x is runing, do nothing when restart request asked, videoPath %s", Integer.valueOf(hashCode()), this.f155936c);
            SnsMethodCalculate.markEndTimeMs("restart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            return;
        }
        z(this.f155938e < 0);
        this.f155944k = 0L;
        v();
        if (this.f155938e < 0) {
            m2.s("MicroMsg.SightPlayController", "#0x%x restart match error video id, try reopen video, videoPath %s", Integer.valueOf(hashCode()), this.f155936c);
            if (x8.K0(this.f155936c)) {
                SnsMethodCalculate.markEndTimeMs("restart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                return;
            } else {
                if (!r(this.f155936c)) {
                    m2.s("MicroMsg.SightPlayController", "Check Sight Fail!!! return", null);
                    s();
                    SnsMethodCalculate.markEndTimeMs("restart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                    return;
                }
                this.f155947n = new o(this, null);
                aw0.m2.Fa(this.f155947n, 0L);
            }
        } else if (1 == this.f155935b) {
            this.f155948o = new i(this, null);
            this.f155950q = null;
            aw0.m2.Fa(this.f155948o, 0L);
        } else {
            this.f155948o = new i(this, null);
            this.f155950q = new j(this);
            this.f155948o.f155916e = this.f155950q;
            this.f155950q.f155919e = this.f155948o;
            aw0.m2.Fa(this.f155948o, 0L);
        }
        SnsMethodCalculate.markEndTimeMs("restart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
    }

    public void z(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("stopAllJobs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        if (this.f155947n != null) {
            aw0.m2.Ia(this.f155947n);
            this.f155947n.f155922d = true;
        }
        if (this.f155950q != null) {
            this.f155943j.removeCallbacks(this.f155950q);
            this.f155950q.f155918d = true;
        }
        if (this.f155948o != null) {
            aw0.m2.Ia(this.f155948o);
            this.f155948o.f155915d = true;
        }
        if (this.f155949p != null) {
            this.f155949p.f155926e = z16 ? 0 : 2;
            aw0.m2.Fa(this.f155949p, 0L);
        }
        SnsMethodCalculate.markEndTimeMs("stopAllJobs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
    }
}
