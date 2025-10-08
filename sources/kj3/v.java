package kj3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ph5.n0;
import wq4.i34;

/* loaded from: classes10.dex */
public class v extends View implements n, jk3.s {
    public final float[] A;
    public final float[] B;
    public final Matrix C;
    public final jk3.a D;
    public f E;
    public final ik3.e F;
    public CharSequence G;
    public float H;
    public e I;

    /* renamed from: J */
    public ArrayList f290660J;
    public int K;
    public Paint L;
    public Paint M;
    public Rect N;
    public final Rect P;
    public boolean Q;
    public t R;
    public Matrix S;
    public float T;
    public float U;
    public boolean V;
    public final int W;

    /* renamed from: d */
    public final ArrayList f290661d;

    /* renamed from: e */
    public long f290662e;

    /* renamed from: f */
    public long f290663f;

    /* renamed from: g */
    public long f290664g;

    /* renamed from: h */
    public int f290665h;

    /* renamed from: i */
    public int f290666i;

    /* renamed from: m */
    public final String f290667m;

    /* renamed from: n */
    public final long f290668n;

    /* renamed from: o */
    public final long f290669o;

    /* renamed from: p */
    public final long f290670p;

    /* renamed from: q */
    public final int f290671q;

    /* renamed from: r */
    public final float f290672r;

    /* renamed from: s */
    public final float f290673s;

    /* renamed from: t */
    public final int f290674t;

    /* renamed from: u */
    public final float f290675u;

    /* renamed from: v */
    public final float f290676v;

    /* renamed from: w */
    public final float f290677w;

    /* renamed from: x */
    public final int f290678x;

    /* renamed from: y */
    public final int f290679y;

    /* renamed from: z */
    public final RectF[] f290680z;

