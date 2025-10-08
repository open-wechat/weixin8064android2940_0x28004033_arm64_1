package gk;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.TextModeSelectView;
import com.tencent.mm.view.footer.SelectColorBar;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.ListIterator;
import nt0.p2;
import qe0.n0;
import qe0.u0;
import qe0.v0;
import vj.p9;

/* loaded from: classes13.dex */
public class z extends b {
    public Paint D;
    public lh0.a I;
    public int L;

    /* renamed from: s */
    public Runnable f247840s;

    /* renamed from: q */
    public final Handler f247838q = new Handler(Looper.getMainLooper());

    /* renamed from: r */
    public volatile boolean f247839r = false;

    /* renamed from: t */
    public final Rect f247841t = new Rect();

    /* renamed from: u */
    public final Rect f247842u = new Rect();

    /* renamed from: v */
    public boolean f247843v = false;

    /* renamed from: w */
    public boolean f247844w = false;

    /* renamed from: x */
    public boolean f247845x = false;

    /* renamed from: y */
    public float f247846y = 0.0f;

    /* renamed from: z */
    public float f247847z = 0.0f;
    public int A = 0;
    public int B = 0;
    public boolean C = false;
    public boolean E = false;
    public boolean F = false;
    public boolean G = false;
    public final uj.l H = new uj.l(this);

    /* renamed from: J */
    public boolean f247837J = false;
    public boolean K = false;
    public final v0 M = new v0();
    public final Matrix N = new Matrix();
    public boolean O = false;

    @Override // gk.b
    public void B() {
        D(true);
    }

    public final int F(int i16, int i17, int[] iArr, int i18, int i19) {
        if (i16 <= 0 || i16 > 90 || i19 == 0) {
            return -1;
        }
        int iMax = Math.max(iArr[0], iArr[1]);
        if (i17 >= Math.min(iArr[0], iArr[1]) && i17 <= iMax) {
            return (iArr[0] + iArr[1]) / 2;
        }
        iArr[0] = iArr[0] + i18;
        iArr[1] = iArr[1] + i18;
        return F(i16, i17, iArr, i18, i19 - i18);
    }

    public float[] G() {
        Rect rectC = c();
        return a(rectC.centerX(), rectC.centerY());
    }

    public void H(p2 p2Var) {
        qq4.p pVar = ((qq4.n) this.f247721a).f339144p;
        if (pVar != null) {
            ((hk3.e) pVar).a(p2Var, ((ul.g) d()).g());
        }
    }

