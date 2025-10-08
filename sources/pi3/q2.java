package pi3;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlinx.coroutines.r3;
import vj.k6;
import vj.q9;
import vj.y7;

/* loaded from: classes3.dex */
public final class q2 extends ki3.a {
    public boolean A;
    public final int B;
    public boolean C;

    /* renamed from: f */
    public final ViewGroup f327648f;

    /* renamed from: g */
    public final oh5.g f327649g;

    /* renamed from: h */
    public final oh5.g f327650h;

    /* renamed from: i */
    public final oh5.g f327651i;

    /* renamed from: m */
    public final int f327652m;

    /* renamed from: n */
    public RecordConfigProvider f327653n;

    /* renamed from: o */
    public fn0.b f327654o;

    /* renamed from: p */
    public qq4.q f327655p;

    /* renamed from: q */
    public final oh5.g f327656q;

    /* renamed from: r */
    public final oh5.g f327657r;

    /* renamed from: s */
    public q9 f327658s;

    /* renamed from: t */
    public s65.v2 f327659t;

    /* renamed from: u */
    public float f327660u;

    /* renamed from: v */
    public int f327661v;

    /* renamed from: w */
    public boolean f327662w;

    /* renamed from: x */
    public final kotlinx.coroutines.x0 f327663x;

    /* renamed from: y */
    public kotlinx.coroutines.q2 f327664y;

