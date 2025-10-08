package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import b13.b;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import is4.a;
import tw4.n2;
import tw4.o2;
import tw4.p2;
import tw4.s2;
import tw4.t2;
import tw4.v2;
import tw4.y1;
import tw4.y2;
import tw4.z1;

/* loaded from: classes13.dex */
public final class MMGridPaper extends LinearLayout {
    public static final /* synthetic */ int N = 0;
    public int A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f185799J;
    public boolean K;
    public final y1 L;
    public final z1 M;

    /* renamed from: d, reason: collision with root package name */
    public MMFlipper f185800d;

    /* renamed from: e, reason: collision with root package name */
    public MMDotView f185801e;

    /* renamed from: f, reason: collision with root package name */
    public v2 f185802f;

    /* renamed from: g, reason: collision with root package name */
    public View f185803g;

    /* renamed from: h, reason: collision with root package name */
    public q3 f185804h;

    /* renamed from: i, reason: collision with root package name */
    public int f185805i;

    /* renamed from: m, reason: collision with root package name */
    public int f185806m;

    /* renamed from: n, reason: collision with root package name */
    public int f185807n;

    /* renamed from: o, reason: collision with root package name */
    public int f185808o;

    /* renamed from: p, reason: collision with root package name */
    public int f185809p;

    /* renamed from: q, reason: collision with root package name */
    public int f185810q;

    /* renamed from: r, reason: collision with root package name */
    public int f185811r;

    /* renamed from: s, reason: collision with root package name */
    public int f185812s;

    /* renamed from: t, reason: collision with root package name */
    public int f185813t;

    /* renamed from: u, reason: collision with root package name */
    public int f185814u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f185815v;

    /* renamed from: w, reason: collision with root package name */
    public int f185816w;

    /* renamed from: x, reason: collision with root package name */
    public int f185817x;

    /* renamed from: y, reason: collision with root package name */
    public int f185818y;

    /* renamed from: z, reason: collision with root package name */
    public int f185819z;

