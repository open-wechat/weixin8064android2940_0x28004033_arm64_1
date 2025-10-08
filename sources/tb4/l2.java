package tb4;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collection;
import java.util.HashMap;
import vj.k6;
import vj.q9;
import vj.y7;

/* loaded from: classes13.dex */
public final class l2 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final FrameLayout f363174f;

    /* renamed from: g, reason: collision with root package name */
    public q9 f363175g;

    /* renamed from: h, reason: collision with root package name */
    public RecordConfigProvider f363176h;

    /* renamed from: i, reason: collision with root package name */
    public fn0.b f363177i;

    /* renamed from: m, reason: collision with root package name */
    public s65.v2 f363178m;

    /* renamed from: n, reason: collision with root package name */
    public qq4.q f363179n;

    /* renamed from: o, reason: collision with root package name */
    public final Context f363180o;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f363181p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f363182q;

    /* renamed from: r, reason: collision with root package name */
    public k6 f363183r;

    /* renamed from: s, reason: collision with root package name */
    public int f363184s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(FrameLayout photoLayout, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(photoLayout, "photoLayout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363174f = photoLayout;
        this.f363180o = photoLayout.getContext();
        this.f363181p = new HashMap();
        this.f363183r = k6.DEFAULT;
        this.f363184s = -1;
    }

    public static final void z(l2 l2Var, MotionEvent motionEvent) {
        l2Var.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            l2Var.f363182q = false;
            return;
        }
        ui3.z zVar = l2Var.f289929d;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                l2Var.f363182q = true;
                ui3.z.p(zVar, ui3.y.D1, null, 2, null);
                return;
            } else if (actionMasked != 5 && actionMasked != 6) {
                return;
            }
        }
        if (l2Var.f363182q) {
            ui3.z.p(zVar, ui3.y.E1, null, 2, null);
        } else {
            ui3.z.p(zVar, ui3.y.C1, null, 2, null);
        }
    }

    public final void A() {
        k6 k6Var = k6.MOSAIC;
        this.f363183r = k6Var;
        this.f363184s = 1;
        qq4.q qVar = this.f363179n;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).a(k6Var);
        }
        qq4.q qVar2 = this.f363179n;
        if (qVar2 != null) {
            new qq4.a((qq4.n) qVar2).b(k6Var, 1, null);
        }
        yi3.h hVar = yi3.h.f437076a;
        yi3.h.c(hVar, "KEY_CLICK_BRUSH_COUNT_INT", 0, 2, null);
        hVar.b(9);
    }

    public final void B(int i16) {
        k6 k6Var = k6.DOODLE;
        this.f363183r = k6Var;
        this.f363184s = i16;
        qq4.q qVar = this.f363179n;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).a(k6Var);
        }
        qq4.q qVar2 = this.f363179n;
        if (qVar2 != null) {
            new qq4.a((qq4.n) qVar2).b(k6Var, i16, null);
        }
    }

    public final void C(String sourcePath, di5.q callback) {
        kotlin.jvm.internal.o.g(sourcePath, "sourcePath");
        kotlin.jvm.internal.o.g(callback, "callback");
        e2 e2Var = (e2) this.f363181p.get(sourcePath);
        q9 q9Var = e2Var != null ? e2Var.f363088a : null;
        this.f363175g = q9Var;
        if (q9Var == null) {
            callback.invoke(Boolean.TRUE, sourcePath, Boolean.FALSE);
            return;
        }
        ArtistCacheManager.a().f(sourcePath);
        ul.f fVar = ul.f.f373953c;
        boolean z16 = x8.f182599a;
        fVar.b(sourcePath);
        yi3.h hVar = yi3.h.f437076a;
        q9 q9Var2 = this.f363175g;
        y7 y7VarB = q9Var2 != null ? q9Var2.b() : null;
        kotlin.jvm.internal.o.d(y7VarB);
        hVar.n("KEY_ADD_EMOJI_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB).b()));
        q9 q9Var3 = this.f363175g;
        y7 y7VarB2 = q9Var3 != null ? q9Var3.b() : null;
        kotlin.jvm.internal.o.d(y7VarB2);
        hVar.n("KEY_ADD_TEXT_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB2).e()));
        q9 q9Var4 = this.f363175g;
        y7 y7VarB3 = q9Var4 != null ? q9Var4.b() : null;
        kotlin.jvm.internal.o.d(y7VarB3);
        hVar.n("KEY_ADD_DOODLE_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB3).a()));
        q9 q9Var5 = this.f363175g;
        y7 y7VarB4 = q9Var5 != null ? q9Var5.b() : null;
        kotlin.jvm.internal.o.d(y7VarB4);
        hVar.n("KEY_ADD_DOODLE_COLOR_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB4).d()));
        q9 q9Var6 = this.f363175g;
        y7 y7VarB5 = q9Var6 != null ? q9Var6.b() : null;
        kotlin.jvm.internal.o.d(y7VarB5);
        hVar.n("KEY_ADD_MOSAIC_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB5).c()));
        q9 q9Var7 = this.f363175g;
        y7 y7VarB6 = q9Var7 != null ? q9Var7.b() : null;
        kotlin.jvm.internal.o.d(y7VarB6);
        hVar.n("KEY_ROTATE_INT", Integer.valueOf(((fs4.n) y7VarB6).h() ? 1 : 0));
        hVar.n("KEY_AFTER_EDIT_INT", 1);
        q9 q9Var8 = this.f363175g;
        y7 y7VarB7 = q9Var8 != null ? q9Var8.b() : null;
        kotlin.jvm.internal.o.d(y7VarB7);
        boolean zG = ((fs4.n) y7VarB7).g();
        hVar.n("KEY_PHOTO_IS_EDITED_BOOLEAN", Boolean.valueOf(zG));
        hVar.h();
        if (zG) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 118L, 1L, false);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 127L, 1L, false);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiPhotoEditContainerPlugin", "dofinish time: " + jElapsedRealtime + ' ' + zG, null);
        q9 q9Var9 = this.f363175g;
        if (q9Var9 != null) {
            q9Var9.g(new f2(jElapsedRealtime, this, callback, zG), true);
        }
    }

    public final void D() {
        k6 k6Var = k6.MOSAIC;
        this.f363183r = k6Var;
        this.f363184s = 0;
        qq4.q qVar = this.f363179n;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).a(k6Var);
        }
        qq4.q qVar2 = this.f363179n;
        if (qVar2 != null) {
            new qq4.a((qq4.n) qVar2).b(k6Var, 0, null);
        }
        yi3.h hVar = yi3.h.f437076a;
        yi3.h.c(hVar, "KEY_CLICK_MOSAIC_COUNT_INT", 0, 2, null);
        hVar.b(8);
    }

    public final void E() {
        qq4.q qVar = this.f363179n;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).b(ul.f.f373953c.a(), -1, null);
        }
        qq4.q qVar2 = this.f363179n;
        if (qVar2 != null) {
            new qq4.a((qq4.n) qVar2).a(this.f363183r);
        }
        qq4.q qVar3 = this.f363179n;
        if (qVar3 != null) {
            new qq4.a((qq4.n) qVar3).b(this.f363183r, this.f363184s, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final s65.v2 F(java.lang.String r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tb4.l2.F(java.lang.String):s65.v2");
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        k6 k6Var = this.f363183r;
        k6 k6Var2 = k6.CROP_PHOTO;
        if (k6Var != k6Var2) {
            return false;
        }
        this.f363183r = k6.DEFAULT;
        qq4.q qVar = this.f363179n;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).b(k6Var2, 1, null);
        }
        return true;
    }

    @Override // ki3.r2
    public void onDetach() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiPhotoEditContainerPlugin", "release", null);
        HashMap map = this.f363181p;
        Collection<e2> collectionValues = map.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (e2 e2Var : collectionValues) {
            e2Var.f363088a.f();
            ((qq4.n) e2Var.f363089b.getPresenter()).o();
        }
        map.clear();
    }

    @Override // ki3.r2
    public void release() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiPhotoEditContainerPlugin", "release", null);
        HashMap map = this.f363181p;
        Collection<e2> collectionValues = map.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (e2 e2Var : collectionValues) {
            e2Var.f363088a.f();
            ((qq4.n) e2Var.f363089b.getPresenter()).o();
        }
        map.clear();
        FrameLayout frameLayout = this.f363174f;
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
        this.f363175g = null;
    }

    @Override // ki3.r2
    public void reset() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiPhotoEditContainerPlugin", "reset", null);
        k6 k6Var = k6.DEFAULT;
        this.f363183r = k6Var;
        qq4.q qVar = this.f363179n;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).a(k6Var);
        }
        qq4.q qVar2 = this.f363179n;
        if (qVar2 != null) {
            new qq4.a((qq4.n) qVar2).b(k6Var, -1, null);
        }
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f363174f.setVisibility(i16);
    }
}