    /* renamed from: z */
    public kotlinx.coroutines.q2 f327665z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(ui3.z status, ViewGroup parent) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f327648f = parent;
        this.f327649g = oh5.h.a(new p2(this));
        this.f327650h = oh5.h.a(new o2(this));
        this.f327651i = oh5.h.a(new u1(this));
        this.f327652m = is4.a.b(parent.getContext(), 24);
        this.f327656q = oh5.h.a(n2.f327628d);
        this.f327657r = oh5.h.a(v1.f327696d);
        this.f327660u = 1.0f;
        this.f327661v = -1;
        this.f327663x = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(r3.a(null, 1, null)));
        this.B = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_photo_edit_improve_min_safe_rotate, 5);
    }

    public static final void z(q2 q2Var, MotionEvent motionEvent) {
        q2Var.getClass();
        int actionMasked = motionEvent.getActionMasked();
        int i16 = q2Var.f327652m;
        if (actionMasked == 0) {
            q2Var.C = false;
            if (q2Var.B() && q2Var.A(motionEvent.getX(), motionEvent.getY())) {
                float f16 = i16;
                q2Var.C().setX(motionEvent.getX() - f16);
                q2Var.C().setY(motionEvent.getY() - f16);
                View viewC = q2Var.C();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewC, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoPreviewPlugin", "handleDispatch", "(Landroid/view/MotionEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewC.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewC, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoPreviewPlugin", "handleDispatch", "(Landroid/view/MotionEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                q2Var.C = true;
                q2Var.E().V3(1, false);
                if (q2Var.B()) {
                    if (!q2Var.A(motionEvent.getX(), motionEvent.getY())) {
                        if (q2Var.C().getVisibility() == 0) {
                            View viewC2 = q2Var.C();
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList2.add(4);
                            Collections.reverse(arrayList2);
                            ie0.a.d(viewC2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoPreviewPlugin", "handleDispatch", "(Landroid/view/MotionEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewC2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(viewC2, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoPreviewPlugin", "handleDispatch", "(Landroid/view/MotionEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            return;
                        }
                        return;
                    }
                    float f17 = i16;
                    q2Var.C().setX(motionEvent.getX() - f17);
                    q2Var.C().setY(motionEvent.getY() - f17);
                    if (q2Var.C().getVisibility() == 4) {
                        View viewC3 = q2Var.C();
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewC3, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoPreviewPlugin", "handleDispatch", "(Landroid/view/MotionEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewC3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewC3, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoPreviewPlugin", "handleDispatch", "(Landroid/view/MotionEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        return;
                    }
                    return;
                }
                return;
            }
            if (actionMasked != 5 && actionMasked != 6) {
                return;
            }
        }
        if (q2Var.B()) {
            View viewC4 = q2Var.C();
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(4);
            Collections.reverse(arrayList4);
            ie0.a.d(viewC4, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoPreviewPlugin", "handleDispatch", "(Landroid/view/MotionEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewC4, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoPreviewPlugin", "handleDispatch", "(Landroid/view/MotionEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (q2Var.C) {
            q2Var.E().V3(1, true);
        }
    }

    public final boolean A(float f16, float f17) {
        Rect rect;
        qq4.q qVar = this.f327655p;
        if (qVar != null && qVar != null && (rect = ((qq4.n) qVar).f339152x.f247723c) != null) {
            kotlin.jvm.internal.o.d(qVar);
            float[] fArrA = ((qq4.n) qVar).f339152x.a(f16, f17);
            if (rect.contains((int) fArrA[0], (int) fArrA[1])) {
                return true;
            }
        }
        return false;
    }

    public final boolean B() {
        if (E().E3(1)) {
            if (E().G3().f335863a == qe0.h.f335880f) {
                return true;
            }
        }
        return E().E3(5) && E().F3() == qe0.z0.f336004g;
    }

    public final View C() {
        return (View) ((oh5.n) this.f327651i).getValue();
    }

    public final FrameLayout D() {
        return (FrameLayout) this.f327650h.getValue();
    }

    public final qe0.u0 E() {
        return (qe0.u0) this.f327649g.getValue();
    }

    public final void F() {
        qq4.q qVar = this.f327655p;
        k6 k6Var = k6.DEFAULT;
        if (qVar != null) {
            new qq4.a((qq4.n) qVar).a(k6Var);
        }
        qq4.q qVar2 = this.f327655p;
        if (qVar2 != null) {
            new qq4.a((qq4.n) qVar2).b(k6Var, -1, null);
        }
    }

    public final void G() {
        yi3.h hVar = yi3.h.f437076a;
        q9 q9Var = this.f327658s;
        y7 y7VarB = q9Var != null ? q9Var.b() : null;
        kotlin.jvm.internal.o.d(y7VarB);
        hVar.n("KEY_ADD_EMOJI_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB).b()));
        q9 q9Var2 = this.f327658s;
        y7 y7VarB2 = q9Var2 != null ? q9Var2.b() : null;
        kotlin.jvm.internal.o.d(y7VarB2);
        hVar.n("KEY_ADD_TEXT_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB2).e()));
        q9 q9Var3 = this.f327658s;
        y7 y7VarB3 = q9Var3 != null ? q9Var3.b() : null;
        kotlin.jvm.internal.o.d(y7VarB3);
        hVar.n("KEY_ADD_DOODLE_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB3).a()));
        q9 q9Var4 = this.f327658s;
        y7 y7VarB4 = q9Var4 != null ? q9Var4.b() : null;
        kotlin.jvm.internal.o.d(y7VarB4);
        hVar.n("KEY_ADD_DOODLE_COLOR_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB4).d()));
        q9 q9Var5 = this.f327658s;
        y7 y7VarB5 = q9Var5 != null ? q9Var5.b() : null;
        kotlin.jvm.internal.o.d(y7VarB5);
        hVar.n("KEY_ADD_MOSAIC_COUNT_INT", Integer.valueOf(((fs4.n) y7VarB5).c()));
        q9 q9Var6 = this.f327658s;
        y7 y7VarB6 = q9Var6 != null ? q9Var6.b() : null;
        kotlin.jvm.internal.o.d(y7VarB6);
        hVar.n("KEY_ROTATE_INT", Integer.valueOf(((fs4.n) y7VarB6).h() ? 1 : 0));
        qq4.q qVar = this.f327655p;
        hVar.n("KEY_ZOOM_IN_OUT_COUNT", Integer.valueOf(qVar != null ? ((qq4.n) qVar).f339145q : 0));
        hVar.n("KEY_AFTER_EDIT_INT", 1);
        hVar.n("KEY_PEN_ERASER_WIDGET_COUNT", Integer.valueOf(E().f335962q));
        hVar.n("KEY_PEN_ERASER_TRACE_COUNT", Integer.valueOf(E().f335963r));
        hVar.n("KEY_MOSAIC_ERASER_WIDGET_COUNT", Integer.valueOf(E().f335964s));
        hVar.n("KEY_MOSAIC_ERASER_TRACE_COUNT", Integer.valueOf(E().f335965t));
    }

    @Override // ki3.r2
    public void onAttach() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "onAttach", null);
        kotlinx.coroutines.x0 x0Var = this.f327663x;
        this.f327664y = kotlinx.coroutines.l.d(x0Var, null, null, new d2(this, null), 3, null);
        this.f327665z = kotlinx.coroutines.l.d(x0Var, null, null, new g2(this, null), 3, null);
        qe0.u0 u0VarE = E();
        h2 h2Var = new h2(this);
        u0VarE.getClass();
        u0VarE.f335955g.observe(u0VarE.f335952d, h2Var);
        qe0.u0 u0VarE2 = E();
        i2 i2Var = new i2(this);
        u0VarE2.getClass();
        u0VarE2.f335956h.observe(u0VarE2.f335952d, i2Var);
        E().N3(6, new j2(this));
        E().N3(1, new k2(this));
        E().N3(5, new l2(this));
        E().N3(4, new m2(this));
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        qe0.o oVar = E().f335960o;
        boolean z16 = false;
        if ((oVar != null ? oVar.f335921a : 0) == 4) {
            qq4.q qVar = this.f327655p;
            z16 = true;
            if (qVar != null) {
                new qq4.a((qq4.n) qVar).b(k6.CROP_PHOTO, 1, null);
            }
            qe0.u0.S3(E(), 4, null, 2, null);
        }
        return z16;
    }

    @Override // ki3.r2
    public void onDetach() {
        kotlinx.coroutines.q2 q2Var = this.f327664y;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var2 = this.f327665z;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        F();
    }

    @Override // ki3.r2
    public void release() {
        kotlinx.coroutines.y0.e(this.f327663x, null, 1, null);
        qq4.q qVar = this.f327655p;
        if (qVar != null) {
            qq4.n nVar = (qq4.n) qVar;
            try {
                Iterator it = nVar.f339132d.iterator();
                while (it.hasNext()) {
                    ((gk.b) it.next()).y();
                }
                nVar.o();
            } catch (Exception unused) {
            }
        }
        Object value = ((oh5.n) this.f327656q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((q9) value).f();
        Object value2 = ((oh5.n) this.f327657r).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((q9) value2).f();
        D().removeAllViews();
        D().setVisibility(8);
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "initLogic", null);
    }
}
