package com.tencent.mm.xcompat.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import com.tencent.mm.xcompat.recyclerview.widget.e0;
import com.tencent.mm.xcompat.recyclerview.widget.k1;
import g4.o1;
import g4.y0;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public final class g extends k1 {

    /* renamed from: a */
    public o f201383a;

    /* renamed from: b */
    public final ViewPager2 f201384b;

    /* renamed from: c */
    public final RecyclerView f201385c;

    /* renamed from: d */
    public final e0 f201386d;

    /* renamed from: e */
    public int f201387e;

    /* renamed from: f */
    public int f201388f;

    /* renamed from: g */
    public final f f201389g;

    /* renamed from: h */
    public int f201390h;

    /* renamed from: i */
    public int f201391i;

    /* renamed from: j */
    public boolean f201392j;

    /* renamed from: k */
    public boolean f201393k;

    /* renamed from: l */
    public boolean f201394l;

    /* renamed from: m */
    public boolean f201395m;

    public g(ViewPager2 viewPager2) {
        this.f201384b = viewPager2;
        RecyclerView recyclerView = viewPager2.f201363p;
        this.f201385c = recyclerView;
        this.f201386d = (e0) recyclerView.getLayoutManager();
        this.f201389g = new f();
        d();
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.k1
    public void a(RecyclerView recyclerView, int i16) {
        o oVar;
        o oVar2;
        int i17 = this.f201387e;
        boolean z16 = true;
        if (!(i17 == 1 && this.f201388f == 1) && i16 == 1) {
            this.f201395m = false;
            this.f201387e = 1;
            int i18 = this.f201391i;
            if (i18 != -1) {
                this.f201390h = i18;
                this.f201391i = -1;
            } else if (this.f201390h == -1) {
                this.f201390h = this.f201386d.N();
            }
            c(1);
            return;
        }
        if ((i17 == 1 || i17 == 4) && i16 == 2) {
            if (this.f201393k) {
                c(2);
                this.f201392j = true;
                return;
            }
            return;
        }
        boolean z17 = i17 == 1 || i17 == 4;
        f fVar = this.f201389g;
        if (z17 && i16 == 0) {
            e();
            if (!this.f201393k) {
                int i19 = fVar.f201380a;
                if (i19 != -1 && (oVar2 = this.f201383a) != null) {
                    oVar2.b(i19, 0.0f, 0);
                }
            } else if (fVar.f201382c == 0) {
                int i26 = this.f201390h;
                int i27 = fVar.f201380a;
                if (i26 != i27 && (oVar = this.f201383a) != null) {
                    oVar.c(i27);
                }
            } else {
                z16 = false;
            }
            if (z16) {
                c(0);
                d();
            }
        }
        if (this.f201387e == 2 && i16 == 0 && this.f201394l) {
            e();
            if (fVar.f201382c == 0) {
                int i28 = this.f201391i;
                int i29 = fVar.f201380a;
                if (i28 != i29) {
                    if (i29 == -1) {
                        i29 = 0;
                    }
                    o oVar3 = this.f201383a;
                    if (oVar3 != null) {
                        oVar3.c(i29);
                    }
                }
                c(0);
                d();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x003a  */
    @Override // com.tencent.mm.xcompat.recyclerview.widget.k1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.tencent.mm.xcompat.recyclerview.widget.RecyclerView r6, int r7, int r8) {
        /*
            r5 = this;
            r6 = 1
            r5.f201393k = r6
            r5.e()
            boolean r0 = r5.f201392j
            r1 = -1
            com.tencent.mm.xcompat.viewpager2.widget.f r2 = r5.f201389g
            r3 = 0
            if (r0 == 0) goto L4a
            r5.f201392j = r3
            if (r8 > 0) goto L2f
            if (r8 != 0) goto L2d
            if (r7 >= 0) goto L18
            r7 = r6
            goto L19
        L18:
            r7 = r3
        L19:
            com.tencent.mm.xcompat.viewpager2.widget.ViewPager2 r8 = r5.f201384b
            com.tencent.mm.xcompat.recyclerview.widget.e0 r8 = r8.f201360m
            com.tencent.mm.xcompat.recyclerview.widget.RecyclerView r8 = r8.f201144b
            java.util.WeakHashMap r0 = g4.o1.f235921a
            int r8 = g4.y0.d(r8)
            if (r8 != r6) goto L29
            r8 = r6
            goto L2a
        L29:
            r8 = r3
        L2a:
            if (r7 != r8) goto L2d
            goto L2f
        L2d:
            r7 = r3
            goto L30
        L2f:
            r7 = r6
        L30:
            if (r7 == 0) goto L3a
            int r7 = r2.f201382c
            if (r7 == 0) goto L3a
            int r7 = r2.f201380a
            int r7 = r7 + r6
            goto L3c
        L3a:
            int r7 = r2.f201380a
        L3c:
            r5.f201391i = r7
            int r8 = r5.f201390h
            if (r8 == r7) goto L5a
            com.tencent.mm.xcompat.viewpager2.widget.o r8 = r5.f201383a
            if (r8 == 0) goto L5a
            r8.c(r7)
            goto L5a
        L4a:
            int r7 = r5.f201387e
            if (r7 != 0) goto L5a
            int r7 = r2.f201380a
            if (r7 != r1) goto L53
            r7 = r3
        L53:
            com.tencent.mm.xcompat.viewpager2.widget.o r8 = r5.f201383a
            if (r8 == 0) goto L5a
            r8.c(r7)
        L5a:
            int r7 = r2.f201380a
            if (r7 != r1) goto L5f
            r7 = r3
        L5f:
            float r8 = r2.f201381b
            int r0 = r2.f201382c
            com.tencent.mm.xcompat.viewpager2.widget.o r4 = r5.f201383a
            if (r4 == 0) goto L6a
            r4.b(r7, r8, r0)
        L6a:
            int r7 = r2.f201380a
            int r8 = r5.f201391i
            if (r7 == r8) goto L72
            if (r8 != r1) goto L80
        L72:
            int r7 = r2.f201382c
            if (r7 != 0) goto L80
            int r7 = r5.f201388f
            if (r7 == r6) goto L80
            r5.c(r3)
            r5.d()
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.viewpager2.widget.g.b(com.tencent.mm.xcompat.recyclerview.widget.RecyclerView, int, int):void");
    }

    public final void c(int i16) {
        if ((this.f201387e == 3 && this.f201388f == 0) || this.f201388f == i16) {
            return;
        }
        this.f201388f = i16;
        o oVar = this.f201383a;
        if (oVar != null) {
            oVar.a(i16);
        }
    }

    public final void d() {
        this.f201387e = 0;
        this.f201388f = 0;
        f fVar = this.f201389g;
        fVar.f201380a = -1;
        fVar.f201381b = 0.0f;
        fVar.f201382c = 0;
        this.f201390h = -1;
        this.f201391i = -1;
        this.f201392j = false;
        this.f201393k = false;
        this.f201395m = false;
        this.f201394l = false;
    }

    public final void e() {
        int top;
        boolean z16;
        boolean z17;
        int top2;
        int i16;
        int bottom;
        int i17;
        e0 e0Var = this.f201386d;
        int iN = e0Var.N();
        f fVar = this.f201389g;
        fVar.f201380a = iN;
        boolean z18 = false;
        if (iN == -1) {
            fVar.f201380a = -1;
            fVar.f201381b = 0.0f;
            fVar.f201382c = 0;
            return;
        }
        View viewE = e0Var.e(iN);
        if (viewE == null) {
            fVar.f201380a = -1;
            fVar.f201381b = 0.0f;
            fVar.f201382c = 0;
            return;
        }
        int iJ = e0Var.j(viewE);
        int iP = e0Var.p(viewE);
        int iQ = e0Var.q(viewE);
        int iF = e0Var.f(viewE);
        ViewGroup.LayoutParams layoutParams = viewE.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            iJ += marginLayoutParams.leftMargin;
            iP += marginLayoutParams.rightMargin;
            iQ += marginLayoutParams.topMargin;
            iF += marginLayoutParams.bottomMargin;
        }
        int height = viewE.getHeight() + iQ + iF;
        int width = viewE.getWidth() + iJ + iP;
        boolean z19 = e0Var.f201115n == 0;
        RecyclerView recyclerView = this.f201385c;
        if (z19) {
            top = (viewE.getLeft() - iJ) - recyclerView.getPaddingLeft();
            RecyclerView recyclerView2 = this.f201384b.f201360m.f201144b;
            WeakHashMap weakHashMap = o1.f235921a;
            if (y0.d(recyclerView2) == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewE.getTop() - iQ) - recyclerView.getPaddingTop();
        }
        int i18 = -top;
        fVar.f201382c = i18;
        if (i18 >= 0) {
            fVar.f201381b = height != 0 ? i18 / height : 0.0f;
            return;
        }
        b bVar = new b(e0Var);
        int iH = e0Var.h();
        if (iH != 0) {
            boolean z26 = e0Var.f201115n == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iH, 2);
            for (int i19 = 0; i19 < iH; i19++) {
                View viewG = e0Var.g(i19);
                if (viewG == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewG.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : b.f201377a;
                int[] iArr2 = iArr[i19];
                if (z26) {
                    top2 = viewG.getLeft();
                    i16 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewG.getTop();
                    i16 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i16;
                int[] iArr3 = iArr[i19];
                if (z26) {
                    bottom = viewG.getRight();
                    i17 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewG.getBottom();
                    i17 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i17;
            }
            Arrays.sort(iArr, new a(bVar));
            int i26 = 1;
            while (true) {
                if (i26 >= iH) {
                    int[] iArr4 = iArr[0];
                    int i27 = iArr4[1];
                    int i28 = iArr4[0];
                    int i29 = i27 - i28;
                    if (i28 > 0 || iArr[iH - 1][1] < i29) {
                        break;
                    }
                } else if (iArr[i26 - 1][1] != iArr[i26][0]) {
                    break;
                } else {
                    i26++;
                }
            }
            z16 = false;
        } else {
            z16 = true;
        }
        if (!z16 || e0Var.h() <= 1) {
            int iH2 = e0Var.h();
            int i36 = 0;
            while (true) {
                if (i36 >= iH2) {
                    z17 = false;
                    break;
                } else {
                    if (b.a(e0Var.g(i36))) {
                        z17 = true;
                        break;
                    }
                    i36++;
                }
            }
            if (z17) {
                z18 = true;
            }
        }
        if (!z18) {
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(fVar.f201382c)));
        }
        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
    }
}