    public void I(gf0.h hVar) {
        lh0.a aVar = this.I;
        if (aVar != null) {
            final qq4.h hVar2 = (qq4.h) aVar;
            qq4.n nVar = hVar2.f339117d;
            EditText editText = (EditText) nVar.f339129a.getTextEditView().findViewById(R.id.o4a);
            editText.setTag(hVar);
            qq4.m mVar = nVar.f339148t;
            if (mVar != null && (hVar instanceof gf0.p) && mVar.c((gf0.p) hVar)) {
                return;
            }
            gf0.q qVarA = hVar.a();
            editText.setText(qVarA.f237968e);
            TextModeSelectView textModeSelectView = (TextModeSelectView) nVar.f339129a.findViewById(R.id.agw);
            SelectColorBar selectColorBar = (SelectColorBar) nVar.f339129a.findViewById(R.id.mii);
            int i16 = qVarA.f237965b;
            if (i16 != 0) {
                textModeSelectView.setTag(Integer.valueOf(i16));
                textModeSelectView.setMode(3);
            } else if (qVarA.f237966c) {
                textModeSelectView.setMode(2);
            } else {
                textModeSelectView.setMode(1);
            }
            int curMode = textModeSelectView.getCurMode();
            int i17 = qVarA.f237964a;
            if (curMode == 3) {
                selectColorBar.setSelectColor(i16);
            } else {
                selectColorBar.setSelectColor(i17);
            }
            editText.setTextColor(i17);
            editText.setTag(hVar);
            nVar.x(true);
            if (nVar.f339130b.f383232a == p9.VIDEO_COVER && (nVar.e() instanceof MMActivity)) {
                nVar.f339129a.getTextEditView().post(new Runnable() { // from class: qq4.h$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        n nVar2 = hVar2.f339117d;
                        nVar2.f339129a.getTextEditView().requestFocus();
                        ((MMActivity) nVar2.e()).showVKB();
                    }
                });
            }
            if (nVar.f339130b.f383232a == p9.LIVE_STICKER && (nVar.e() instanceof MMActivity)) {
                nVar.f339129a.getTextEditView().requestFocus();
                nVar.f339129a.getTextEditView().postDelayed(new Runnable() { // from class: qq4.h$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        h hVar3 = hVar2;
                        hVar3.getClass();
                        m2.j("MicroMsg.DrawingPresenter", "onTextChange: showVKB", null);
                        ((MMActivity) hVar3.f339117d.e()).showVKB();
                    }
                }, 350L);
            }
        }
    }

    public boolean J(gf0.f fVar, MotionEvent motionEvent, Rect rect, float f16) {
        if (fVar == null || !fVar.u()) {
            return false;
        }
        return rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    public gf0.f K(Context context, Matrix matrix, String str, Rect rect, Rect rect2, SpannableString spannableString, int i16, int i17, String str2) {
        return new gf0.p(context, matrix, str, rect, rect2, spannableString, i16, i17, str2);
    }

    public gf0.f L(String str) {
        ul.g gVar = (ul.g) d();
        if (gVar == null) {
            m2.s("MicroMsg.EmojiAndTextArtist", "cache is null!", null);
            return null;
        }
        ListIterator listIteratorF = gVar.f();
        while (listIteratorF.hasPrevious()) {
            gf0.f fVar = (gf0.f) listIteratorF.previous();
            if (fVar.s().equals(str)) {
                return fVar;
            }
        }
        return null;
    }

    public final void M() {
        if (this.D == null) {
            Paint paint = new Paint();
            this.D = paint;
            paint.setColor(a3.a(R.color.ta));
            this.D.setStrokeWidth(5.0f);
            this.D.setStyle(Paint.Style.STROKE);
            this.D.setPathEffect(new DashPathEffect(new float[]{10.0f, 10.0f}, 0.0f));
        }
    }

    public final gf0.f N(float f16, float f17) {
        if (d() == null) {
            m2.e("MicroMsg.EmojiAndTextArtist", "[isContainsItem] getCache is null!", null);
            return null;
        }
        ListIterator listIteratorF = ((ul.g) d()).f();
        float[] fArrA = a(f16, f17);
        while (listIteratorF.hasPrevious()) {
            gf0.f fVar = (gf0.f) listIteratorF.previous();
            if (fVar.f237925r) {
                float f18 = fArrA[0];
                float f19 = fArrA[1];
                boolean z16 = this.K;
                fVar.t(new Rect(), z16);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new PointF(r10.left, r10.top));
                arrayList.add(new PointF(r10.right, r10.top));
                arrayList.add(new PointF(r10.right, r10.bottom));
                arrayList.add(new PointF(r10.left, r10.bottom));
                gf0.e eVar = new gf0.e(fVar, arrayList);
                int i16 = eVar.f237913c;
                int i17 = i16 - 1;
                boolean z17 = false;
                for (int i18 = 0; i18 < i16; i18++) {
                    float[] fArr = eVar.f237912b;
                    float f26 = fArr[i18];
                    if ((f26 < f19 && fArr[i17] >= f19) || (fArr[i17] < f19 && f26 >= f19)) {
                        float[] fArr2 = eVar.f237911a;
                        float f27 = fArr2[i18];
                        if (f27 + (((f19 - f26) / (fArr[i17] - f26)) * (fArr2[i17] - f27)) < f18) {
                            z17 = !z17;
                        }
                    }
                    i17 = i18;
                }
                if (z17) {
                    return fVar;
                }
            }
        }
        return null;
    }

    public void O() {
        if (this.f247840s != null) {
            this.f247838q.removeCallbacksAndMessages(null);
        }
        if (this.f247839r) {
            m2.s("MicroMsg.EmojiAndTextArtist", "[registerFocusTask] isTimerCancel=true", null);
            return;
        }
        y yVar = new y(this);
        this.f247840s = yVar;
        this.f247838q.postDelayed(yVar, 1500L);
    }

    public gf0.f P() {
        ul.g gVar = (ul.g) d();
        gf0.f fVar = null;
        if (gVar == null) {
            return null;
        }
        ListIterator listIteratorF = gVar.f();
        while (listIteratorF.hasPrevious()) {
            gf0.f fVar2 = (gf0.f) listIteratorF.previous();
            if (fVar2.u()) {
                fVar = fVar2;
            }
            fVar2.y(false);
        }
        return fVar;
    }

    public void Q(gf0.f fVar, float f16) {
        fVar.f237922o = f16;
    }

    public void R() {
        if (this.f247840s != null) {
            this.f247838q.removeCallbacksAndMessages(null);
            this.f247840s = null;
        }
    }

    public void S(boolean z16, boolean z17, String str) {
        m2.j("MicroMsg.EmojiAndTextArtist", "undoAndShowByEditId lastEditId:%s isRemove: %b\uff0cisEdit: %b", str, Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (!z16) {
            ((ul.g) d()).h(str);
            ((ul.g) d()).z0();
        }
        ((qq4.n) this.f247721a).f339129a.removeCallbacks(this.f247730j);
        s65.h hVar = ((qq4.n) this.f247721a).f339129a;
        x xVar = new x(this, z17, z16, str);
        this.f247730j = xVar;
        hVar.postDelayed(xVar, 66L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void T(gf0.f fVar, boolean z16, float f16, boolean z17, int i16) {
        if (fVar instanceof gf0.h) {
            gf0.h hVar = (gf0.h) fVar;
            hVar.c(z16);
            hVar.d(z17);
            hVar.b(i16);
            if (f16 != 0.0f) {
                hVar.setTextSize(f16);
            }
        }
    }

    @Override // gk.b
    public a m() {
        return a.EMOJI_AND_TEXT;
    }

    @Override // gk.b
    public void s() {
        super.s();
        int dimension = (int) a3.f181964e.getDimension(R.dimen.a94);
        int dimension2 = (int) a3.f181964e.getDimension(R.dimen.a95);
        int iC = nk.c(((qq4.n) this.f247721a).f339129a.getContext());
        this.f247841t.set((c().width() - dimension2) / 2, (c().height() - dimension) - iC, (c().width() + dimension2) / 2, c().height() - iC);
        if (this.f247839r) {
            m2.j("MicroMsg.EmojiAndTextArtist", "onAlive: isTimerCancel=%s", Boolean.valueOf(this.f247839r));
            this.f247838q.removeCallbacksAndMessages(null);
        }
        M();
        if (l() != null) {
            this.M.f335971b = l();
        }
    }

    @Override // gk.b
    public void v() {
        super.v();
        this.f247839r = true;
        R();
        this.f247838q.removeCallbacksAndMessages(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gk.b
    public boolean w(MotionEvent motionEvent) {
        gf0.f fVarG;
        lh0.a aVar;
        boolean zContains;
        int i16;
        int i17;
        String str;
        int degrees;
        float f16;
        gf0.f fVarG2;
        lh0.a aVar2;
        if (motionEvent.getAction() == 3) {
            super.w(motionEvent);
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            Rect rect = this.f247841t;
            v0 v0Var = this.M;
            if (actionMasked == 1) {
                if (!(this.f247726f && this.f247725e)) {
                    m2.e("MicroMsg.EmojiAndTextArtist", "[ACTION_UP] is not alive!", null);
                    return false;
                }
                if (d() == null) {
                    m2.e("MicroMsg.EmojiAndTextArtist", "[getCache] is null!", null);
                    return false;
                }
                gf0.f fVarG3 = ((ul.g) d()).g();
                if (fVarG3 != 0) {
                    if (this.G) {
                        Rect rect2 = this.f247842u;
                        fVarG3.t(rect2, false);
                        zContains = this.f247724d.contains(rect2);
                    } else {
                        Rect rect3 = this.f247724d;
                        PointF pointF = fVarG3.f237920m;
                        zContains = rect3.contains((int) pointF.x, (int) pointF.y);
                    }
                    boolean z16 = !zContains;
                    if (!this.f247844w) {
                        H(p2.f314408u);
                    }
                    if (z16) {
                        uj.l lVar = this.H;
                        lVar.f373358a = true;
                        PointF pointF2 = fVarG3.f237926s;
                        float f17 = pointF2.x;
                        PointF pointF3 = fVarG3.f237920m;
                        lVar.f373375f = f17 - pointF3.x;
                        lVar.f373376g = pointF2.y - pointF3.y;
                        lVar.f373374e = fVarG3.s();
                        if (lVar.f373358a) {
                            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("deltaY", 0.0f, lVar.f373376g), PropertyValuesHolder.ofFloat("deltaX", 0.0f, lVar.f373375f));
                            lVar.f373373d = valueAnimatorOfPropertyValuesHolder;
                            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new uj.j(lVar));
                            lVar.f373373d.addListener(new uj.k(lVar));
                            lVar.f373373d.setInterpolator(new LinearInterpolator());
                            lVar.f373373d.setDuration(100L);
                            lVar.f373373d.start();
                        }
                    }
                    float f18 = fVarG3.f237922o;
                    float f19 = this.f247847z;
                    if (f18 != f19 && f19 != 0.0f) {
                        H(p2.f314400m);
                    }
                    if (fVarG3.f237921n != this.B) {
                        H(p2.f314399i);
                    }
                    int i18 = this.L;
                    int[] iArr = {-i18, i18};
                    int i19 = fVarG3.f237921n;
                    if (i19 < 0) {
                        i17 = -360;
                        i16 = -90;
                    } else {
                        i16 = 90;
                        i17 = 360;
                    }
                    int iF = F(i18, i19, iArr, i16, i17);
                    if (iF != -1) {
                        uj.e eVar = new uj.e(this);
                        eVar.f373358a = true;
                        float f26 = fVarG3.f237921n;
                        float f27 = iF;
                        String itemId = fVarG3.s();
                        kotlin.jvm.internal.o.g(itemId, "itemId");
                        float[] fArr = eVar.f373357f;
                        fArr[0] = f26;
                        fArr[1] = f27;
                        eVar.f373356e = itemId;
                        if (eVar.f373358a) {
                            ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("rotation", f26, f27));
                            eVar.f373355d = valueAnimatorOfPropertyValuesHolder2;
                            if (valueAnimatorOfPropertyValuesHolder2 != null) {
                                valueAnimatorOfPropertyValuesHolder2.addUpdateListener(new uj.d(eVar));
                            }
                            ValueAnimator valueAnimator = eVar.f373355d;
                            if (valueAnimator != null) {
                                valueAnimator.setInterpolator(new LinearInterpolator());
                            }
                            ValueAnimator valueAnimator2 = eVar.f373355d;
                            if (valueAnimator2 != null) {
                                valueAnimator2.setDuration(100L);
                            }
                            ValueAnimator valueAnimator3 = eVar.f373355d;
                            if (valueAnimator3 != null) {
                                valueAnimator3.start();
                            }
                        }
                    }
                    if (fVarG3 instanceof gf0.h) {
                        gf0.h hVar = (gf0.h) fVarG3;
                        if (hVar.e()) {
                            if (fVarG3.u() && fVarG3.f237929v) {
                                I(hVar);
                            } else if (fVarG3.u()) {
                                fVarG3.f237929v = true;
                            }
                        }
                    }
                    PointF pointF4 = fVarG3.f237920m;
                    float[] fArr2 = {pointF4.x, pointF4.y};
                    this.f247722b.mapPoints(fArr2);
                    m2.j("MicroMsg.EmojiAndTextArtist", "mRubbishRect:%s pointF:%s isHasMove: %b isHasRotate: %b", rect, Float.valueOf(fArr2[1]), Boolean.valueOf(this.f247844w), Boolean.valueOf(this.f247845x));
                    if (J(fVarG3, motionEvent, rect, fArr2[1])) {
                        if (this.f247843v && this.I != null) {
                            gf0.f fVar = (gf0.f) ((ul.g) d()).f373956d.pop();
                            m2.j("MicroMsg.EmojiAndTextCache", "pop item %s", fVar);
                            H(p2.f314398h);
                            if (l() != null) {
                                l().Q3(fVar, qe0.p.f335926e);
                            }
                        }
                    } else if (this.f247844w || this.f247845x) {
                        m2.j("MicroMsg.EmojiAndTextArtist", "isChange to add new editData", null);
                        if (this.f247845x) {
                            int iB = v0Var.b();
                            if (v0Var.b() != -1) {
                                m2.j("MicroMsg.EmojiAndTextArtist", "is need to fix rotation %d", Integer.valueOf(iB));
                                fVarG3.f237921n = iB;
                                q();
                            }
                        }
                        if (l() != null) {
                            fVarG3.f237931x = l().Q3(fVarG3.clone(), qe0.p.f335927f);
                        }
                    }
                }
                O();
                if (this.f247844w && (aVar = this.I) != null) {
                    qq4.n nVar = ((qq4.h) aVar).f339117d;
                    qq4.n.a(nVar, false);
                    qq4.m mVar = nVar.f339148t;
                    if (mVar != null) {
                        mVar.a();
                    }
                }
                this.f247844w = false;
                this.f247845x = false;
                q();
            } else if (actionMasked != 2) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        this.F = true;
                    }
                } else if (this.f247843v) {
                    this.f247846y = f(motionEvent);
                    this.A = (int) Math.toDegrees(Math.atan2(g(motionEvent)[0], g(motionEvent)[1]));
                    gf0.f fVarG4 = ((ul.g) d()).g();
                    if (fVarG4 != null && fVarG4.u()) {
                        int i26 = fVarG4.f237921n;
                        this.B = i26;
                        this.f247847z = fVarG4.f237922o;
                        v0Var.getClass();
                        m2.j("MicroMsg.ImproveEditRotateHelper", "setCurrentRotation >> " + i26, null);
                        v0Var.f335970a = i26;
                        v0Var.f335972c = i26;
                    }
                } else {
                    int[] iArr2 = new int[2];
                    if (motionEvent.getPointerCount() > 1) {
                        iArr2[0] = ((int) (motionEvent.getX(0) + motionEvent.getX(1))) / 2;
                        iArr2[1] = ((int) (motionEvent.getY(0) + motionEvent.getY(1))) / 2;
                    }
                    gf0.f fVarN = N(iArr2[0], iArr2[1]);
                    if (fVarN != null) {
                        boolean z17 = fVarN.f237929v;
                        P();
                        fVarN.f237929v = z17;
                        this.f247843v = true;
                        fVarN.y(true);
                        ((ul.g) d()).i(fVarN);
                        this.f247846y = f(motionEvent);
                        this.A = (int) Math.toDegrees(Math.atan2(g(motionEvent)[0], g(motionEvent)[1]));
                        if (fVarN.u()) {
                            int i27 = fVarN.f237921n;
                            this.B = i27;
                            v0Var.getClass();
                            m2.j("MicroMsg.ImproveEditRotateHelper", "setCurrentRotation >> " + i27, null);
                            v0Var.f335970a = i27;
                            v0Var.f335972c = i27;
                            this.f247847z = fVarN.f237922o;
                        }
                        D(true);
                        q();
                    }
                }
            } else {
                if (this.F) {
                    this.F = false;
                    return true;
                }
                if (this.f247843v && o(motionEvent)) {
                    if (!this.f247844w && (aVar2 = this.I) != null) {
                        qq4.n nVar2 = ((qq4.h) aVar2).f339117d;
                        qq4.n.a(nVar2, true);
                        qq4.m mVar2 = nVar2.f339148t;
                        if (mVar2 != null) {
                            mVar2.b(Boolean.TRUE);
                        }
                    }
                    float x16 = motionEvent.getX(0);
                    PointF pointF5 = this.f247732l;
                    int[] iArr3 = {(int) (x16 - pointF5.x), (int) (motionEvent.getY(0) - pointF5.y)};
                    if (motionEvent.getPointerCount() > 1) {
                        float f28 = 0.0f != this.f247846y ? f(motionEvent) / this.f247846y : 1.0f;
                        str = "MicroMsg.ImproveEditRotateHelper";
                        degrees = this.A - ((int) Math.toDegrees(Math.atan2(g(motionEvent)[0], g(motionEvent)[1])));
                        if (v0Var.f335971b == null || !v0Var.a(v0Var.f335970a) || Math.abs(degrees) > 5) {
                            this.f247845x = true;
                        } else {
                            degrees = 0;
                        }
                        gf0.f fVarG5 = ((ul.g) d()).g();
                        if (fVarG5 != null) {
                            f16 = !fVarG5.l() ? 1.0f : f28;
                            if (!fVarG5.k()) {
                                this.f247845x = false;
                                degrees = 0;
                            }
                        } else {
                            f16 = f28;
                        }
                    } else {
                        str = "MicroMsg.ImproveEditRotateHelper";
                        this.f247845x = false;
                        degrees = 0;
                        f16 = 1.0f;
                    }
                    float f29 = iArr3[0];
                    float f36 = iArr3[1];
                    float f37 = this.f247847z;
                    int i28 = this.B;
                    int pointerCount = motionEvent.getPointerCount();
                    motionEvent.getX();
                    motionEvent.getY();
                    gf0.f fVarG6 = ((ul.g) d()).g();
                    if (fVarG6 != null) {
                        Matrix matrix = this.N;
                        matrix.reset();
                        matrix.postRotate(-i());
                        Matrix matrix2 = new Matrix();
                        matrix.invert(matrix2);
                        float[] fArr3 = {f29, f36};
                        matrix2.mapPoints(fArr3);
                        if (pointerCount > 1) {
                            fVarG6.A(0.0f, 0.0f, f16 * f37, (i28 + degrees) % v2helper.VOIP_ENC_HEIGHT_LV1);
                        } else {
                            fVarG6.A(fArr3[0] / k(), fArr3[1] / k(), 0.0f, fVarG6.f237921n);
                        }
                        fVarG6.w();
                        PointF pointF6 = fVarG6.f237920m;
                        float[] fArr4 = {pointF6.x, pointF6.y};
                        this.f247722b.mapPoints(fArr4);
                        int i29 = rect.top;
                        if (J(fVarG6, motionEvent, rect, fArr4[1])) {
                            lh0.a aVar3 = this.I;
                            if (aVar3 != null) {
                                qq4.h hVar2 = (qq4.h) aVar3;
                                m2.j("MicroMsg.DrawingPresenter", "[onReach] distance:%s", Float.valueOf((fArr4[1] - rect.top) / rect.height()));
                                hVar2.f339114a.setActivated(true);
                                qq4.n nVar3 = hVar2.f339117d;
                                hVar2.f339115b.setText(nVar3.e().getString(R.string.i7_));
                                hVar2.f339116c.setImageDrawable(gk.e(nVar3.e(), R.raw.icons_filled_delete_on, -1));
                            }
                            this.O = true;
                        } else {
                            lh0.a aVar4 = this.I;
                            if (aVar4 != null && this.O) {
                                qq4.h hVar3 = (qq4.h) aVar4;
                                m2.j("MicroMsg.DrawingPresenter", "[onUnReach]", null);
                                hVar3.f339114a.setActivated(false);
                                qq4.n nVar4 = hVar3.f339117d;
                                hVar3.f339116c.setImageDrawable(gk.e(nVar4.e(), R.raw.icons_filled_delete, -1));
                                hVar3.f339115b.setText(nVar4.e().getString(R.string.i7a));
                            }
                            this.O = false;
                        }
                        if (fVarG6 instanceof gf0.h) {
                            fVarG6.f237929v = false;
                        }
                    }
                    this.f247844w = true;
                    q();
                    if (this.f247845x) {
                        ul.g cache = (ul.g) d();
                        v0Var.getClass();
                        kotlin.jvm.internal.o.g(cache, "cache");
                        if (v0Var.f335971b != null && (fVarG2 = cache.g()) != null && fVarG2.u()) {
                            int i36 = v0Var.f335972c;
                            int i37 = fVarG2.f237921n;
                            if (i36 != i37) {
                                v0Var.f335972c = i37;
                                if (v0Var.a(v0Var.f335970a + degrees)) {
                                    m2.j(str, "checkRotateToStandard is in standard", null);
                                    u0 u0Var = v0Var.f335971b;
                                    if (u0Var != null) {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(new qe0.j(7, new Bundle()));
                                        kotlinx.coroutines.l.d(u0Var.f335961p, null, null, new n0(u0Var, arrayList, null), 3, null);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            R();
            gf0.f fVarN2 = N(motionEvent.getX(), motionEvent.getY());
            motionEvent.getX();
            motionEvent.getY();
            if (fVarN2 == null) {
                this.f247843v = false;
                if (((d() == null || (fVarG = ((ul.g) d()).g()) == null) ? false : fVarG.u()) && !this.f247837J) {
                    P();
                    D(false);
                    q();
                }
            } else {
                boolean z18 = fVarN2.f237929v;
                P();
                this.f247843v = true;
                fVarN2.y(true);
                fVarN2.f237929v = z18;
                fVarN2.f237926s.set(fVarN2.f237920m);
                ((ul.g) d()).i(fVarN2);
                D(true);
                q();
                gf0.f fVarG7 = ((ul.g) d()).g();
                if (fVarG7 != null && fVarG7.u()) {
                    this.B = fVarG7.f237921n;
                    this.f247847z = fVarG7.f237922o;
                }
            }
        }
        super.w(motionEvent);
        return this.f247843v;
    }

    @Override // gk.b
    public void x(Canvas canvas) {
        ul.g gVar = (ul.g) d();
        gf0.f fVarG = gVar != null ? gVar.g() : null;
        if (this.C && this.f247844w) {
            Rect rect = this.f247723c;
            gf0.f fVarG2 = ((ul.g) d()).g();
            if (fVarG2 != null) {
                Rect rect2 = this.f247842u;
                fVarG2.t(rect2, false);
                if (!rect.contains(rect2)) {
                    canvas.drawRoundRect(rect.left, rect.top, rect.right, rect.bottom, 5.0f, 5.0f, this.D);
                }
                if (fVarG2.f237921n % 90 == 0 && this.f247845x) {
                    canvas.drawLine(rect.left, rect.top + (rect.height() / 2), rect.right, rect.top + (rect.height() / 2), this.D);
                    canvas.drawLine(rect.left + (rect.width() / 2), rect.top, rect.left + (rect.width() / 2), rect.bottom, this.D);
                }
            }
        }
        if (this.E && this.f247844w && ((ul.g) d()).g() != null) {
            Rect rect3 = this.f247723c;
            int iA = a3.a(R.color.ta);
            if (this.D == null) {
                M();
            }
            this.D.setColor(iA);
            canvas.drawLine(rect3.left, rect3.top + (rect3.height() / 2), rect3.right, rect3.top + (rect3.height() / 2), this.D);
            canvas.drawLine(rect3.left + (rect3.width() / 2), rect3.top, rect3.left + (rect3.width() / 2), rect3.bottom, this.D);
            Rect rect4 = this.f247724d;
            int iA2 = a3.a(R.color.sy);
            if (this.D == null) {
                M();
            }
            this.D.setColor(iA2);
            canvas.drawRoundRect(rect4.left, rect4.top, rect4.right, rect4.bottom, 5.0f, 5.0f, this.D);
            canvas.drawLine(rect4.left, rect4.top + (rect4.height() / 2), rect4.right, rect4.top + (rect4.height() / 2), this.D);
            canvas.drawLine(rect4.left + (rect4.width() / 2), rect4.top, rect4.left + (rect4.width() / 2), rect4.bottom, this.D);
        }
        u(canvas);
        if (fVarG == null || !fVarG.u()) {
            return;
        }
        fVarG.i(canvas);
    }

    @Override // gk.b
    public void z(String str) {
        boolean z16;
        qe0.n nVarH;
        m2.j("MicroMsg.EmojiAndTextArtist", "onForwardUndo editId: %s", str);
        if (l() == null && TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.EmojiAndTextArtist", "forwardUndo but model is null or editId is empty", null);
            return;
        }
        qe0.n nVarH2 = l().f335957i.h(str);
        boolean z17 = false;
        if (nVarH2 != null && nVarH2.a() != null) {
            if (nVarH2.b() == qe0.p.f335925d || (nVarH = l().f335957i.h(str)) == null) {
                z16 = false;
            } else {
                ((ul.g) d()).h(nVarH.c());
                z16 = true;
            }
            if (nVarH2.b() != qe0.p.f335926e) {
                nVarH2.a().y(false);
                ((ul.g) d()).add(nVarH2.a());
            }
            z17 = z16;
        }
        D(z17);
    }
}
