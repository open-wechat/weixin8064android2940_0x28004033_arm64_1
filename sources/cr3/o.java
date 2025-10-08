package cr3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.flow.p2;
import rd5.t0;
import tw4.u7;

/* loaded from: classes4.dex */
public final class o implements mx3.f {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f205614a;

    /* renamed from: b, reason: collision with root package name */
    public final int f205615b;

    public o(WeakReference weakReference, int i16) {
        this.f205614a = weakReference;
        this.f205615b = i16;
    }

    @Override // mx3.f
    public void a(long j16) {
        r3 r3Var;
        SnsMethodCalculate.markStartTimeMs("stopped", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
        m.a(this.f205615b, 103);
        WeakReference weakReference = this.f205614a;
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("stopped", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        DownloadHelper downloadHelper = (DownloadHelper) weakReference.get();
        if (downloadHelper == null) {
            m2.s("DownloadCallback", "download stopped but downloadHelper is null, id is " + j16, null);
            SnsMethodCalculate.markEndTimeMs("stopped", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("stopped", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        m2.j("DownloadHelper", "id is " + j16 + ", download stopped", null);
        jr3.a aVar = downloadHelper.f152891e;
        if (aVar == null || x8.K0(aVar.b())) {
            SnsMethodCalculate.markEndTimeMs("stopped", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        } else {
            ConcurrentHashMap callbackIds = mx3.k.g().f307588g;
            kotlin.jvm.internal.o.f(callbackIds, "callbackIds");
            Long l16 = (Long) callbackIds.get(aVar.b());
            if (l16 != null && l16.longValue() == j16) {
                lr3.j.p(downloadHelper.h(), 0, null, 2, null);
                downloadHelper.m();
                r3 r3Var2 = downloadHelper.f152903t;
                if (r3Var2 != null) {
                    if ((r3Var2.isShowing()) && (r3Var = downloadHelper.f152903t) != null) {
                        r3Var.dismiss();
                    }
                }
                Context context = downloadHelper.f152890d;
                if (context != null) {
                    u7.h(context, context.getString(R.string.f48939lo2));
                }
                SnsMethodCalculate.markEndTimeMs("stopped", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            } else {
                SnsMethodCalculate.markEndTimeMs("stopped", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("stopped", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
    }

    @Override // mx3.f
    public void b(long j16) {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
        m.a(this.f205615b, 100);
        WeakReference weakReference = this.f205614a;
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        DownloadHelper downloadHelper = (DownloadHelper) weakReference.get();
        if (downloadHelper == null) {
            m2.s("DownloadCallback", "download start but downloadHelper is null, id is " + j16, null);
            SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        m2.j("DownloadHelper", "id is " + j16 + ", download start", null);
        jr3.a aVar = downloadHelper.f152891e;
        if (aVar == null || x8.K0(aVar.b())) {
            SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        } else {
            ConcurrentHashMap callbackIds = mx3.k.g().f307588g;
            kotlin.jvm.internal.o.f(callbackIds, "callbackIds");
            Long l16 = (Long) callbackIds.get(aVar.b());
            if (l16 != null && l16.longValue() == j16) {
                lr3.j.p(downloadHelper.h(), 1, null, 2, null);
                SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            } else {
                SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
    }

    @Override // mx3.f
    public void c(long j16) {
        SnsMethodCalculate.markStartTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
        m.a(this.f205615b, 104);
        WeakReference weakReference = this.f205614a;
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        DownloadHelper downloadHelper = (DownloadHelper) weakReference.get();
        if (downloadHelper == null) {
            m2.s("DownloadCallback", "download succeed but downloadHelper is null, id is " + j16, null);
            SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        SnsMethodCalculate.markStartTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        m2.j("DownloadHelper", "id is " + j16 + ", download succeed", null);
        jr3.a aVar = downloadHelper.f152891e;
        if (aVar == null || x8.K0(aVar.b())) {
            SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        } else {
            ConcurrentHashMap callbackIds = mx3.k.g().f307588g;
            kotlin.jvm.internal.o.f(callbackIds, "callbackIds");
            Long l16 = (Long) callbackIds.get(aVar.b());
            if (l16 != null && l16.longValue() == j16) {
                r3 r3Var = downloadHelper.f152899p;
                if (r3Var != null) {
                    r3Var.dismiss();
                }
                lr3.j.p(downloadHelper.h(), 3, null, 2, null);
                downloadHelper.m();
                SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            } else {
                SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
    }

    @Override // mx3.f
    public void d(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("progress", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
        WeakReference weakReference = this.f205614a;
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("progress", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        DownloadHelper downloadHelper = (DownloadHelper) weakReference.get();
        if (downloadHelper == null) {
            m2.s("DownloadCallback", "download get progress but downloadHelper is null, id is " + j16 + ", progress is " + i16, null);
            SnsMethodCalculate.markEndTimeMs("progress", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("progress", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        m2.j("DownloadHelper", "id is " + j16 + ", download progress is " + i16, null);
        jr3.a aVar = downloadHelper.f152891e;
        if (aVar == null || x8.K0(aVar.b())) {
            SnsMethodCalculate.markEndTimeMs("progress", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        } else {
            ConcurrentHashMap callbackIds = mx3.k.g().f307588g;
            kotlin.jvm.internal.o.f(callbackIds, "callbackIds");
            Long l16 = (Long) callbackIds.get(aVar.b());
            if (l16 != null && l16.longValue() == j16) {
                lr3.j jVarH = downloadHelper.h();
                jVarH.getClass();
                SnsMethodCalculate.markStartTimeMs("setProgress", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
                RoundProgressBtn roundProgressBtn = jVarH.f299351d;
                if (roundProgressBtn != null) {
                    roundProgressBtn.setProgress(i16);
                }
                SnsMethodCalculate.markEndTimeMs("setProgress", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
                if (i16 > 0 && !downloadHelper.f152900q) {
                    downloadHelper.f152900q = true;
                    ((p2) downloadHelper.f152902s).e(Boolean.TRUE);
                    downloadHelper.m();
                }
                SnsMethodCalculate.markEndTimeMs("progress", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            } else {
                SnsMethodCalculate.markEndTimeMs("progress", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("progress", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
    }

    @Override // mx3.f
    public void e(long j16) {
        SnsMethodCalculate.markStartTimeMs("resumed", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
        m.a(this.f205615b, 102);
        WeakReference weakReference = this.f205614a;
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("resumed", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        DownloadHelper downloadHelper = (DownloadHelper) weakReference.get();
        if (downloadHelper == null) {
            m2.s("DownloadCallback", "download resumed but downloadHelper is null, id is " + j16, null);
            SnsMethodCalculate.markEndTimeMs("resumed", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("resumed", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        m2.j("DownloadHelper", "id is " + j16 + ", download resumed", null);
        jr3.a aVar = downloadHelper.f152891e;
        if (aVar == null || x8.K0(aVar.b())) {
            SnsMethodCalculate.markEndTimeMs("resumed", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        } else {
            ConcurrentHashMap callbackIds = mx3.k.g().f307588g;
            kotlin.jvm.internal.o.f(callbackIds, "callbackIds");
            Long l16 = (Long) callbackIds.get(aVar.b());
            if (l16 != null && l16.longValue() == j16) {
                lr3.j.p(downloadHelper.h(), 1, null, 2, null);
                downloadHelper.m();
                SnsMethodCalculate.markEndTimeMs("resumed", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            } else {
                SnsMethodCalculate.markEndTimeMs("resumed", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("resumed", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
    }

    @Override // mx3.f
    public void f(long j16) {
        SnsMethodCalculate.markStartTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
        m.a(this.f205615b, 105);
        WeakReference weakReference = this.f205614a;
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        DownloadHelper downloadHelper = (DownloadHelper) weakReference.get();
        if (downloadHelper == null) {
            m2.s("DownloadCallback", "download failed but downloadHelper is null, id is " + j16, null);
            SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        SnsMethodCalculate.markStartTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        m2.j("DownloadHelper", "id is " + j16 + ", download failed", null);
        jr3.a aVar = downloadHelper.f152891e;
        if (aVar == null || x8.K0(aVar.b())) {
            SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        } else {
            ConcurrentHashMap callbackIds = mx3.k.g().f307588g;
            kotlin.jvm.internal.o.f(callbackIds, "callbackIds");
            Long l16 = (Long) callbackIds.get(downloadHelper.f152891e.b());
            if (l16 != null && l16.longValue() == j16) {
                r3 r3Var = downloadHelper.f152899p;
                if (r3Var != null) {
                    r3Var.dismiss();
                }
                downloadHelper.h().l();
                Context context = downloadHelper.f152890d;
                if (context != null) {
                    String string = context.getString(R.string.j6z);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    SnsMethodCalculate.markStartTimeMs("showToast", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
                    ((t0) t0.f344539d).B(new c0(downloadHelper, string));
                    SnsMethodCalculate.markEndTimeMs("showToast", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
                }
                lr3.j.p(downloadHelper.h(), 0, null, 2, null);
                downloadHelper.m();
                SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            } else {
                SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
    }

    @Override // mx3.f
    public void g(long j16) {
        SnsMethodCalculate.markStartTimeMs("paused", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
        m.a(this.f205615b, 101);
        WeakReference weakReference = this.f205614a;
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("paused", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        DownloadHelper downloadHelper = (DownloadHelper) weakReference.get();
        if (downloadHelper == null) {
            m2.s("DownloadCallback", "download paused but downloadHelper is null, id is " + j16, null);
            SnsMethodCalculate.markEndTimeMs("paused", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("paused", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        m2.j("DownloadHelper", "id is " + j16 + ", download paused", null);
        jr3.a aVar = downloadHelper.f152891e;
        if (aVar == null || x8.K0(aVar.b())) {
            SnsMethodCalculate.markEndTimeMs("paused", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
        } else {
            ConcurrentHashMap callbackIds = mx3.k.g().f307588g;
            kotlin.jvm.internal.o.f(callbackIds, "callbackIds");
            Long l16 = (Long) callbackIds.get(aVar.b());
            if (l16 != null && l16.longValue() == j16) {
                lr3.j.p(downloadHelper.h(), 2, null, 2, null);
                downloadHelper.m();
                SnsMethodCalculate.markEndTimeMs("paused", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            } else {
                SnsMethodCalculate.markEndTimeMs("paused", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("paused", "com.tencent.mm.plugin.sns.ad.download.DownloadCallback");
    }
}
