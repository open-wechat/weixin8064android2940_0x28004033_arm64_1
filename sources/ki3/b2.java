package ki3;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.x8;
import vj.k6;
import vj.q9;
import vj.y7;

/* loaded from: classes13.dex */
public final class b2 implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final FrameLayout f289952d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f289953e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f289954f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f289955g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f289956h;

    /* renamed from: i, reason: collision with root package name */
    public q9 f289957i;

    /* renamed from: m, reason: collision with root package name */
    public RecordConfigProvider f289958m;

    /* renamed from: n, reason: collision with root package name */
    public fn0.b f289959n;

    /* renamed from: o, reason: collision with root package name */
    public s65.v2 f289960o;

    /* renamed from: p, reason: collision with root package name */
    public String f289961p;

    /* renamed from: q, reason: collision with root package name */
    public qq4.q f289962q;

    /* renamed from: r, reason: collision with root package name */
    public final Context f289963r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f289964s;

    /* renamed from: t, reason: collision with root package name */
    public k6 f289965t;

    /* renamed from: u, reason: collision with root package name */
    public final int f289966u;

    /* renamed from: v, reason: collision with root package name */
    public final float f289967v;

    public b2(FrameLayout photoLayout, ui3.z status) {
        kotlin.jvm.internal.o.g(photoLayout, "photoLayout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f289952d = photoLayout;
        this.f289953e = status;
        this.f289954f = oh5.h.a(v1.f290296d);
        this.f289955g = oh5.h.a(u1.f290285d);
        oh5.h.a(new w1(this));
        oh5.h.a(new y1(this));
        oh5.h.a(new x1(this));
        oh5.h.a(z1.f290333d);
        this.f289956h = oh5.h.a(new a2(this));
        this.f289961p = String.valueOf(System.currentTimeMillis() + hashCode());
        this.f289963r = photoLayout.getContext();
        this.f289965t = k6.DEFAULT;
        this.f289966u = -1;
        this.f289967v = 1.0f;
    }

    public final void a(boolean z16, di5.l lVar) {
        q9 q9Var = this.f289957i;
        y7 y7VarB = q9Var != null ? q9Var.b() : null;
        kotlin.jvm.internal.o.d(y7VarB);
        boolean zG = ((fs4.n) y7VarB).g();
        if (z16 && !zG) {
            Boolean bool = Boolean.TRUE;
            RecordConfigProvider recordConfigProvider = this.f289958m;
            CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = new CaptureDataManager$CaptureVideoNormalModel(bool, "", recordConfigProvider != null ? recordConfigProvider.D : null, -1L, bool, yi3.h.f437076a.l());
            if (lVar != null) {
                lVar.invoke(captureDataManager$CaptureVideoNormalModel);
                return;
            }
            return;
        }
        if (zG) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 118L, 1L, false);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 127L, 1L, false);
        if (this.f289964s) {
            return;
        }
        Context context = this.f289963r;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        if (((Activity) context).isFinishing()) {
            return;
        }
        this.f289964s = true;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", "dofinish time: " + jElapsedRealtime + ' ' + zG, null);
        q9 q9Var2 = this.f289957i;
        if (q9Var2 != null) {
            q9Var2.g(new s1(jElapsedRealtime, this, z16, lVar), false);
        }
    }

    public final boolean b() {
        qq4.q qVar = this.f289962q;
        if (qVar != null) {
            gk.u uVar = (gk.u) ((qq4.n) qVar).d(k6.CROP_PHOTO);
            if (uVar != null) {
                return uVar.X;
            }
        }
        return false;
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        k6 k6Var = this.f289965t;
        k6 k6Var2 = k6.CROP_PHOTO;
        if (k6Var != k6Var2) {
            return false;
        }
        this.f289965t = k6.DEFAULT;
        qq4.q qVar = this.f289962q;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).b(k6Var2, 1, null);
        }
        return true;
    }

    @Override // ki3.r2
    public void release() {
        Object value = ((oh5.n) this.f289954f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((q9) value).f();
        Object value2 = ((oh5.n) this.f289955g).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((q9) value2).f();
        FrameLayout frameLayout = this.f289952d;
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
        qq4.q qVar = this.f289962q;
        if (qVar != null) {
            ((qq4.n) qVar).o();
        }
    }

    @Override // ki3.r2
    public void reset() {
        k6 k6Var = k6.DEFAULT;
        this.f289965t = k6Var;
        qq4.q qVar = this.f289962q;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).a(k6Var);
        }
        qq4.q qVar2 = this.f289962q;
        if (qVar2 != null) {
            new qq4.a((qq4.n) qVar2).b(k6Var, -1, null);
        }
    }
}