    public MMGridPaper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185807n = 0;
        this.f185808o = 0;
        this.f185809p = 3;
        this.f185810q = 0;
        this.f185811r = 3 - 1;
        this.f185812s = 0;
        this.f185813t = 0;
        this.f185814u = 0;
        this.f185815v = false;
        this.f185816w = 9;
        this.f185817x = -1;
        this.f185818y = -1;
        this.f185819z = 96;
        this.A = 96;
        this.B = 10;
        this.C = 10;
        this.D = false;
        this.E = false;
        this.F = -1;
        this.G = -1;
        this.H = 0;
        this.I = -1;
        this.f185799J = -1;
        this.K = false;
        this.L = new p2(this);
        this.M = new s2(this);
        this.f185804h = new q3(Looper.getMainLooper());
        View.inflate(getContext(), R.layout.bym, this);
        this.H = getScreenOrientation();
    }

    public static void a(MMGridPaper mMGridPaper, int i16) {
        int i17 = mMGridPaper.f185810q + i16;
        mMGridPaper.f185810q = i17;
        if (i17 < 0) {
            mMGridPaper.f185810q = 0;
        } else {
            int i18 = mMGridPaper.f185812s - mMGridPaper.f185809p;
            if (i17 > i18) {
                mMGridPaper.f185810q = i18;
            }
        }
        mMGridPaper.f185811r = (mMGridPaper.f185810q + mMGridPaper.f185809p) - 1;
    }

    private MMGridPaperGridView getCurrentPage() {
        MMFlipper mMFlipper = this.f185800d;
        return (MMGridPaperGridView) mMFlipper.getChildAt(mMFlipper.getCurScreen());
    }

    private int getScreenOrientation() {
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        return defaultDisplay.getWidth() < defaultDisplay.getHeight() ? 1 : 2;
    }

    public final void b() {
        if (-1 != this.f185817x && getScreenOrientation() == 2) {
            View viewFindViewById = findViewById(R.id.gto);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
            int iB = a.b(getContext(), this.f185817x);
            if (iB != layoutParams.height) {
                m2.j("MicroMsg.MMGridPaper", "set land mode, special height is %d", Integer.valueOf(this.f185817x));
                layoutParams.height = iB;
                viewFindViewById.setLayoutParams(layoutParams);
                this.f185804h.post(new n2(this));
                return;
            }
            return;
        }
        if (-1 == this.f185818y || getScreenOrientation() != 1) {
            return;
        }
        View viewFindViewById2 = findViewById(R.id.gto);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) viewFindViewById2.getLayoutParams();
        int iB2 = a.b(getContext(), this.f185818y);
        if (iB2 != layoutParams2.height) {
            m2.j("MicroMsg.MMGridPaper", "set port mode, special height is %d", Integer.valueOf(this.f185818y));
            layoutParams2.height = iB2;
            viewFindViewById2.setLayoutParams(layoutParams2);
            this.f185804h.post(new o2(this));
        }
    }

    public final int c(int i16, int i17) {
        int i18 = 0;
        if (i17 <= 0) {
            m2.s("MicroMsg.MMGridPaper", "ceil:total[%d], length[%d]", Integer.valueOf(i16), Integer.valueOf(i17));
            return 0;
        }
        int i19 = i16;
        while (i19 > 0) {
            i19 -= i17;
            i18++;
        }
        m2.j("MicroMsg.MMGridPaper", "ceil:num[%d], length[%d], result[%d]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        return i18;
    }

    public final void d() {
        if (this.f185801e == null) {
            MMDotView mMDotView = (MMDotView) findViewById(R.id.gtp);
            this.f185801e = mMDotView;
            mMDotView.setMaxCount(this.f185816w);
        }
        if (this.f185800d == null) {
            MMFlipper mMFlipper = (MMFlipper) findViewById(R.id.gtq);
            this.f185800d = mMFlipper;
            mMFlipper.setOnMeasureListener(this.L);
            this.f185800d.setOnScreenChangedListener(this.M);
        }
        b();
        e();
    }

    public final void e() {
        boolean z16;
        int i16;
        if (this.f185805i == 0 || this.f185806m == 0) {
            m2.s("MicroMsg.MMGridPaper", "initSubGrid:gridWithd or gridHeight is 0", null);
            return;
        }
        int iB = a.b(getContext(), this.f185819z);
        int iB2 = a.b(getContext(), this.A);
        int iMax = Math.max(this.f185805i / iB, 1);
        int iMax2 = Math.max(this.f185806m / iB2, 1);
        if (iMax != this.f185813t || iMax2 != this.f185814u) {
            this.f185815v = true;
        }
        this.f185813t = iMax;
        int i17 = this.I;
        if (i17 != -1) {
            this.f185813t = Math.min(iMax, i17);
        }
        this.f185814u = iMax2;
        int i18 = this.f185799J;
        if (i18 != -1) {
            this.f185814u = Math.min(iMax2, i18);
        }
        int i19 = this.f185813t * this.f185814u;
        this.f185812s = 0;
        v2 v2Var = this.f185802f;
        int size = (v2Var == null ? 0 : ((b) v2Var).f10980b.size()) + 0;
        nh5.a.g(null, size >= 0);
        if (this.E) {
            int iC = c(size, this.f185813t);
            int screenOrientation = getScreenOrientation();
            if (screenOrientation != 1) {
                if (screenOrientation == 2) {
                    int iMin = ((this.A + 10) * Math.min(iC, this.G)) + 8;
                    if (this.f185817x != iMin) {
                        this.f185817x = iMin;
                        z16 = false;
                    }
                }
                z16 = true;
            } else {
                int iMin2 = ((this.A + 10) * Math.min(iC, this.F)) + 8;
                if (this.f185818y != iMin2) {
                    this.f185818y = iMin2;
                    z16 = false;
                }
                z16 = true;
            }
        } else {
            z16 = true;
        }
        if (!z16) {
            b();
            return;
        }
        int iC2 = c(size, i19);
        this.f185812s = iC2;
        int i26 = iC2 - 1;
        int i27 = this.f185807n;
        if (i27 == 0 || i19 <= 0) {
            m2.s("MicroMsg.MMGridPaper", "floor:total[%d], length[%d]", Integer.valueOf(i27), Integer.valueOf(i19));
            i16 = 0;
        } else {
            i16 = 0;
            int i28 = i27;
            while (i28 >= i19) {
                i28 -= i19;
                i16++;
            }
            m2.j("MicroMsg.MMGridPaper", "floor:num[%d], length[%d], result[%d]", Integer.valueOf(i27), Integer.valueOf(i19), Integer.valueOf(i16));
        }
        this.f185808o = Math.min(i26, i16);
        int iMin3 = Math.min(3, this.f185812s);
        this.f185809p = iMin3;
        int iMin4 = Math.min(this.f185812s - iMin3, Math.max(0, this.f185808o - (iMin3 >> 1)));
        this.f185810q = iMin4;
        this.f185811r = (iMin4 + this.f185809p) - 1;
        if (this.f185800d.getChildCount() != this.f185809p || this.f185815v) {
            m2.s("MicroMsg.MMGridPaper", "error child count or RowOrColChanged(%B), reset child view", Boolean.valueOf(this.f185815v));
            this.f185815v = false;
            this.f185800d.removeAllViews();
            for (int i29 = this.f185810q; i29 <= this.f185811r; i29++) {
                MMGridPaperGridView mMGridPaperGridView = (MMGridPaperGridView) View.inflate(getContext(), R.layout.byc, null);
                mMGridPaperGridView.b(i29, this.f185814u, this.f185813t, this.f185802f);
                mMGridPaperGridView.setHorizontalSpacing(a.b(getContext(), this.B));
                mMGridPaperGridView.setVerticalSpacing(a.b(getContext(), this.C));
                this.f185800d.addView(mMGridPaperGridView, new LinearLayout.LayoutParams(-1, -1));
            }
        } else {
            for (int i36 = this.f185810q; i36 <= this.f185811r; i36++) {
                MMGridPaperGridView mMGridPaperGridView2 = (MMGridPaperGridView) this.f185800d.getChildAt(i36 - this.f185810q);
                if (mMGridPaperGridView2.getIndex() != i36) {
                    m2.s("MicroMsg.MMGridPaper", "old index %d, new index %d, reset it", Integer.valueOf(mMGridPaperGridView2.getIndex()), Integer.valueOf(i36));
                    mMGridPaperGridView2.b(i36, this.f185814u, this.f185813t, this.f185802f);
                    y2 y2Var = mMGridPaperGridView2.f185826m;
                    if (y2Var != null) {
                        y2Var.notifyDataSetChanged();
                    }
                }
            }
        }
        f();
    }

    public final void f() {
        nh5.a.g(null, this.f185812s >= 0);
        this.f185801e.setDotCount(this.f185812s);
        if (this.f185802f == null || this.f185812s <= 1) {
            this.f185801e.setVisibility(8);
        } else {
            this.f185801e.setVisibility(0);
        }
        int i16 = this.f185808o;
        int i17 = this.f185812s;
        if (i16 >= i17) {
            this.f185808o = i17 - 1;
        }
        this.f185800d.a(this.f185808o - this.f185810q);
        MMFlipper mMFlipper = this.f185800d;
        int i18 = this.f185808o;
        mMFlipper.f185744h = i18;
        this.f185801e.setSelectedDot(i18);
    }

    public int getItemsCountPerPage() {
        return this.f185814u * this.f185813t;
    }

    public int getPageCount() {
        return this.f185812s;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i16 = configuration.orientation;
        if (i16 == 1 || i16 == 2) {
            this.D = true;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        if (this.H != getScreenOrientation()) {
            this.H = getScreenOrientation();
            this.D = true;
            clearAnimation();
            b();
            e();
        }
        super.onLayout(z16, i16, i17, i18, i19);
    }

    public void setDialogMode(boolean z16) {
        this.E = z16;
    }

    public void setDisplayHeightLandInDp(int i16) {
        this.f185817x = i16;
    }

    public void setDisplayHeightPortInDp(int i16) {
        this.f185818y = i16;
    }

    public void setGridHeight(int i16) {
        this.f185806m = i16;
    }

    public void setGridPaperAdapter(v2 v2Var) {
        this.f185802f = v2Var;
        v2 v2Var2 = this.f185802f;
        if (v2Var2 != null) {
            v2Var2.f367832a = new tw4.m2(this);
        }
        d();
    }

    public void setGridWidth(int i16) {
        this.f185805i = i16;
    }

    public void setHeaderView(View view) {
        this.f185803g = view;
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.gy6);
        viewGroup.removeAllViews();
        View view2 = this.f185803g;
        if (view2 != null) {
            viewGroup.addView(view2);
        }
    }

    public void setItemHeightInDp(int i16) {
        this.A = i16;
    }

    public void setItemWidthInDp(int i16) {
        this.f185819z = i16;
    }

    public void setManualMeasureMode(boolean z16) {
        this.K = z16;
    }

    public void setMaxCol(int i16) {
        this.I = i16;
    }

    public void setMaxDotCount(int i16) {
        this.f185816w = i16;
    }

    public void setMaxRow(int i16) {
        this.f185799J = i16;
    }

    public void setOnPageSizeChangeListener(t2 t2Var) {
    }
}
