package gk;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;
import rd5.t0;
import rd5.u0;

/* loaded from: classes13.dex */
public class u extends b {
    public final Rect A;
    public gf0.c B;
    public boolean C;
    public boolean D;
    public boolean E;
    public uj.c F;
    public d0 G;
    public final qe0.v H;
    public boolean I;

    /* renamed from: J */
    public boolean f247808J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public ValueAnimator U;
    public final Rect V;
    public int W;
    public boolean X;
    public boolean Y;

    /* renamed from: q */
    public final int f247809q;

    /* renamed from: r */
    public int f247810r;

    /* renamed from: s */
    public final int f247811s;

    /* renamed from: t */
    public final int f247812t;

    /* renamed from: u */
    public final Matrix f247813u;

    /* renamed from: v */
    public Rect f247814v;

    /* renamed from: w */
    public RectF f247815w;

    /* renamed from: x */
    public RectF f247816x;

    /* renamed from: y */
    public RectF f247817y;

    /* renamed from: z */
    public RectF f247818z;

    public u() {
        int dimension = (int) a3.f181964e.getDimension(R.dimen.po);
        this.f247809q = (int) a3.f181964e.getDimension(R.dimen.afj);
        this.f247810r = dimension;
        this.f247811s = (int) a3.f181964e.getDimension(R.dimen.x8);
        this.f247812t = (int) a3.f181964e.getDimension(R.dimen.sr);
        this.f247813u = new Matrix();
        this.A = new Rect();
        this.C = false;
        this.D = true;
        this.E = false;
        this.H = new qe0.v();
        this.I = false;
        this.f247808J = false;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = true;
        this.V = new Rect();
        this.W = 0;
        this.X = false;
        this.Y = false;
    }

