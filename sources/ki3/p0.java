package ki3;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.ArrayList;
import vj.k6;
import vj.q9;
import vj.y7;

/* loaded from: classes3.dex */
public final class p0 implements r2 {

    /* renamed from: d */
    public final FrameLayout f290176d;

    /* renamed from: e */
    public final ui3.z f290177e;

    /* renamed from: f */
    public final oh5.g f290178f;

    /* renamed from: g */
    public final oh5.g f290179g;

    /* renamed from: h */
    public q9 f290180h;

    /* renamed from: i */
    public RecordConfigProvider f290181i;

    /* renamed from: m */
    public fn0.b f290182m;

    /* renamed from: n */
    public s65.v2 f290183n;

    /* renamed from: o */
    public qq4.q f290184o;

    /* renamed from: p */
    public final Context f290185p;

    /* renamed from: q */
    public boolean f290186q;

    /* renamed from: r */
    public boolean f290187r;

    /* renamed from: s */
    public k6 f290188s;

    /* renamed from: t */
    public int f290189t;

    /* renamed from: u */
    public int f290190u;

    /* renamed from: v */
    public float f290191v;

    public p0(FrameLayout photoLayout, ui3.z status) {
        kotlin.jvm.internal.o.g(photoLayout, "photoLayout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290176d = photoLayout;
        this.f290177e = status;
        this.f290178f = oh5.h.a(o0.f290155d);
        this.f290179g = oh5.h.a(n0.f290142d);
        this.f290185p = photoLayout.getContext();
        this.f290188s = k6.DEFAULT;
        this.f290189t = -1;
        this.f290190u = -1;
        this.f290191v = 1.0f;
    }

    public static final void a(p0 p0Var, MotionEvent motionEvent) {
        p0Var.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            p0Var.f290187r = false;
            return;
        }
        ui3.z zVar = p0Var.f290177e;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                p0Var.f290187r = true;
                ui3.z.p(zVar, ui3.y.D1, null, 2, null);
                return;
            } else if (actionMasked != 5 && actionMasked != 6) {
                return;
            }
        }
        if (p0Var.f290187r) {
            ui3.z.p(zVar, ui3.y.E1, null, 2, null);
        } else {
            ui3.z.p(zVar, ui3.y.C1, null, 2, null);
        }
    }

    public final void b() {
        this.f290188s = k6.DEFAULT;
        qq4.q qVar = this.f290184o;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).b(k6.CROP_PHOTO, 2, null);
        }
    }

    public final void c(di5.l lVar) {
        yi3.h hVar = yi3.h.f437076a;
        q9 q9Var = this.f290180h;
        y7 y7VarB = q9Var != null ? q9Var.b() : null;
        kotlin.jvm.internal.o.d(y7VarB);
        hVar.n("KEY_ADD_EMOJI_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB).b()));
        q9 q9Var2 = this.f290180h;
        y7 y7VarB2 = q9Var2 != null ? q9Var2.b() : null;
        kotlin.jvm.internal.o.d(y7VarB2);
        hVar.n("KEY_ADD_TEXT_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB2).e()));
        q9 q9Var3 = this.f290180h;
        y7 y7VarB3 = q9Var3 != null ? q9Var3.b() : null;
        kotlin.jvm.internal.o.d(y7VarB3);
        hVar.n("KEY_ADD_DOODLE_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB3).a()));
        q9 q9Var4 = this.f290180h;
        y7 y7VarB4 = q9Var4 != null ? q9Var4.b() : null;
        kotlin.jvm.internal.o.d(y7VarB4);
        hVar.n("KEY_ADD_DOODLE_COLOR_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB4).d()));
        q9 q9Var5 = this.f290180h;
        y7 y7VarB5 = q9Var5 != null ? q9Var5.b() : null;
        kotlin.jvm.internal.o.d(y7VarB5);
        hVar.n("KEY_ADD_MOSAIC_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB5).c()));
        q9 q9Var6 = this.f290180h;
        y7 y7VarB6 = q9Var6 != null ? q9Var6.b() : null;
        kotlin.jvm.internal.o.d(y7VarB6);
        hVar.n("KEY_ROTATE_INT", Integer.valueOf(((fs4.n) y7VarB6).h() ? 1 : 0));
        qq4.q qVar = this.f290184o;
        hVar.n("KEY_ZOOM_IN_OUT_COUNT", Integer.valueOf(qVar != null ? ((qq4.n) qVar).f339145q : 0));
        hVar.n("KEY_AFTER_EDIT_INT", 1);
        yi3.j jVar = yi3.j.f437087a;
        int[] iArr = new int[3];
        q9 q9Var7 = this.f290180h;
        y7 y7VarB7 = q9Var7 != null ? q9Var7.b() : null;
        kotlin.jvm.internal.o.d(y7VarB7);
        iArr[0] = ((fs4.n) y7VarB7).b();
        q9 q9Var8 = this.f290180h;
        y7 y7VarB8 = q9Var8 != null ? q9Var8.b() : null;
        kotlin.jvm.internal.o.d(y7VarB8);
        iArr[1] = ((fs4.n) y7VarB8).e();
        iArr[2] = -1;
        jVar.h(iArr);
        jVar.j(1, 2L);
        q9 q9Var9 = this.f290180h;
        y7 y7VarB9 = q9Var9 != null ? q9Var9.b() : null;
        kotlin.jvm.internal.o.d(y7VarB9);
        boolean zG = ((fs4.n) y7VarB9).g();
        hVar.n("KEY_PHOTO_IS_EDITED_BOOLEAN", Boolean.valueOf(zG));
        if (zG) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 118L, 1L, false);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 127L, 1L, false);
        if (this.f290186q) {
            return;
        }
        Context context = this.f290185p;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        if (((Activity) context).isFinishing()) {
            return;
        }
        this.f290186q = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", "dofinish time: " + jElapsedRealtime + ' ' + zG, null);
        ArrayList arrayList = new ArrayList();
        qq4.q qVar2 = this.f290184o;
        if (qVar2 != null) {
            arrayList.addAll(((qq4.n) qVar2).i());
        }
        StringBuilder sb6 = new StringBuilder("doFinish: currentSelectedEmojiList size=");
        qq4.q qVar3 = this.f290184o;
        sb6.append(qVar3 != null ? Integer.valueOf(((ArrayList) ((qq4.n) qVar3).i()).size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", sb6.toString(), null);
        q9 q9Var10 = this.f290180h;
        if (q9Var10 != null) {
            q9Var10.g(new i0(jElapsedRealtime, this, arrayList, zG, lVar), true);
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        k6 k6Var = this.f290188s;
        k6 k6Var2 = k6.CROP_PHOTO;
        if (k6Var != k6Var2) {
            return false;
        }
        this.f290188s = k6.DEFAULT;
        qq4.q qVar = this.f290184o;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).b(k6Var2, 1, null);
        }
        return true;
    }

    @Override // ki3.r2
    public void release() {
        Object value = ((oh5.n) this.f290178f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((q9) value).f();
        Object value2 = ((oh5.n) this.f290179g).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((q9) value2).f();
        FrameLayout frameLayout = this.f290176d;
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
        qq4.q qVar = this.f290184o;
        if (qVar != null) {
            ((qq4.n) qVar).o();
        }
    }

    @Override // ki3.r2
    public void reset() {
        k6 k6Var = k6.DEFAULT;
        this.f290188s = k6Var;
        qq4.q qVar = this.f290184o;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).a(k6Var);
        }
        qq4.q qVar2 = this.f290184o;
        if (qVar2 != null) {
            new qq4.a((qq4.n) qVar2).b(k6Var, -1, null);
        }
    }
}
