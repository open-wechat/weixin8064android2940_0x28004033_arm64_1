package androidx.recyclerview.widget;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class f1 extends m2 implements RecyclerView.a {
    public List A;
    public List B;
    public g4.u D;
    public a1 E;
    public Rect G;
    public long H;

    /* renamed from: g, reason: collision with root package name */
    public float f7720g;

    /* renamed from: h, reason: collision with root package name */
    public float f7721h;

    /* renamed from: i, reason: collision with root package name */
    public float f7722i;

    /* renamed from: m, reason: collision with root package name */
    public float f7723m;

    /* renamed from: n, reason: collision with root package name */
    public float f7724n;

    /* renamed from: o, reason: collision with root package name */
    public float f7725o;

    /* renamed from: p, reason: collision with root package name */
    public float f7726p;

    /* renamed from: q, reason: collision with root package name */
    public float f7727q;

    /* renamed from: s, reason: collision with root package name */
    public final z0 f7729s;

    /* renamed from: u, reason: collision with root package name */
    public int f7731u;

    /* renamed from: w, reason: collision with root package name */
    public int f7733w;

    /* renamed from: x, reason: collision with root package name */
    public RecyclerView f7734x;

    /* renamed from: z, reason: collision with root package name */
    public VelocityTracker f7736z;

    /* renamed from: d, reason: collision with root package name */
    public final List f7717d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final float[] f7718e = new float[2];

    /* renamed from: f, reason: collision with root package name */
    public h3 f7719f = null;

    /* renamed from: r, reason: collision with root package name */
    public int f7728r = -1;

    /* renamed from: t, reason: collision with root package name */
    public int f7730t = 0;

    /* renamed from: v, reason: collision with root package name */
    public final List f7732v = new ArrayList();

    /* renamed from: y, reason: collision with root package name */
    public final Runnable f7735y = new u0(this);
    public View C = null;
    public final s2 F = new v0(this);

    public f1(z0 z0Var) {
        this.f7729s = z0Var;
    }

    public static boolean o(View view, float f16, float f17, float f18, float f19) {
        return f16 >= f18 && f16 <= f18 + ((float) view.getWidth()) && f17 >= f19 && f17 <= f19 + ((float) view.getHeight());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void V1(View view) {
        q(view);
        h3 h3VarV0 = this.f7734x.v0(view);
        if (h3VarV0 == null) {
            return;
        }
        h3 h3Var = this.f7719f;
        if (h3Var != null && h3VarV0 == h3Var) {
            r(null, 0);
            return;
        }
        l(h3VarV0, false);
        if (((ArrayList) this.f7717d).remove(h3VarV0.itemView)) {
            this.f7729s.a(this.f7734x, h3VarV0);
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, e3 e3Var) {
        rect.setEmpty();
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView recyclerView, e3 e3Var) {
        float f16;
        float f17;
        if (this.f7719f != null) {
            float[] fArr = this.f7718e;
            n(fArr);
            float f18 = fArr[0];
            f17 = fArr[1];
            f16 = f18;
        } else {
            f16 = 0.0f;
            f17 = 0.0f;
        }
        h3 h3Var = this.f7719f;
        List list = this.f7732v;
        int i16 = this.f7730t;
        z0 z0Var = this.f7729s;
        z0Var.getClass();
        ArrayList arrayList = (ArrayList) list;
        int i17 = 0;
        for (int size = arrayList.size(); i17 < size; size = size) {
            c1 c1Var = (c1) arrayList.get(i17);
            float f19 = c1Var.f7668d;
            float f26 = c1Var.f7670f;
            h3 h3Var2 = c1Var.f7672h;
            if (f19 == f26) {
                c1Var.f7676o = h3Var2.itemView.getTranslationX();
            } else {
                c1Var.f7676o = f19 + (c1Var.f7680s * (f26 - f19));
            }
            float f27 = c1Var.f7669e;
            float f28 = c1Var.f7671g;
            if (f27 == f28) {
                c1Var.f7677p = h3Var2.itemView.getTranslationY();
            } else {
                c1Var.f7677p = f27 + (c1Var.f7680s * (f28 - f27));
            }
            int iSave = canvas.save();
            z0Var.h(canvas, recyclerView, c1Var.f7672h, c1Var.f7676o, c1Var.f7677p, c1Var.f7673i, false);
            canvas.restoreToCount(iSave);
            i17++;
        }
        if (h3Var != null) {
            int iSave2 = canvas.save();
            z0Var.h(canvas, recyclerView, h3Var, f16, f17, i16, true);
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas canvas, RecyclerView recyclerView, e3 e3Var) {
        boolean z16 = false;
        if (this.f7719f != null) {
            float[] fArr = this.f7718e;
            n(fArr);
            float f16 = fArr[0];
            float f17 = fArr[1];
        }
        h3 h3Var = this.f7719f;
        List list = this.f7732v;
        this.f7729s.getClass();
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            c1 c1Var = (c1) arrayList.get(i16);
            int iSave = canvas.save();
            View view = c1Var.f7672h.itemView;
            canvas.restoreToCount(iSave);
        }
        if (h3Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i17 = size - 1; i17 >= 0; i17--) {
            c1 c1Var2 = (c1) arrayList.get(i17);
            boolean z17 = c1Var2.f7679r;
            if (z17 && !c1Var2.f7675n) {
                arrayList.remove(i17);
            } else if (!z17) {
                z16 = true;
            }
        }
        if (z16) {
            recyclerView.invalidate();
        }
    }

    public void h(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f7734x;
        if (recyclerView2 == recyclerView) {
            return;
        }
        s2 s2Var = this.F;
        if (recyclerView2 != null) {
            recyclerView2.R0(this);
            this.f7734x.T0(s2Var);
            List list = this.f7734x.H;
            if (list != null) {
                ((ArrayList) list).remove(this);
            }
            ArrayList arrayList = (ArrayList) this.f7732v;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                this.f7729s.a(this.f7734x, ((c1) arrayList.get(0)).f7672h);
            }
            arrayList.clear();
            this.C = null;
            VelocityTracker velocityTracker = this.f7736z;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f7736z = null;
            }
            a1 a1Var = this.E;
            if (a1Var != null) {
                a1Var.f7638d = false;
                this.E = null;
            }
            if (this.D != null) {
                this.D = null;
            }
        }
        this.f7734x = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f7722i = resources.getDimension(R.dimen.a3d);
            this.f7723m = resources.getDimension(R.dimen.a3c);
            this.f7733w = ViewConfiguration.get(this.f7734x.getContext()).getScaledTouchSlop();
            this.f7734x.N(this);
            this.f7734x.P(s2Var);
            this.f7734x.O(this);
            this.E = new a1(this);
            this.D = new g4.u(this.f7734x.getContext(), this.E);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void h2(View view) {
    }

    public final int i(h3 h3Var, int i16) {
        if ((i16 & 12) == 0) {
            return 0;
        }
        int i17 = this.f7724n > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f7736z;
        z0 z0Var = this.f7729s;
        if (velocityTracker != null && this.f7728r > -1) {
            float f16 = this.f7723m;
            z0Var.getClass();
            velocityTracker.computeCurrentVelocity(1000, f16);
            float xVelocity = this.f7736z.getXVelocity(this.f7728r);
            float yVelocity = this.f7736z.getYVelocity(this.f7728r);
            int i18 = xVelocity <= 0.0f ? 4 : 8;
            float fAbs = Math.abs(xVelocity);
            if ((i18 & i16) != 0 && i17 == i18) {
                float f17 = this.f7722i;
                z0Var.getClass();
                if (fAbs >= f17 && fAbs > Math.abs(yVelocity)) {
                    return i18;
                }
            }
        }
        float width = this.f7734x.getWidth();
        z0Var.getClass();
        float f18 = width * 0.5f;
        if ((i16 & i17) == 0 || Math.abs(this.f7724n) <= f18) {
            return 0;
        }
        return i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(int r9, android.view.MotionEvent r10, int r11) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.f1.j(int, android.view.MotionEvent, int):void");
    }

    public final int k(h3 h3Var, int i16) {
        if ((i16 & 3) == 0) {
            return 0;
        }
        int i17 = this.f7725o > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f7736z;
        z0 z0Var = this.f7729s;
        if (velocityTracker != null && this.f7728r > -1) {
            float f16 = this.f7723m;
            z0Var.getClass();
            velocityTracker.computeCurrentVelocity(1000, f16);
            float xVelocity = this.f7736z.getXVelocity(this.f7728r);
            float yVelocity = this.f7736z.getYVelocity(this.f7728r);
            int i18 = yVelocity <= 0.0f ? 1 : 2;
            float fAbs = Math.abs(yVelocity);
            if ((i18 & i16) != 0 && i18 == i17) {
                float f17 = this.f7722i;
                z0Var.getClass();
                if (fAbs >= f17 && fAbs > Math.abs(xVelocity)) {
                    return i18;
                }
            }
        }
        float height = this.f7734x.getHeight();
        z0Var.getClass();
        float f18 = height * 0.5f;
        if ((i16 & i17) == 0 || Math.abs(this.f7725o) <= f18) {
            return 0;
        }
        return i17;
    }

    public void l(h3 h3Var, boolean z16) {
        List list = this.f7732v;
        for (int size = ((ArrayList) list).size() - 1; size >= 0; size--) {
            c1 c1Var = (c1) ((ArrayList) list).get(size);
            if (c1Var.f7672h == h3Var) {
                c1Var.f7678q |= z16;
                if (!c1Var.f7679r) {
                    c1Var.f7674m.cancel();
                }
                ((ArrayList) list).remove(size);
                return;
            }
        }
    }

    public View m(MotionEvent motionEvent) {
        float x16 = motionEvent.getX();
        float y16 = motionEvent.getY();
        h3 h3Var = this.f7719f;
        if (h3Var != null) {
            View view = h3Var.itemView;
            if (o(view, x16, y16, this.f7726p + this.f7724n, this.f7727q + this.f7725o)) {
                return view;
            }
        }
        List list = this.f7732v;
        for (int size = ((ArrayList) list).size() - 1; size >= 0; size--) {
            c1 c1Var = (c1) ((ArrayList) list).get(size);
            View view2 = c1Var.f7672h.itemView;
            if (o(view2, x16, y16, c1Var.f7676o, c1Var.f7677p)) {
                return view2;
            }
        }
        return this.f7734x.j0(x16, y16);
    }

    public final void n(float[] fArr) {
        if ((this.f7731u & 12) != 0) {
            fArr[0] = (this.f7726p + this.f7724n) - this.f7719f.itemView.getLeft();
        } else {
            fArr[0] = this.f7719f.itemView.getTranslationX();
        }
        if ((this.f7731u & 3) != 0) {
            fArr[1] = (this.f7727q + this.f7725o) - this.f7719f.itemView.getTop();
        } else {
            fArr[1] = this.f7719f.itemView.getTranslationY();
        }
    }

    public void p(h3 h3Var) {
        ArrayList arrayList;
        int i16;
        int bottom;
        int iAbs;
        int top;
        int iAbs2;
        int left;
        int iAbs3;
        int right;
        int iAbs4;
        int i17;
        int i18;
        int i19;
        char c16;
        if (!this.f7734x.isLayoutRequested() && this.f7730t == 2) {
            z0 z0Var = this.f7729s;
            float fB = z0Var.b(h3Var);
            int i26 = (int) (this.f7726p + this.f7724n);
            int i27 = (int) (this.f7727q + this.f7725o);
            if (Math.abs(i27 - h3Var.itemView.getTop()) >= h3Var.itemView.getHeight() * fB || Math.abs(i26 - h3Var.itemView.getLeft()) >= h3Var.itemView.getWidth() * fB) {
                List list = this.A;
                if (list == null) {
                    this.A = new ArrayList();
                    this.B = new ArrayList();
                } else {
                    ((ArrayList) list).clear();
                    ((ArrayList) this.B).clear();
                }
                z0Var.getClass();
                int iRound = Math.round(this.f7726p + this.f7724n) - 0;
                int iRound2 = Math.round(this.f7727q + this.f7725o) - 0;
                int width = h3Var.itemView.getWidth() + iRound + 0;
                int height = h3Var.itemView.getHeight() + iRound2 + 0;
                int i28 = (iRound + width) / 2;
                int i29 = (iRound2 + height) / 2;
                RecyclerView.LayoutManager layoutManager = this.f7734x.getLayoutManager();
                int childCount = layoutManager.getChildCount();
                int i36 = 0;
                while (i36 < childCount) {
                    View childAt = layoutManager.getChildAt(i36);
                    if (childAt != h3Var.itemView && childAt.getBottom() >= iRound2 && childAt.getTop() <= height && childAt.getRight() >= iRound && childAt.getLeft() <= width) {
                        h3 h3VarV0 = this.f7734x.v0(childAt);
                        c16 = 2;
                        int iAbs5 = Math.abs(i28 - ((childAt.getLeft() + childAt.getRight()) / 2));
                        int iAbs6 = Math.abs(i29 - ((childAt.getTop() + childAt.getBottom()) / 2));
                        int i37 = (iAbs5 * iAbs5) + (iAbs6 * iAbs6);
                        i17 = iRound;
                        int size = ((ArrayList) this.A).size();
                        i18 = iRound2;
                        i19 = width;
                        int i38 = 0;
                        int i39 = 0;
                        while (i38 < size) {
                            int i46 = size;
                            if (i37 <= ((Integer) ((ArrayList) this.B).get(i38)).intValue()) {
                                break;
                            }
                            i39++;
                            i38++;
                            size = i46;
                        }
                        ((ArrayList) this.A).add(i39, h3VarV0);
                        ((ArrayList) this.B).add(i39, Integer.valueOf(i37));
                    } else {
                        i17 = iRound;
                        i18 = iRound2;
                        i19 = width;
                        c16 = 2;
                    }
                    i36++;
                    iRound = i17;
                    iRound2 = i18;
                    width = i19;
                }
                ArrayList arrayList2 = (ArrayList) this.A;
                if (arrayList2.size() == 0) {
                    return;
                }
                z0Var.getClass();
                int width2 = h3Var.itemView.getWidth() + i26;
                int height2 = h3Var.itemView.getHeight() + i27;
                int left2 = i26 - h3Var.itemView.getLeft();
                int top2 = i27 - h3Var.itemView.getTop();
                int size2 = arrayList2.size();
                int i47 = -1;
                h3 h3Var2 = null;
                int i48 = 0;
                while (i48 < size2) {
                    h3 h3Var3 = (h3) arrayList2.get(i48);
                    if (left2 <= 0 || (right = h3Var3.itemView.getRight() - width2) >= 0) {
                        arrayList = arrayList2;
                        i16 = width2;
                    } else {
                        arrayList = arrayList2;
                        i16 = width2;
                        if (h3Var3.itemView.getRight() > h3Var.itemView.getRight() && (iAbs4 = Math.abs(right)) > i47) {
                            i47 = iAbs4;
                            h3Var2 = h3Var3;
                        }
                    }
                    if (left2 < 0 && (left = h3Var3.itemView.getLeft() - i26) > 0 && h3Var3.itemView.getLeft() < h3Var.itemView.getLeft() && (iAbs3 = Math.abs(left)) > i47) {
                        i47 = iAbs3;
                        h3Var2 = h3Var3;
                    }
                    if (top2 < 0 && (top = h3Var3.itemView.getTop() - i27) > 0 && h3Var3.itemView.getTop() < h3Var.itemView.getTop() && (iAbs2 = Math.abs(top)) > i47) {
                        i47 = iAbs2;
                        h3Var2 = h3Var3;
                    }
                    if (top2 > 0 && (bottom = h3Var3.itemView.getBottom() - height2) < 0 && h3Var3.itemView.getBottom() > h3Var.itemView.getBottom() && (iAbs = Math.abs(bottom)) > i47) {
                        i47 = iAbs;
                        h3Var2 = h3Var3;
                    }
                    i48++;
                    arrayList2 = arrayList;
                    width2 = i16;
                }
                if (h3Var2 == null) {
                    ((ArrayList) this.A).clear();
                    ((ArrayList) this.B).clear();
                    return;
                }
                int adapterPosition = h3Var2.getAdapterPosition();
                int adapterPosition2 = h3Var.getAdapterPosition();
                if (z0Var.i(this.f7734x, h3Var, h3Var2)) {
                    this.f7729s.j(this.f7734x, h3Var, adapterPosition2, h3Var2, adapterPosition, i26, i27);
                }
            }
        }
    }

    public void q(View view) {
        if (view == this.C) {
            this.C = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3 A[PHI: r1 r2
  0x00b3: PHI (r1v30 int) = (r1v27 int), (r1v31 int) binds: [B:61:0x00e4, B:43:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x00b3: PHI (r2v20 int) = (r2v15 int), (r2v23 int) binds: [B:61:0x00e4, B:43:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6 A[PHI: r1 r2
  0x00b6: PHI (r1v28 int) = (r1v27 int), (r1v31 int) binds: [B:61:0x00e4, B:43:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x00b6: PHI (r2v16 int) = (r2v15 int), (r2v23 int) binds: [B:61:0x00e4, B:43:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(androidx.recyclerview.widget.h3 r25, int r26) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.f1.r(androidx.recyclerview.widget.h3, int):void");
    }

    public void s(h3 h3Var) {
        int i16;
        RecyclerView recyclerView = this.f7734x;
        int iC = this.f7729s.c(recyclerView, h3Var);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        int iD = g4.y0.d(recyclerView);
        int i17 = iC & 3158064;
        if (i17 != 0) {
            int i18 = iC & (~i17);
            if (iD == 0) {
                i16 = i17 >> 2;
            } else {
                int i19 = i17 >> 1;
                i18 |= (-3158065) & i19;
                i16 = (i19 & 3158064) >> 2;
            }
            iC = i18 | i16;
        }
        if (((16711680 & iC) != 0) && h3Var.itemView.getParent() == this.f7734x) {
            VelocityTracker velocityTracker = this.f7736z;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.f7736z = VelocityTracker.obtain();
            this.f7725o = 0.0f;
            this.f7724n = 0.0f;
            r(h3Var, 2);
        }
    }

    public void t(MotionEvent motionEvent, int i16, int i17) {
        float x16 = motionEvent.getX(i17);
        float y16 = motionEvent.getY(i17);
        float f16 = x16 - this.f7720g;
        this.f7724n = f16;
        this.f7725o = y16 - this.f7721h;
        if ((i16 & 4) == 0) {
            this.f7724n = Math.max(0.0f, f16);
        }
        if ((i16 & 8) == 0) {
            this.f7724n = Math.min(0.0f, this.f7724n);
        }
        if ((i16 & 1) == 0) {
            this.f7725o = Math.max(0.0f, this.f7725o);
        }
        if ((i16 & 2) == 0) {
            this.f7725o = Math.min(0.0f, this.f7725o);
        }
    }
}