    public static void F(u uVar, long j16, boolean z16, boolean z17) {
        ValueAnimator valueAnimator = uVar.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofInt("alpha", 0, 255), z16 ? PropertyValuesHolder.ofInt("bg_alpha", 282, 255) : z17 ? PropertyValuesHolder.ofInt("bg_alpha", 255, 255) : PropertyValuesHolder.ofInt("bg_alpha", 0, 255));
        uVar.U = valueAnimatorOfPropertyValuesHolder;
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new q(uVar));
        uVar.U.addListener(new r(uVar));
        uVar.U.setStartDelay(j16);
        uVar.U.setDuration(300L);
        uVar.U.start();
    }

    public static void G(u uVar) {
        d0 d0Var = uVar.G;
        if (d0Var != null) {
            d0Var.f247751e.C = true;
            m2.j("FixRatioCropHelper", "resetBoxClipRect", null);
            Rect rect = d0Var.f247750d;
            float fWidth = (rect.width() * 1.0f) / rect.height();
            if (((qq4.n) d0Var.f247751e.f247721a).f339134f == null) {
                m2.s("FixRatioCropHelper", "[resetBoxRect] getImageBitmap is null!", null);
            } else {
                float f16 = d0Var.f247749c;
                if (fWidth > f16) {
                    float fHeight = (rect.height() * f16) / 2.0f;
                    rect.set((int) (rect.centerX() - fHeight), rect.top, (int) (rect.centerX() + fHeight), rect.bottom);
                } else {
                    float fWidth2 = (rect.width() / f16) / 2.0f;
                    rect.set(rect.left, (int) (rect.centerY() - fWidth2), rect.right, (int) (rect.centerY() + fWidth2));
                }
            }
            float fMin = Math.min((d0Var.f247748b.width() * 1.0f) / d0Var.f247750d.width(), (d0Var.f247748b.height() * 1.0f) / d0Var.f247750d.height());
            float fCenterX = d0Var.f247748b.centerX();
            float fCenterY = d0Var.f247748b.centerY() - d0Var.f247750d.centerY();
            u0 u0Var = t0.f344539d;
            b0 b0Var = new b0(d0Var, fMin, fCenterX - d0Var.f247750d.centerX(), fCenterY);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(b0Var, 0L, false);
        }
    }

    @Override // gk.b
    public void A() {
        super.A();
        View actionBar = ((qq4.n) this.f247721a).f339129a.getActionBar();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(actionBar, arrayList.toArray(), "com/tencent/mm/artists/CropArtist", "onSelected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        actionBar.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(actionBar, "com/tencent/mm/artists/CropArtist", "onSelected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.V.setEmpty();
        if (d() == null) {
            m2.e("MicroMsg.CropArtist", "[onSelected] getCache is null!", null);
            return;
        }
        if (((ul.d) d()).T(true) <= 0) {
            gf0.c cVar = new gf0.c();
            cVar.f237898f.set(h());
            ((ul.d) d()).add(cVar);
            M();
            ((qq4.n) this.f247721a).f339129a.getBaseBoardView().f379541i = this.f247814v;
            ((qq4.n) this.f247721a).f339129a.getBaseBoardView().b(new m(this), 0.0f, false);
        } else {
            ul.d dVar = (ul.d) d();
            Stack stack = dVar.f373947d;
            gf0.c cVar2 = (stack == null || stack.size() <= 0) ? null : (gf0.c) dVar.f373947d.peek();
            if (cVar2 == null) {
                m2.e("MicroMsg.CropArtist", "item is null!!!", null);
                return;
            }
            this.f247814v.set(new Rect(cVar2.f237896d));
            ((qq4.n) this.f247721a).f339129a.getBaseBoardView().f379541i = cVar2.f237896d;
            try {
                ((ul.d) d()).add((gf0.c) cVar2.clone());
            } catch (CloneNotSupportedException e16) {
                m2.n("MicroMsg.CropArtist", e16, "", new Object[0]);
            }
            ((qq4.n) this.f247721a).f339129a.getBaseBoardView().b(new n(this), 0.0f, false);
        }
        if (this.Y) {
            this.F.f373352l = new o(this);
        }
        ((qq4.n) this.f247721a).f339129a.getBaseBoardView().setOneFingerMoveEnable(true);
    }

    @Override // gk.b
    public void B() {
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H() {
        /*
            r11 = this;
            java.lang.String r0 = "MicroMsg.CropArtist"
            java.lang.String r1 = "[cancel]"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            uj.c r0 = r11.F
            r0.a()
            android.animation.ValueAnimator r0 = r11.U
            if (r0 == 0) goto L14
            r0.cancel()
        L14:
            qq4.q r0 = r11.f247721a
            qq4.n r0 = (qq4.n) r0
            s65.h r0 = r0.f339129a
            v65.f r0 = r0.getBaseBoardView()
            qq4.q r1 = r11.f247721a
            qq4.n r1 = (qq4.n) r1
            s65.h r1 = r1.f339129a
            v65.f r1 = r1.getBaseBoardView()
            android.graphics.Rect r1 = r1.getRawBoardRect()
            r0.f379541i = r1
            ul.m r0 = r11.d()
            if (r0 == 0) goto L76
            ul.m r0 = r11.d()
            ul.d r0 = (ul.d) r0
            java.util.Stack r1 = r0.f373947d
            int r1 = r1.size()
            if (r1 > 0) goto L4b
            java.lang.String r0 = "MicroMsg.CropCache"
            java.lang.String r1 = "[pop]"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)
            r0 = r2
            goto L53
        L4b:
            java.util.Stack r0 = r0.f373947d
            java.lang.Object r0 = r0.pop()
            gf0.c r0 = (gf0.c) r0
        L53:
            if (r0 == 0) goto L76
            float r1 = r11.i()
            android.graphics.Matrix r3 = r0.f237898f
            float r3 = r11.j(r3)
            float r1 = r1 - r3
            android.graphics.Rect r0 = r0.f237897e
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L77
            qq4.q r3 = r11.f247721a
            qq4.n r3 = (qq4.n) r3
            s65.h r3 = r3.f339129a
            v65.f r3 = r3.getBaseBoardView()
            r3.j(r0)
            goto L77
        L76:
            r1 = 0
        L77:
            qq4.q r0 = r11.f247721a
            qq4.n r0 = (qq4.n) r0
            s65.h r0 = r0.f339129a
            v65.f r0 = r0.getBaseBoardView()
            r3 = 1
            r0.b(r2, r1, r3)
            qq4.q r0 = r11.f247721a
            qq4.n r0 = (qq4.n) r0
            s65.h r0 = r0.f339129a
            android.view.View r0 = r0.getActionBar()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            r10 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            r9.add(r1)
            java.util.Collections.reverse(r9)
            java.lang.Object[] r2 = r9.toArray()
            java.lang.String r3 = "com/tencent/mm/artists/CropArtist"
            java.lang.String r4 = "cancel"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            r1 = r0
            ie0.a.d(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r1 = r9.get(r10)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r0.setVisibility(r1)
            java.lang.String r2 = "com/tencent/mm/artists/CropArtist"
            java.lang.String r3 = "cancel"
            java.lang.String r4 = "()V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setVisibility"
            java.lang.String r7 = "(I)V"
            r1 = r0
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gk.u.H():void");
    }

    public void I() {
        m2.j("MicroMsg.CropArtist", "[doCrop]", null);
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (l() != null) {
            this.H.a();
            this.F.f373352l = null;
        }
        uj.c cVar = this.F;
        if (cVar.f373358a) {
            cVar.f373352l = null;
            J();
            return;
        }
        if (!cVar.f373359b) {
            cVar.a();
            this.F.b();
        }
        this.F.f373352l = new s(this);
    }

    public void J() {
        ((qq4.n) this.f247721a).f339129a.getBaseBoardView().f379541i = ((qq4.n) this.f247721a).f339129a.getBaseBoardView().getRawBoardRect();
        RectF rectF = new RectF(this.f247814v);
        Matrix matrix = new Matrix();
        h().invert(matrix);
        matrix.mapRect(rectF);
        Rect rect = new Rect();
        rectF.round(rect);
        ((qq4.n) this.f247721a).f339129a.getBaseBoardView().j(rect);
        gf0.c cVar = new gf0.c();
        cVar.f237896d = new Rect(this.f247814v);
        cVar.f237897e.set(rect);
        if (this.G != null) {
            ((qq4.n) this.f247721a).f339129a.getBaseBoardView().a();
            cVar.f237898f.set(h());
            if (d() != null) {
                ((ul.d) d()).clear();
                ((ul.d) d()).add(cVar);
            }
        } else {
            ((qq4.n) this.f247721a).f339129a.getBaseBoardView().b(new t(this, cVar), 0.0f, true);
        }
        View actionBar = ((qq4.n) this.f247721a).f339129a.getActionBar();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(actionBar, arrayList.toArray(), "com/tencent/mm/artists/CropArtist", "innerCrop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        actionBar.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(actionBar, "com/tencent/mm/artists/CropArtist", "innerCrop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final boolean K() {
        return this.L || this.f247808J || this.K || this.M;
    }

    public void L() {
        if (l() == null || this.B == null) {
            return;
        }
        h hVar = new h(this);
        qe0.v vVar = this.H;
        vVar.getClass();
        m2.j("MicroMsg.ImproveCropAniLineHelper", "launchDelayJob", null);
        vVar.a();
        vVar.f335967b = kotlinx.coroutines.l.d(vVar.f335966a, null, null, new qe0.u(vVar, hVar, null), 3, null);
    }

    public final void M() {
        if (((qq4.n) this.f247721a).f339134f == null) {
            m2.s("MicroMsg.CropArtist", "[resetBoxRect] getImageBitmap is null!", null);
            return;
        }
        float width = (((qq4.n) r0).f339134f.getWidth() * 1.0f) / ((qq4.n) this.f247721a).f339134f.getHeight();
        Rect rect = this.A;
        if (width < (rect.width() * 1.0f) / rect.height()) {
            int iWidth = (int) ((rect.width() - (rect.height() * width)) / 2.0f);
            this.f247814v.set(rect.left + iWidth, rect.top, rect.right - iWidth, rect.bottom);
        } else {
            int iHeight = (int) ((rect.height() - (rect.width() / width)) / 2.0f);
            this.f247814v.set(rect.left, rect.top + iHeight, rect.right, rect.bottom - iHeight);
        }
        N();
    }

    public void N() {
        int i16 = this.f247810r * 2;
        RectF rectF = this.f247817y;
        int i17 = this.f247814v.left;
        rectF.set(i17 - i16, r2.top - i16, i17 + i16, r2.bottom + i16);
        RectF rectF2 = this.f247815w;
        Rect rect = this.f247814v;
        float f16 = rect.left - i16;
        int i18 = rect.top;
        rectF2.set(f16, i18 - i16, rect.right + i16, i18 + i16);
        RectF rectF3 = this.f247818z;
        int i19 = this.f247814v.right;
        rectF3.set(i19 - i16, r2.top - i16, i19 + i16, r2.bottom + i16);
        RectF rectF4 = this.f247816x;
        Rect rect2 = this.f247814v;
        float f17 = rect2.left - i16;
        int i26 = rect2.bottom;
        rectF4.set(f17, i26 - i16, rect2.right + i16, i26 + i16);
    }

    public void O() {
        float fJ;
        m2.j("MicroMsg.CropArtist", "setCropItemByOutSideEdit", null);
        if (l() == null) {
            return;
        }
        ((qq4.n) this.f247721a).f339129a.getBaseBoardView().f379541i = ((qq4.n) this.f247721a).f339129a.getBaseBoardView().getRawBoardRect();
        if (d() == null) {
            fJ = 0.0f;
        } else {
            qe0.d dVarD = l().f335957i.d();
            if (dVarD == null) {
                h().set(((ul.d) d()).f373949f);
                M();
                RectF rectF = new RectF(this.f247814v);
                Matrix matrix = new Matrix();
                h().invert(matrix);
                matrix.mapRect(rectF);
                Rect rect = new Rect();
                rectF.round(rect);
                ((qq4.n) this.f247721a).f339129a.getBaseBoardView().j(rect);
                ((ul.d) d()).clear();
                fJ = 0.0f;
            } else {
                float f16 = l().f335957i.f335997j;
                gf0.c cVar = dVarD.f335853c;
                fJ = f16 - j(cVar.f237898f);
                Rect rect2 = cVar.f237897e;
                if (!rect2.isEmpty()) {
                    ((qq4.n) this.f247721a).f339129a.getBaseBoardView().j(rect2);
                }
                ((ul.d) d()).clear();
                ((ul.d) d()).add(cVar);
            }
        }
        ((qq4.n) this.f247721a).f339129a.getBaseBoardView().b(null, fJ, true);
    }

    @Override // gk.b
    public a m() {
        return a.CROP_PHOTO;
    }

    @Override // gk.b
    public boolean n() {
        if (d() == null) {
            return false;
        }
        return !((ul.d) d()).f373949f.equals(h());
    }

    @Override // gk.b
    public void s() {
        super.s();
        if (l() != null) {
            this.f247810r = this.f247809q;
        }
        Rect rect = this.A;
        if (rect.isEmpty()) {
            if (l() == null || l().f335957i.f336000m == 0) {
                int i16 = this.f247810r;
                rect.set(i16, i16 * 2, c().width() - this.f247810r, ((c().height() - this.f247811s) - this.f247812t) - (this.f247810r * 2));
            } else {
                int i17 = this.f247810r;
                rect.set(i17, (int) (i17 * 1.5d), c().width() - this.f247810r, (c().height() - l().f335957i.f336000m) - ((int) (this.f247810r * 1.5d)));
            }
        }
        m2.j("MicroMsg.CropArtist", "[onAlive] CROP_MAX_RECT:%s", rect);
        gf0.c cVar = null;
        if (d() == null) {
            m2.j("MicroMsg.CropArtist", "[onAlive] getCache is null", null);
            return;
        }
        ul.d dVar = (ul.d) d();
        Stack stack = dVar.f373947d;
        if (stack != null && stack.size() > 0) {
            cVar = (gf0.c) dVar.f373947d.peek();
        }
        if (cVar != null) {
            Rect rect2 = cVar.f237897e;
            if (!rect2.isEmpty()) {
                ((qq4.n) this.f247721a).f339129a.getBaseBoardView().j(rect2);
                float fJ = j(cVar.f237898f);
                m2.j("MicroMsg.CropArtist", "[onAlive] rotation:%s", Float.valueOf(fJ));
                h().postRotate(-fJ, rect2.centerX(), rect2.centerY());
            }
        }
        qq4.q qVar = this.f247721a;
        if (qVar != null) {
            float f16 = ((qq4.n) qVar).f339137i;
            if (f16 > 0.0f && this.G == null) {
                this.G = new d0(this, f16, this.f247814v);
            }
        }
        if (l() != null) {
            this.F.f373352l = new l(this);
        }
    }

    @Override // gk.b
    public void t(qq4.q qVar, Matrix matrix, Rect rect) {
        super.t(qVar, matrix, rect);
        this.f247814v = new Rect();
        this.f247816x = new RectF();
        this.f247815w = new RectF();
        this.f247817y = new RectF();
        this.f247818z = new RectF();
        this.B = new gf0.c(this.f247814v);
        this.F = new uj.c(this);
    }

    @Override // gk.b
    public void v() {
        super.v();
        this.G = null;
        if (l() != null) {
            this.H.a();
        }
    }

    @Override // gk.b
    public boolean w(MotionEvent motionEvent) {
        Rect rect;
        int i16;
        Rect rect2;
        int i17;
        int i18;
        if (!p()) {
            return false;
        }
        d0 d0Var = this.G;
        if (d0Var != null) {
            RectF curImageRect = ((qq4.n) d0Var.f247751e.f247721a).f339129a.getBaseBoardView().getCurImageRect();
            float f16 = curImageRect.top;
            float f17 = curImageRect.bottom;
            Rect rect3 = d0Var.f247750d;
            float f18 = f16 - (f17 - rect3.bottom);
            d0Var.f247757k = f18;
            float f19 = f17 + (rect3.top - f16);
            d0Var.f247758l = f19;
            float f26 = curImageRect.left;
            float f27 = curImageRect.right;
            float f28 = f26 - (f27 - rect3.right);
            d0Var.f247759m = f28;
            float f29 = f27 + (rect3.left - f26);
            d0Var.f247760n = f29;
            Rect rect4 = d0Var.f247748b;
            float f36 = rect4.right;
            if (f29 > f36) {
                d0Var.f247760n = f36;
            }
            float f37 = d0Var.f247747a;
            if (f28 < f37) {
                d0Var.f247759m = f37;
            }
            float f38 = rect4.bottom;
            if (f19 > f38) {
                d0Var.f247758l = f38;
            }
            if (f18 < f37) {
                d0Var.f247757k = f37;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                m2.j("FixRatioCropHelper", "ACTION_DOWN moveDirection :" + d0Var.f247752f, null);
                d0Var.f247753g = false;
                uj.c cVar = d0Var.f247751e.F;
                if (cVar != null) {
                    cVar.a();
                }
                if (d0Var.f247751e.f247816x.contains(motionEvent.getX(), motionEvent.getY())) {
                    d0Var.f247752f |= 8;
                }
                if (d0Var.f247751e.f247815w.contains(motionEvent.getX(), motionEvent.getY())) {
                    d0Var.f247752f |= 2;
                }
                if (d0Var.f247751e.f247817y.contains(motionEvent.getX(), motionEvent.getY())) {
                    d0Var.f247752f |= 1;
                }
                if (d0Var.f247751e.f247818z.contains(motionEvent.getX(), motionEvent.getY())) {
                    d0Var.f247752f = 4 | d0Var.f247752f;
                }
                d0Var.f247751e.N = false;
                if (d0Var.f247752f > 0) {
                    d0Var.f247753g = true;
                    d0Var.f247754h = motionEvent.getX();
                    d0Var.f247755i = motionEvent.getY();
                }
            } else if (actionMasked == 1) {
                float fWidth = (d0Var.f247748b.width() * 1.0f) / d0Var.f247750d.width();
                float fHeight = (d0Var.f247748b.height() * 1.0f) / d0Var.f247750d.height();
                if (fWidth >= fHeight) {
                    fWidth = fHeight;
                }
                float fCenterX = d0Var.f247748b.centerX();
                float fCenterY = d0Var.f247748b.centerY() - d0Var.f247750d.centerY();
                u0 u0Var = t0.f344539d;
                c0 c0Var = new c0(d0Var, fWidth, fCenterX - d0Var.f247750d.centerX(), fCenterY);
                long j16 = d0Var.f247753g ? 0L : 100L;
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.z(c0Var, j16, false);
                if (d0Var.f247752f > 0) {
                    d0Var.f247753g = true;
                } else {
                    d0Var.f247753g = false;
                }
                d0Var.f247752f = 0;
                d0Var.f247751e.r();
            } else if (actionMasked != 2) {
                if (actionMasked == 5) {
                    d0Var.f247752f = 0;
                    d0Var.f247753g = false;
                }
            } else if (d0Var.f247753g) {
                m2.j("FixRatioCropHelper", "ACTION_MOVE moveDirection :" + d0Var.f247752f + "mBoxRect\uff1a" + d0Var.f247750d + " originRect:" + d0Var.f247756j, null);
                d0Var.f247756j = new Rect(d0Var.f247750d);
                if (motionEvent.getPointerCount() != 1 || (i18 = d0Var.f247752f) <= 0) {
                    d0Var.f247753g = false;
                } else {
                    if (i18 == 1) {
                        m2.j("FixRatioCropHelper", "moveDirection: LEFT xDelta:" + (d0Var.f247754h - motionEvent.getX()), null);
                        Rect rect5 = d0Var.f247750d;
                        if (rect5.right >= rect5.left) {
                            d0Var.f((int) (d0Var.f247754h - motionEvent.getX()), d0Var.f247752f, d0Var.f247756j);
                        }
                    } else if (i18 == 2) {
                        Rect rect6 = d0Var.f247750d;
                        if (rect6.bottom >= rect6.top) {
                            d0Var.h((int) (d0Var.f247755i - motionEvent.getY()), d0Var.f247752f, d0Var.f247756j);
                        }
                    } else if (i18 == 3) {
                        Rect rect7 = d0Var.f247750d;
                        if (rect7.right >= rect7.left && rect7.bottom >= rect7.top) {
                            float y16 = d0Var.f247755i - motionEvent.getY();
                            float x16 = d0Var.f247754h - motionEvent.getX();
                            m2.j("FixRatioCropHelper", "moveDirection: " + d0Var.f247752f + " xDelta:" + x16 + " yDelta:" + y16, null);
                            if (Math.abs(y16) >= Math.abs(x16)) {
                                d0Var.h((int) y16, d0Var.f247752f, d0Var.f247756j);
                            } else {
                                d0Var.h((int) x16, d0Var.f247752f, d0Var.f247756j);
                            }
                        }
                    } else if (i18 == 4) {
                        Rect rect8 = d0Var.f247750d;
                        if (rect8.right >= rect8.left) {
                            m2.j("FixRatioCropHelper", "moveDirection: RIGHT xDelta:" + (motionEvent.getX() - d0Var.f247754h), null);
                            d0Var.g((int) (motionEvent.getX() - d0Var.f247754h), d0Var.f247752f, d0Var.f247756j);
                        }
                    } else if (i18 == 6) {
                        Rect rect9 = d0Var.f247750d;
                        if (rect9.right >= rect9.left && rect9.bottom >= rect9.top) {
                            float y17 = d0Var.f247755i - motionEvent.getY();
                            float x17 = motionEvent.getX() - d0Var.f247754h;
                            m2.j("FixRatioCropHelper", "moveDirection: " + d0Var.f247752f + " xDelta:" + x17 + " yDelta:" + y17, null);
                            if (Math.abs(y17) >= Math.abs(x17)) {
                                d0Var.g((int) y17, d0Var.f247752f, d0Var.f247756j);
                            } else {
                                d0Var.g((int) x17, d0Var.f247752f, d0Var.f247756j);
                            }
                        }
                    } else if (i18 == 12) {
                        Rect rect10 = d0Var.f247750d;
                        if (rect10.right >= rect10.left && rect10.bottom >= rect10.top) {
                            float y18 = motionEvent.getY() - d0Var.f247755i;
                            float x18 = motionEvent.getX() - d0Var.f247754h;
                            m2.j("FixRatioCropHelper", "moveDirection: " + d0Var.f247752f + " xDelta:" + x18 + " yDelta:" + y18, null);
                            if (Math.abs(y18) >= Math.abs(x18 / d0Var.f247749c)) {
                                m2.j("FixRatioCropHelper", "moveDirection: " + d0Var.f247752f + " yDelta:" + y18, null);
                                d0Var.e((int) y18, d0Var.f247752f, d0Var.f247756j);
                            } else {
                                m2.j("FixRatioCropHelper", "moveDirection: " + d0Var.f247752f + " xDelta:" + (x18 / d0Var.f247749c), null);
                                d0Var.e((int) (x18 / d0Var.f247749c), d0Var.f247752f, d0Var.f247756j);
                            }
                        }
                    } else if (i18 == 8) {
                        Rect rect11 = d0Var.f247750d;
                        if (rect11.bottom >= rect11.top) {
                            d0Var.e((int) (motionEvent.getY() - d0Var.f247755i), d0Var.f247752f, d0Var.f247756j);
                        }
                    } else if (i18 == 9) {
                        Rect rect12 = d0Var.f247750d;
                        if (rect12.right >= rect12.left && rect12.bottom >= rect12.top) {
                            float y19 = motionEvent.getY() - d0Var.f247755i;
                            float x19 = d0Var.f247754h - motionEvent.getX();
                            m2.j("FixRatioCropHelper", "moveDirection: " + d0Var.f247752f + " xDelta:" + x19 + " yDelta:" + y19, null);
                            if (Math.abs(y19) >= Math.abs(x19)) {
                                d0Var.f((int) y19, d0Var.f247752f, d0Var.f247756j);
                            } else {
                                d0Var.f((int) x19, d0Var.f247752f, d0Var.f247756j);
                            }
                        }
                    }
                    d0Var.f247751e.N();
                    d0Var.f247753g = true;
                    d0Var.f247751e.q();
                    d0Var.f247754h = motionEvent.getX();
                    d0Var.f247755i = motionEvent.getY();
                }
                d0Var.f247751e.E(motionEvent);
            }
            return d0Var.f247753g;
        }
        RectF curImageRect2 = ((qq4.n) this.f247721a).f339129a.getBaseBoardView().getCurImageRect();
        float f39 = curImageRect2.top;
        float f46 = curImageRect2.bottom;
        Rect rect13 = this.f247814v;
        float f47 = f39 - (f46 - rect13.bottom);
        this.Q = f47;
        float f48 = f46 + (rect13.top - f39);
        this.R = f48;
        float f49 = curImageRect2.left;
        float f56 = curImageRect2.right;
        float f57 = f49 - (f56 - rect13.right);
        this.S = f57;
        float f58 = f56 + (rect13.left - f49);
        this.T = f58;
        Rect rect14 = this.A;
        int i19 = rect14.right;
        if (f58 > i19) {
            this.T = i19;
        }
        int i26 = this.f247810r;
        if (f57 < i26) {
            this.S = i26;
        }
        int i27 = rect14.bottom;
        if (f48 > i27) {
            this.R = i27;
        }
        if (f47 < i26) {
            this.Q = i26;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            this.I = false;
            uj.c cVar2 = this.F;
            if (cVar2 != null) {
                cVar2.a();
            }
            if (this.f247816x.contains(motionEvent.getX(), motionEvent.getY())) {
                this.L = true;
            }
            if (this.f247815w.contains(motionEvent.getX(), motionEvent.getY())) {
                this.K = true;
            }
            if (this.f247817y.contains(motionEvent.getX(), motionEvent.getY())) {
                this.f247808J = true;
            }
            if (this.f247818z.contains(motionEvent.getX(), motionEvent.getY())) {
                this.M = true;
            }
            this.N = false;
            if (K()) {
                this.I = true;
                boolean z16 = this.L;
                if (z16 && this.f247808J) {
                    this.L = true;
                    this.f247808J = true;
                    this.K = false;
                    this.M = false;
                } else if (z16 && this.M) {
                    this.L = true;
                    this.f247808J = false;
                    this.K = false;
                    this.M = true;
                } else {
                    boolean z17 = this.K;
                    if (z17 && this.M) {
                        this.L = false;
                        this.f247808J = false;
                        this.K = true;
                        this.M = true;
                    } else if (z17 && this.M) {
                        this.L = false;
                        this.f247808J = false;
                        this.K = true;
                        this.M = true;
                    }
                }
                this.O = motionEvent.getX();
                this.P = motionEvent.getY();
            }
            if (l() != null) {
                i iVar = new i(this);
                qe0.v vVar = this.H;
                vVar.getClass();
                m2.j("MicroMsg.ImproveCropAniLineHelper", "doShowAni", null);
                vVar.a();
                if (!vVar.f335969d) {
                    ValueAnimator valueAnimator = vVar.f335968c;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    vVar.f335969d = true;
                    ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f));
                    vVar.f335968c = valueAnimatorOfPropertyValuesHolder;
                    if (valueAnimatorOfPropertyValuesHolder != null) {
                        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new qe0.q(iVar));
                    }
                    ValueAnimator valueAnimator2 = vVar.f335968c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.setDuration(300L);
                    }
                    ValueAnimator valueAnimator3 = vVar.f335968c;
                    if (valueAnimator3 != null) {
                        valueAnimator3.start();
                    }
                }
            }
        } else if (actionMasked2 == 1) {
            float fWidth2 = (this.A.width() * 1.0f) / this.f247814v.width();
            float fHeight2 = (this.A.height() * 1.0f) / this.f247814v.height();
            if (fWidth2 >= fHeight2) {
                fWidth2 = fHeight2;
            }
            float fCenterX2 = this.A.centerX();
            float fCenterY2 = this.A.centerY() - this.f247814v.centerY();
            u0 u0Var2 = t0.f344539d;
            p pVar = new p(this, fWidth2, fCenterX2 - this.f247814v.centerX(), fCenterY2);
            long j17 = this.I ? 0L : 100L;
            t0 t0Var2 = (t0) u0Var2;
            t0Var2.getClass();
            t0Var2.z(pVar, j17, false);
            if (K()) {
                this.I = true;
            } else {
                this.I = false;
            }
            this.L = false;
            this.f247808J = false;
            this.K = false;
            this.M = false;
            r();
        } else if (actionMasked2 == 2) {
            if (l() != null) {
                this.H.a();
            }
            if (this.I) {
                if (motionEvent.getPointerCount() == 1 && K()) {
                    if (this.M && (i17 = (rect2 = this.f247814v).right) >= rect2.left) {
                        if (i17 <= this.A.right) {
                            float x26 = motionEvent.getX() - this.O;
                            int i28 = this.A.right;
                            Rect rect15 = this.f247814v;
                            int i29 = rect15.right;
                            if (x26 > i28 - i29) {
                                rect15.right = i28;
                            } else {
                                rect15.right = (int) (i29 + (motionEvent.getX() - this.O));
                            }
                        }
                        Rect rect16 = this.f247814v;
                        int i36 = rect16.right;
                        int i37 = rect16.left;
                        int i38 = this.f247810r;
                        if (i36 < (i38 * 2) + i37) {
                            rect16.right = i37 + (i38 * 2);
                        }
                        int i39 = rect16.right;
                        int i46 = this.A.right;
                        if (i39 > i46) {
                            rect16.right = i46;
                        }
                        float f59 = curImageRect2.right;
                        if (((int) f59) <= ((int) this.T) && ((int) f59) <= rect16.right) {
                            if (motionEvent.getX() - this.O > this.T - curImageRect2.right) {
                                h().postTranslate(this.T - curImageRect2.right, 0.0f);
                            } else {
                                h().postTranslate(motionEvent.getX() - this.O, 0.0f);
                            }
                        }
                        if (this.f247814v.width() > curImageRect2.width()) {
                            if (this.f247814v.right < this.A.right) {
                                float fWidth3 = r2.width() / curImageRect2.width();
                                Matrix matrixH = h();
                                Rect rect17 = this.f247814v;
                                matrixH.postScale(fWidth3, fWidth3, rect17.left, rect17.centerY());
                            }
                        }
                    }
                    if (this.f247808J) {
                        Rect rect18 = this.f247814v;
                        int i47 = rect18.right;
                        int i48 = rect18.left;
                        if (i47 >= i48) {
                            if (i48 >= this.A.left) {
                                float x27 = this.O - motionEvent.getX();
                                Rect rect19 = this.f247814v;
                                int i49 = rect19.left;
                                int i56 = this.A.left;
                                if (x27 > i49 - i56) {
                                    rect19.left = i56;
                                } else {
                                    rect19.left = (int) (i49 - (this.O - motionEvent.getX()));
                                }
                            }
                            Rect rect20 = this.f247814v;
                            int i57 = rect20.left;
                            int i58 = rect20.right;
                            int i59 = this.f247810r;
                            if (i57 > i58 - (i59 * 2)) {
                                rect20.left = i58 - (i59 * 2);
                            }
                            int i66 = rect20.left;
                            int i67 = this.A.left;
                            if (i66 < i67) {
                                rect20.left = i67;
                            }
                            float f66 = curImageRect2.left;
                            if (((int) f66) >= ((int) this.S) && ((int) f66) >= rect20.left) {
                                if (this.O - motionEvent.getX() > curImageRect2.left - this.S) {
                                    h().postTranslate(this.S - curImageRect2.left, 0.0f);
                                } else {
                                    h().postTranslate(motionEvent.getX() - this.O, 0.0f);
                                }
                            }
                            if (this.f247814v.width() > curImageRect2.width()) {
                                if (this.f247814v.left > this.A.left) {
                                    float fWidth4 = r2.width() / curImageRect2.width();
                                    Matrix matrixH2 = h();
                                    Rect rect21 = this.f247814v;
                                    matrixH2.postScale(fWidth4, fWidth4, rect21.right, rect21.centerY());
                                }
                            }
                        }
                    }
                    if (this.K) {
                        Rect rect22 = this.f247814v;
                        int i68 = rect22.bottom;
                        int i69 = rect22.top;
                        if (i68 >= i69) {
                            if (i69 >= this.A.top) {
                                float y26 = this.P - motionEvent.getY();
                                Rect rect23 = this.f247814v;
                                int i76 = rect23.top;
                                int i77 = this.A.top;
                                if (y26 > i76 - i77) {
                                    rect23.top = i77;
                                } else {
                                    rect23.top = (int) (i76 - (this.P - motionEvent.getY()));
                                }
                            }
                            Rect rect24 = this.f247814v;
                            int i78 = rect24.top;
                            int i79 = rect24.bottom;
                            int i86 = this.f247810r;
                            if (i78 > i79 - (i86 * 2)) {
                                rect24.top = i79 - (i86 * 2);
                            }
                            int i87 = rect24.top;
                            int i88 = this.A.top;
                            if (i87 < i88) {
                                rect24.top = i88;
                            }
                            float f67 = curImageRect2.top;
                            if (((int) f67) >= ((int) this.Q) && ((int) f67) >= rect24.top) {
                                if (this.P - motionEvent.getY() > curImageRect2.top - this.Q) {
                                    h().postTranslate(0.0f, this.Q - curImageRect2.top);
                                } else {
                                    h().postTranslate(0.0f, motionEvent.getY() - this.P);
                                }
                            }
                            if (this.f247814v.height() > curImageRect2.height()) {
                                if (this.f247814v.top > this.A.top) {
                                    float fHeight3 = r2.height() / curImageRect2.height();
                                    h().postScale(fHeight3, fHeight3, this.f247814v.centerX(), this.f247814v.bottom);
                                }
                            }
                        }
                    }
                    if (this.L && (i16 = (rect = this.f247814v).bottom) >= rect.top) {
                        if (i16 <= this.A.bottom) {
                            float y27 = motionEvent.getY() - this.P;
                            int i89 = this.A.bottom;
                            Rect rect25 = this.f247814v;
                            int i96 = rect25.bottom;
                            if (y27 > i89 - i96) {
                                rect25.bottom = i89;
                            } else {
                                rect25.bottom = (int) (i96 + (motionEvent.getY() - this.P));
                            }
                        }
                        Rect rect26 = this.f247814v;
                        int i97 = rect26.bottom;
                        int i98 = rect26.top;
                        int i99 = this.f247810r;
                        if (i97 < (i99 * 2) + i98) {
                            rect26.bottom = i98 + (i99 * 2);
                        }
                        int i100 = rect26.bottom;
                        int i101 = this.A.bottom;
                        if (i100 > i101) {
                            rect26.bottom = i101;
                        }
                        float f68 = curImageRect2.bottom;
                        if (((int) f68) <= ((int) this.R) && ((int) f68) <= rect26.bottom) {
                            if (motionEvent.getY() - this.P > this.R - curImageRect2.bottom) {
                                h().postTranslate(0.0f, this.R - curImageRect2.bottom);
                            } else {
                                h().postTranslate(0.0f, motionEvent.getY() - this.P);
                            }
                        }
                        if (this.f247814v.height() > curImageRect2.height()) {
                            if (this.f247814v.bottom < this.A.bottom) {
                                float fHeight4 = r2.height() / curImageRect2.height();
                                h().postScale(fHeight4, fHeight4, this.f247814v.centerX(), this.f247814v.top);
                            }
                        }
                    }
                    N();
                    this.I = true;
                    q();
                    this.O = motionEvent.getX();
                    this.P = motionEvent.getY();
                } else {
                    this.I = false;
                }
                E(motionEvent);
                if (l() != null) {
                    l().L3();
                }
            }
        } else if (actionMasked2 == 5) {
            this.L = false;
            this.f247808J = false;
            this.K = false;
            this.M = false;
            this.I = false;
        }
        return this.I;
    }

    @Override // gk.b
    public void x(Canvas canvas) {
        if (this.E) {
            canvas.setMatrix(this.f247813u);
        } else {
            canvas.setMatrix(null);
        }
        gf0.c cVar = this.B;
        boolean z16 = this.N;
        boolean z17 = this.C;
        boolean z18 = this.D;
        boolean z19 = ((qq4.n) this.f247721a).f339138j;
        if (cVar.f237896d == null) {
            m2.e("MicroMsg.CropItem", "[draw] mBoxRect is null!", null);
            return;
        }
        if (z16) {
            canvas.save();
            canvas.clipRect(cVar.f237896d, Region.Op.DIFFERENCE);
            canvas.drawPaint(gf0.c.f237892r);
            canvas.restore();
        }
        if (z17) {
            Rect rect = cVar.f237896d;
            Rect rect2 = gf0.c.f237895u;
            boolean zEquals = rect2.equals(rect);
            Path path = gf0.c.f237889o;
            Path path2 = gf0.c.f237888n;
            Paint paint = gf0.c.f237893s;
            if (!zEquals || z19) {
                path.reset();
                Rect rect3 = cVar.f237896d;
                path.moveTo(rect3.left, rect3.top);
                Rect rect4 = cVar.f237896d;
                path.lineTo(rect4.right, rect4.top);
                Rect rect5 = cVar.f237896d;
                path.lineTo(rect5.right, rect5.bottom);
                Rect rect6 = cVar.f237896d;
                path.lineTo(rect6.left, rect6.bottom);
                path.close();
                if (z18) {
                    paint.setAlpha(cVar.f237899g);
                } else {
                    paint.setAlpha(0);
                }
                path2.reset();
                for (int i16 = 1; i16 < 3; i16++) {
                    Rect rect7 = cVar.f237896d;
                    path2.moveTo(rect7.left + ((rect7.width() / 3) * i16), cVar.f237896d.top);
                    Rect rect8 = cVar.f237896d;
                    path2.lineTo(rect8.left + ((rect8.width() / 3) * i16), cVar.f237896d.bottom);
                    Rect rect9 = cVar.f237896d;
                    path2.moveTo(rect9.left, rect9.top + ((rect9.height() / 3) * i16));
                    Rect rect10 = cVar.f237896d;
                    path2.lineTo(rect10.right, rect10.top + ((rect10.height() / 3) * i16));
                }
            }
            Rect rect11 = cVar.f237896d;
            canvas.drawRect(rect11.left, rect11.top, rect11.right, rect11.bottom, gf0.c.f237891q);
            canvas.drawPath(path2, paint);
            canvas.drawPath(path, gf0.c.f237890p);
            float f16 = cVar.f237896d.left;
            float f17 = gf0.c.f237886i;
            float f18 = f17 / 2.0f;
            float f19 = r0.top - f18;
            float f26 = gf0.c.f237887m;
            Paint paint2 = gf0.c.f237894t;
            canvas.drawLine(f16 - f17, f19, f16 + f26, f19, paint2);
            float f27 = cVar.f237896d.right;
            float f28 = r0.top - f18;
            canvas.drawLine((f27 - f26) + f18, f28, f27 + f17, f28, paint2);
            float f29 = r0.left - f18;
            float f36 = cVar.f237896d.top;
            canvas.drawLine(f29, f36 - f18, f29, f36 + f26, paint2);
            float f37 = r0.left - f18;
            float f38 = cVar.f237896d.bottom;
            canvas.drawLine(f37, (f38 - f26) + f18, f37, f38 + f18, paint2);
            float f39 = r0.right + f18;
            float f46 = cVar.f237896d.top;
            canvas.drawLine(f39, f46, f39, f46 + f26, paint2);
            float f47 = r0.right + f18;
            float f48 = cVar.f237896d.bottom;
            canvas.drawLine(f47, (f48 - f26) + f18, f47, f48 + f18, paint2);
            float f49 = cVar.f237896d.left;
            float f56 = r0.bottom + f18;
            canvas.drawLine(f49 - f17, f56, f49 + f26, f56, paint2);
            float f57 = cVar.f237896d.right;
            float f58 = r0.bottom + f18;
            canvas.drawLine(f57 - f26, f58, f57 + f17, f58, paint2);
            if (rect2.equals(cVar.f237896d)) {
                return;
            }
            rect2.set(cVar.f237896d);
        }
    }

    @Override // gk.b
    public void z(String str) {
    }
}