    public v(Context context) {
        super(context);
        this.f290661d = new ArrayList();
        this.f290667m = "MicroMsg.LyricsItemView";
        this.f290668n = 50L;
        this.f290669o = 200L;
        this.f290670p = 3000L;
        this.f290671q = 11;
        int iA = lk.a(context, 1);
        float f16 = iA;
        float f17 = 1.5f * f16;
        this.f290672r = f17;
        this.f290673s = 9.0f * f16;
        this.f290674t = iA;
        this.f290675u = f17;
        this.f290676v = 12.0f * f16;
        this.f290677w = f16 * 2.0f;
        this.f290678x = iA;
        this.f290679y = lk.a(context, 32);
        RectF[] rectFArr = new RectF[11];
        for (int i16 = 0; i16 < 11; i16++) {
            rectFArr[i16] = new RectF();
        }
        this.f290680z = rectFArr;
        this.A = new float[this.f290671q];
        this.B = new float[9];
        this.C = new Matrix();
        ik3.e eVar = new ik3.e();
        this.F = eVar;
        this.H = getResources().getDimension(R.dimen.v2);
        this.I = e.f290627i;
        this.f290660J = new ArrayList();
        this.L = new Paint();
        this.M = new Paint();
        this.N = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);
        this.P = new Rect(0, 0, nk.b(a3.f181960a).x, nk.b(a3.f181960a).y);
        this.Q = true;
        eVar.f270606r = 0.5f;
        eVar.f270605q = 3.0f;
        this.M.setColor(Color.parseColor("#CCFFFFFF"));
        Resources resources = getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        this.D = new jk3.a(resources);
        kotlin.jvm.internal.o.d(context);
        this.W = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f290663f = System.currentTimeMillis();
    }

    public final void c() {
        Iterator it = this.f290661d.iterator();
        while (it.hasNext()) {
            i34 i34Var = (i34) it.next();
            if (!x8.K0(i34Var.f401311d)) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.cwi, (ViewGroup) new LinearLayout(getContext()), false);
                TextView textView = (TextView) viewInflate.findViewById(R.id.not);
                kotlin.jvm.internal.o.d(textView);
                ah0.v.c(textView);
                textView.setText(i34Var.f401311d);
                Rect rect = xh3.n.f423882c;
                textView.setMaxHeight(rect.height());
                int i16 = rect.left;
                int i17 = this.f290679y;
                textView.setMaxWidth(i17 >= i16 ? rect.width() - ((i17 - rect.left) * 2) : rect.width());
                viewInflate.measure(0, 0);
                viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
                int iWidth = (viewInflate.getMeasuredWidth() <= 0 || viewInflate.getMeasuredWidth() > rect.width()) ? rect.width() : viewInflate.getMeasuredWidth();
                int iHeight = (viewInflate.getMeasuredHeight() <= 0 || viewInflate.getMeasuredHeight() > rect.height()) ? rect.height() : viewInflate.getMeasuredHeight();
                m2.j(this.f290667m, "it.lyrics=" + i34Var.f401311d + " lyricsText.maxWidth=" + textView.getMaxWidth() + " lyricsText.maxHeight=" + textView.getMaxHeight() + " parent.measuredWidth=" + viewInflate.getMeasuredWidth() + " parent.measuredHeight=" + viewInflate.getMeasuredHeight(), null);
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iHeight));
                arrayList.add(Integer.valueOf(iWidth));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/item/LyricsItemView", "createLyricsBitmap", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/ui/editor/item/LyricsItemView", "createLyricsBitmap", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                viewInflate.draw(new Canvas(bitmapCreateBitmap));
                this.I = e.f290627i;
                this.f290660J.add(bitmapCreateBitmap);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.graphics.Canvas r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            java.lang.String r2 = "canvas"
            kotlin.jvm.internal.o.g(r1, r2)
            java.util.ArrayList r2 = r0.f290661d
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto Lb2
            long r3 = r0.f290664g
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            android.graphics.RectF[] r6 = r0.f290680z
            if (r5 == 0) goto L2b
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r3
            long r3 = r0.f290668n
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 <= 0) goto L29
            goto L2b
        L29:
            r3 = 0
            goto L92
        L2b:
            long r3 = java.lang.System.currentTimeMillis()
            r0.f290664g = r3
            int r3 = r6.length
            r4 = 0
            r5 = 0
            r8 = 0
        L35:
            if (r5 >= r3) goto L29
            r9 = r6[r5]
            int r10 = r8 + 1
            float r11 = r9.height()
            int r12 = r0.f290674t
            float r13 = (float) r12
            int r13 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            float r14 = r0.f290673s
            float[] r15 = r0.A
            if (r13 > 0) goto L57
            r16 = r8
            double r7 = (double) r14
            double r17 = java.lang.Math.random()
            double r7 = r7 * r17
            float r7 = (float) r7
            r15[r16] = r7
            goto L62
        L57:
            r16 = r8
            r7 = r15[r16]
            int r7 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r7 < 0) goto L62
            float r7 = (float) r12
            r15[r16] = r7
        L62:
            r7 = r15[r16]
            int r7 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r7 > 0) goto L70
            float r7 = r0.f290677w
            float r11 = r11 + r7
            float r7 = java.lang.Math.min(r11, r14)
            goto L79
        L70:
            int r7 = r0.f290678x
            float r7 = (float) r7
            float r11 = r11 - r7
            float r7 = (float) r12
            float r7 = java.lang.Math.max(r11, r7)
        L79:
            float r8 = r0.f290675u
            float r11 = r4 + r8
            r12 = 2
            float r12 = (float) r12
            float r15 = r14 / r12
            float r7 = r7 / r12
            float r15 = r15 - r7
            float r4 = r4 + r8
            float r8 = r0.f290672r
            float r4 = r4 + r8
            float r14 = r14 / r12
            float r14 = r14 + r7
            r9.set(r11, r15, r4, r14)
            float r4 = r9.right
            int r5 = r5 + 1
            r8 = r10
            goto L35
        L92:
            java.lang.Object r2 = r2.get(r3)
            wq4.i34 r2 = (wq4.i34) r2
            long r4 = r2.f401312e
            r0.k(r4)
            android.graphics.Paint r2 = r0.M
            int r4 = r0.f290666i
            r2.setAlpha(r4)
            int r2 = r6.length
            r7 = r3
        La6:
            if (r7 >= r2) goto Lb2
            r3 = r6[r7]
            android.graphics.Paint r4 = r0.M
            r1.drawRect(r3, r4)
            int r7 = r7 + 1
            goto La6
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kj3.v.d(android.graphics.Canvas):void");
    }

    public void e() {
        int i16 = this.K;
        ArrayList arrayList = this.f290661d;
        if (i16 < arrayList.size()) {
            long j16 = ((i34) arrayList.get(this.K)).f401312e;
            i34 i34Var = (i34) n0.Y(arrayList, this.K + 1);
            long j17 = i34Var != null ? i34Var.f401312e : ((i34) arrayList.get(this.K)).f401312e + this.f290670p;
            long j18 = this.f290662e;
            long j19 = j18 - j16;
            long j26 = this.f290669o;
            if (0 <= j19 && j19 <= j26) {
                this.f290665h = (int) ((255 * (j18 - j16)) / j26);
                return;
            }
            long j27 = j17 - j18;
            if (0 <= j27 && j27 <= j26) {
                this.f290665h = (int) (255 * ((j17 - j18) / j26));
            } else {
                if (j18 - j16 <= j26 || j17 - j18 <= j26) {
                    return;
                }
                this.f290665h = 255;
            }
        }
    }

    @Override // kj3.n
    public a f() {
        if (this.f290660J.isEmpty()) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postConcat(this.F.f270595g);
        return new t(this.f290661d, matrix);
    }

    @Override // android.view.View
    public final int getAlpha() {
        return this.f290665h;
    }

    public final ArrayList<Bitmap> getBitmapList() {
        return this.f290660J;
    }

    @Override // jk3.s
    public float[] getContentBoundary() {
        return (float[]) this.F.f270602n.clone();
    }

    public final int getCurIndex() {
        return this.K;
    }

    public final Rect getDisplayRect() {
        return this.P;
    }

    @Override // jk3.s
    public RectF getDrawRect() {
        float[] fArr = this.F.f270602n;
        return new RectF(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    public final long getDuration() {
        return this.f290662e;
    }

    @Override // jk3.s
    public a getEditorData() {
        return this.R;
    }

    public final jk3.a getFrameDrawable() {
        return this.D;
    }

    public final long getLAST_INTERVAL() {
        return this.f290670p;
    }

    public final float getLYRICS_VERTICAL_OFFSET() {
        return this.f290676v;
    }

    public final t getLyricsItem() {
        return this.R;
    }

    public final ArrayList<i34> getLyricsList() {
        return this.f290661d;
    }

    public final boolean getNeedInvalidate() {
        return this.Q;
    }

    public final Paint getPaint() {
        return this.L;
    }

    public Rect getSafeArea() {
        Rect rect = this.F.f270596h;
        return rect == null ? new Rect(0, 0, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels) : rect;
    }

    public final e getSourceDataType() {
        return this.I;
    }

    public final long getStartTime() {
        return this.f290663f;
    }

    public final long getTRANS_TIME() {
        return this.f290669o;
    }

    public final CharSequence getText() {
        return this.G;
    }

    public final float getTextSize() {
        return this.H;
    }

    public final float getTouchDownX() {
        return this.T;
    }

    public final float getTouchDownY() {
        return this.U;
    }

    public final boolean getTouchMoved() {
        return this.V;
    }

    public final int getTouchSlop() {
        return this.W;
    }

    public final ik3.e getTouchTracker() {
        return this.F;
    }

    @Override // jk3.s
    public jk3.j getType() {
        return jk3.j.f280650g;
    }

    public final Rect getValidRect() {
        return this.N;
    }

    public final Matrix getViewMatrix() {
        return this.S;
    }

    public final int getWaveAlpha() {
        return this.f290666i;
    }

    public final Paint getWavePaint() {
        return this.M;
    }

    public final long getWaveTime() {
        return this.f290664g;
    }

    @Override // jk3.s
    public void h(Rect displayRect, float f16) {
        kotlin.jvm.internal.o.g(displayRect, "displayRect");
        this.P.set(displayRect);
    }

    @Override // jk3.s
    public void j(Rect safeRect, int i16) {
        kotlin.jvm.internal.o.g(safeRect, "safeRect");
        ik3.e eVar = this.F;
        eVar.f270596h = safeRect;
        eVar.f270597i = is4.a.b(getContext(), 54);
    }

    public void k(long j16) {
        if (this.f290666i < 255) {
            long j17 = this.f290662e;
            long j18 = j17 - j16;
            boolean z16 = false;
            long j19 = this.f290669o;
            if (0 <= j18 && j18 <= j19) {
                z16 = true;
            }
            if (z16) {
                this.f290666i = (int) ((255 * (j17 - j16)) / j19);
            } else if (j17 - j16 > j19) {
                this.f290666i = 255;
            }
        }
    }

    public void m() {
        ArrayList arrayList = this.f290661d;
        if (arrayList.isEmpty()) {
            return;
        }
        this.f290662e = System.currentTimeMillis() - this.f290663f;
        i34 i34Var = (i34) n0.Y(arrayList, this.K + 1);
        if (this.f290662e >= (i34Var != null ? i34Var.f401312e : ((i34) arrayList.get(this.K)).f401312e + this.f290670p)) {
            int i16 = this.K + 1;
            this.K = i16;
            if (i16 >= arrayList.size()) {
                this.K = 0;
                this.f290663f = System.currentTimeMillis();
                this.f290662e = 0L;
            }
        }
    }

    public lj3.a o(Matrix matrix) {
        if (this.f290660J.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (Object obj : this.f290661d) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            i34 i34Var = (i34) obj;
            if (i16 < this.f290660J.size()) {
                Object obj2 = this.f290660J.get(i16);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                arrayList.add(new lj3.g(i34Var, (Bitmap) obj2));
            }
            i16 = i17;
        }
        Matrix matrix2 = new Matrix();
        matrix2.postConcat(this.F.f270595g);
        return new lj3.h(arrayList, matrix2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        canvas.save();
        Matrix matrix = this.S;
        if (matrix != null) {
            canvas.setMatrix(matrix);
        } else {
            canvas.setMatrix(this.F.f270595g);
        }
        if (isActivated()) {
            this.D.draw(canvas);
        }
        d(canvas);
        m();
        if ((!this.f290660J.isEmpty()) && this.K < this.f290660J.size()) {
            e();
            this.L.setAlpha(this.f290665h);
            canvas.drawBitmap((Bitmap) this.f290660J.get(this.K), 0.0f, this.f290676v, this.L);
        }
        canvas.restore();
        if (this.Q) {
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        Matrix matrix = this.C;
        ik3.e eVar = this.F;
        matrix.set(eVar.f270595g);
        float[] fArr = this.B;
        matrix.getValues(fArr);
        float f16 = fArr[2];
        boolean zA = eVar.a(event);
        eVar.f270595g.getValues(fArr);
        float f17 = fArr[5];
        eVar.f270595g.set(matrix);
        eVar.f270595g.setTranslate(f16, f17);
        if (zA) {
            f fVar = this.E;
            if (fVar != null) {
                fVar.a(this, event);
            }
            bringToFront();
            postInvalidate();
        }
        if (zA) {
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                this.T = event.getX();
                this.U = event.getY();
                this.V = false;
            } else if (actionMasked == 1) {
                if (!this.V) {
                    performClick();
                }
                ik3.b bVar = new ik3.b();
                Rect rect = this.N;
                bVar.f270580c = eVar.f270606r;
                bVar.f270581d = eVar.f270605q;
                bVar.f270579b = new float[]{eVar.f270604p / 2.0f, eVar.f270603o / 2.0f};
                bVar.f270578a = new RectF(rect.left, rect.top, rect.right, rect.bottom);
                bVar.a(eVar.f270595g, new u(this));
            } else if (actionMasked == 2) {
                float fMax = Math.max(Math.abs(event.getX() - this.T), Math.abs(event.getY() - this.U));
                if (!this.V) {
                    this.V = fMax > ((float) this.W);
                }
            }
        }
        return zA;
    }

    public final void p(List lyricsInfo) {
        kotlin.jvm.internal.o.g(lyricsInfo, "lyricsInfo");
        q(lyricsInfo);
        c();
        int width = 0;
        int height = 0;
        for (Bitmap bitmap : this.f290660J) {
            if (bitmap.getWidth() > width) {
                width = bitmap.getWidth();
            }
            if (bitmap.getHeight() > height) {
                height = bitmap.getHeight();
            }
        }
        if (width == 0 || height == 0) {
            return;
        }
        ik3.e eVar = this.F;
        eVar.f270604p = width;
        eVar.f270603o = height;
        this.D.setBounds(0, 0, width, height);
        float f16 = width;
        float f17 = height;
        eVar.getClass();
        eVar.f270600l = new float[]{0.0f, 0.0f, f16, 0.0f, 0.0f, f17, f16, f17};
        float fHeight = (this.P.height() - lk.a(getContext(), v2helper.VOIP_ENC_HEIGHT_LV1)) - height;
        xh3.n nVar = xh3.n.f423880a;
        int i16 = xh3.n.f423882c.left;
        int i17 = this.f290679y;
        eVar.f270595g.setTranslate(i17 >= i16 ? i17 : i16, fHeight);
    }

    public final void q(List list) {
        ArrayList arrayList = this.f290661d;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!x8.K0(((i34) obj).f401311d)) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
    }

    public final void setAlpha(int i16) {
        this.f290665h = i16;
    }

    public final void setBitmapList(ArrayList<Bitmap> arrayList) {
        kotlin.jvm.internal.o.g(arrayList, "<set-?>");
        this.f290660J = arrayList;
    }

    public final void setCurIndex(int i16) {
        this.K = i16;
    }

    public final void setDuration(long j16) {
        this.f290662e = j16;
    }

    public final void setLyricsItem(t tVar) {
        this.R = tVar;
    }

    public final void setNeedInvalidate(boolean z16) {
        this.Q = z16;
    }

    public final void setPaint(Paint paint) {
        kotlin.jvm.internal.o.g(paint, "<set-?>");
        this.L = paint;
    }

    public final void setSourceDataType(e eVar) {
        kotlin.jvm.internal.o.g(eVar, "<set-?>");
        this.I = eVar;
    }

    public final void setStartTime(long j16) {
        this.f290663f = j16;
    }

    public final void setStateResolve(f stateResolve) {
        kotlin.jvm.internal.o.g(stateResolve, "stateResolve");
        this.E = stateResolve;
    }

    public final void setText(CharSequence charSequence) {
        this.G = charSequence;
    }

    public final void setTextSize(float f16) {
        this.H = f16;
    }

    public final void setTouchDownX(float f16) {
        this.T = f16;
    }

    public final void setTouchDownY(float f16) {
        this.U = f16;
    }

    public final void setTouchMoved(boolean z16) {
        this.V = z16;
    }

    @Override // jk3.s
    public void setValidArea(Rect validRect) {
        kotlin.jvm.internal.o.g(validRect, "validRect");
        this.N.set(validRect);
    }

    public final void setValidRect(Rect rect) {
        kotlin.jvm.internal.o.g(rect, "<set-?>");
        this.N = rect;
    }

    public final void setViewMatrix(Matrix matrix) {
        this.S = matrix;
        if (matrix != null) {
            ik3.e eVar = this.F;
            eVar.getClass();
            eVar.f270595g = matrix;
            Canvas canvas = new Canvas();
            canvas.save();
            if (this.S != null) {
                canvas.setMatrix(matrix);
            }
            if (isActivated()) {
                this.D.draw(canvas);
            }
        }
    }

    public final void setWaveAlpha(int i16) {
        this.f290666i = i16;
    }

    public final void setWavePaint(Paint paint) {
        kotlin.jvm.internal.o.g(paint, "<set-?>");
        this.M = paint;
    }

    public final void setWaveTime(long j16) {
        this.f290664g = j16;
    }
}
