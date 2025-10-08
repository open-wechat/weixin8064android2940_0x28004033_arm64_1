package ki0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.trtc.TRTCCloud;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final TRTCCloud f289649a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f289650b;

    /* renamed from: c, reason: collision with root package name */
    public String f289651c;

    /* renamed from: d, reason: collision with root package name */
    public String f289652d;

    /* renamed from: e, reason: collision with root package name */
    public r f289653e;

    /* renamed from: f, reason: collision with root package name */
    public r f289654f;

    /* renamed from: g, reason: collision with root package name */
    public k f289655g;

    /* renamed from: h, reason: collision with root package name */
    public int f289656h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f289657i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f289658j;

    /* renamed from: k, reason: collision with root package name */
    public final Handler f289659k;

    /* renamed from: l, reason: collision with root package name */
    public Runnable f289660l;

    /* renamed from: m, reason: collision with root package name */
    public s f289661m;

    public q(TRTCCloud trtcInstance) {
        kotlin.jvm.internal.o.g(trtcInstance, "trtcInstance");
        this.f289649a = trtcInstance;
        this.f289655g = k.f289631d;
        this.f289659k = new Handler(Looper.getMainLooper());
    }

    public static final void a(q qVar, boolean z16) {
        if (qVar.f289655g != k.f289631d) {
            m2.e("FinderLivePublishMediaStream", "currentState: " + qVar.f289655g, null);
            return;
        }
        if (qVar.f289654f != null) {
            m2.j("FinderLivePublishMediaStream", "Has nextDataWrap", null);
            qVar.f289653e = qVar.f289654f;
            qVar.f289654f = null;
        } else if (!z16) {
            m2.j("FinderLivePublishMediaStream", "nextDataWrap is null, forcePublish is false.", null);
            return;
        }
        m2.j("FinderLivePublishMediaStream", "forcePublish: " + z16, null);
        qVar.e();
    }

    public static final void b(q qVar, j jVar, String str, int i16, String str2) {
        String str3;
        String str4;
        Long l16;
        StringBuilder sb6 = new StringBuilder();
        s sVar = qVar.f289661m;
        sb6.append(sVar != null ? sVar.f289665a : null);
        sb6.append(',');
        s sVar2 = qVar.f289661m;
        sb6.append((sVar2 == null || (l16 = sVar2.f289666b) == null) ? "" : ah0.v.t(l16.longValue()));
        sb6.append(',');
        s sVar3 = qVar.f289661m;
        if (sVar3 == null || (str3 = sVar3.f289667c) == null) {
            str3 = "";
        }
        sb6.append(str3);
        sb6.append(',');
        s sVar4 = qVar.f289661m;
        sb6.append(sVar4 != null ? sVar4.f289668d : null);
        sb6.append(',');
        s sVar5 = qVar.f289661m;
        if (sVar5 == null || (str4 = sVar5.f289669e) == null) {
            str4 = "";
        }
        sb6.append(str4);
        sb6.append(',');
        sb6.append(jVar);
        sb6.append(',');
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(',');
        sb6.append(i16);
        sb6.append(',');
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(',');
        sb6.append(qVar.f289656h);
        String string = sb6.toString();
        m2.j("FinderLivePublishMediaStream", "36011, publishMediaStreamResultLogString: " + string, null);
        g0.INSTANCE.kvStat(36011, string);
    }

    public static final void c(q qVar) {
        if (qVar.f289655g != k.f289631d) {
            m2.e("FinderLivePublishMediaStream", "Invalid currentState: " + qVar.f289655g, null);
            return;
        }
        if (qVar.f289657i) {
            m2.e("FinderLivePublishMediaStream", "shouldPublishMediaStreamAfterDelay is true", null);
        }
        String str = qVar.f289652d;
        if (!(str == null || str.length() == 0)) {
            m2.j("FinderLivePublishMediaStream", "stopPublishMediaStream, lastPublishMediaStreamTaskId: " + qVar.f289652d, null);
            String str2 = qVar.f289652d;
            kotlin.jvm.internal.o.d(str2);
            qVar.f289649a.stopPublishMediaStream(str2);
        }
        qVar.d();
    }

    public final void d() {
        this.f289657i = true;
        int i16 = this.f289656h;
        long j16 = i16 >= 10 ? 30000L : i16 >= 2 ? i16 * 500 : 100L;
        m2.j("FinderLivePublishMediaStream", "delayTime: " + j16 + ", requestFailedCount: " + this.f289656h, null);
        Runnable runnable = this.f289660l;
        Handler handler = this.f289659k;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
            this.f289660l = null;
        }
        l lVar = new l(this);
        this.f289660l = lVar;
        handler.postDelayed(lVar, j16);
    }

    public final void e() {
        if (this.f289655g == k.f289631d) {
            if (!(this.f289653e == null)) {
                if (this.f289657i) {
                    m2.j("FinderLivePublishMediaStream", "shouldPublishMediaStreamAfterDelay is true", null);
                    this.f289657i = false;
                    Runnable runnable = this.f289660l;
                    if (runnable != null) {
                        this.f289659k.removeCallbacks(runnable);
                        this.f289660l = null;
                    }
                }
                String str = this.f289651c;
                boolean z16 = str == null || str.length() == 0;
                TRTCCloud tRTCCloud = this.f289649a;
                if (z16) {
                    m2.j("FinderLivePublishMediaStream", "startPublishMediaStream.", null);
                    this.f289655g = k.f289632e;
                    this.f289650b = true;
                    r rVar = this.f289653e;
                    kotlin.jvm.internal.o.d(rVar);
                    r rVar2 = this.f289653e;
                    kotlin.jvm.internal.o.d(rVar2);
                    r rVar3 = this.f289653e;
                    kotlin.jvm.internal.o.d(rVar3);
                    tRTCCloud.startPublishMediaStream(rVar.f289662a, rVar2.f289663b, rVar3.f289664c);
                    return;
                }
                m2.j("FinderLivePublishMediaStream", "updatePublishMediaStream, publishMediaStreamTaskId: " + this.f289651c, null);
                this.f289655g = k.f289633f;
                String str2 = this.f289651c;
                kotlin.jvm.internal.o.d(str2);
                r rVar4 = this.f289653e;
                kotlin.jvm.internal.o.d(rVar4);
                r rVar5 = this.f289653e;
                kotlin.jvm.internal.o.d(rVar5);
                r rVar6 = this.f289653e;
                kotlin.jvm.internal.o.d(rVar6);
                tRTCCloud.updatePublishMediaStream(str2, rVar4.f289662a, rVar5.f289663b, rVar6.f289664c);
                return;
            }
        }
        m2.e("FinderLivePublishMediaStream", "realPublishMediaStream failed, currentState: " + this.f289655g + ", currentDataWrap: " + this.f289653e, null);
    }
}
