package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.HashMap;
import o3.i;
import o3.j;
import o3.l;

/* loaded from: classes15.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: d */
    public final SparseArray f6538d;

    /* renamed from: e */
    public final ArrayList f6539e;

    /* renamed from: f */
    public final ArrayList f6540f;

    /* renamed from: g */
    public final j f6541g;

    /* renamed from: h */
    public int f6542h;

    /* renamed from: i */
    public int f6543i;

    /* renamed from: m */
    public int f6544m;

    /* renamed from: n */
    public int f6545n;

    /* renamed from: o */
    public boolean f6546o;

    /* renamed from: p */
    public int f6547p;

    /* renamed from: q */
    public c f6548q;

    /* renamed from: r */
    public int f6549r;

    /* renamed from: s */
    public HashMap f6550s;

    /* renamed from: t */
    public int f6551t;

    /* renamed from: u */
    public int f6552u;

    public ConstraintLayout(Context context) {
        super(context);
        this.f6538d = new SparseArray();
        this.f6539e = new ArrayList(4);
        this.f6540f = new ArrayList(100);
        this.f6541g = new j();
        this.f6542h = 0;
        this.f6543i = 0;
        this.f6544m = Integer.MAX_VALUE;
        this.f6545n = Integer.MAX_VALUE;
        this.f6546o = true;
        this.f6547p = 7;
        this.f6548q = null;
        this.f6549r = -1;
        this.f6550s = new HashMap();
        this.f6551t = -1;
        this.f6552u = -1;
        w(null);
    }

    private void w(AttributeSet attributeSet) {
        j jVar = this.f6541g;
        jVar.X = this;
        this.f6538d.put(getId(), this);
        this.f6548q = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i16 = 0; i16 < indexCount; i16++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i16);
                if (index == R$styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.f6542h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6542h);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.f6543i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6543i);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.f6544m = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6544m);
                } else if (index == R$styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.f6545n = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6545n);
                } else if (index == R$styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.f6547p = typedArrayObtainStyledAttributes.getInt(index, this.f6547p);
                } else if (index == R$styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        c cVar = new c();
                        this.f6548q = cVar;
                        cVar.i(getContext(), resourceId);
                    } catch (Resources.NotFoundException unused) {
                        this.f6548q = null;
                    }
                    this.f6549r = resourceId;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        jVar.f316194w0 = this.f6547p;
    }

    public final i a(int i16) {
        j jVar = this.f6541g;
        if (i16 == 0) {
            return jVar;
        }
        View viewFindViewById = (View) this.f6538d.get(i16);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i16)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return jVar;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((LayoutParams) viewFindViewById.getLayoutParams()).f6575k0;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i16, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Object tag;
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = getChildAt(i16);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i17 = Integer.parseInt(strArrSplit[0]);
                        int i18 = Integer.parseInt(strArrSplit[1]);
                        int i19 = Integer.parseInt(strArrSplit[2]);
                        int i26 = (int) ((i17 / 1080.0f) * width);
                        int i27 = (int) ((i18 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f16 = i26;
                        float f17 = i27;
                        float f18 = i26 + ((int) ((i19 / 1080.0f) * width));
                        canvas.drawLine(f16, f17, f18, f17, paint);
                        float f19 = i27 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f18, f17, f18, f19, paint);
                        canvas.drawLine(f18, f19, f16, f19, paint);
                        canvas.drawLine(f16, f19, f16, f17, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f16, f17, f18, f19, paint);
                        canvas.drawLine(f16, f19, f18, f17, paint);
                    }
                }
            }
        }
    }

    public final i e(View view) {
        if (view == this) {
            return this.f6541g;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f6575k0;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getMaxHeight() {
        return this.f6545n;
    }

    public int getMaxWidth() {
        return this.f6544m;
    }

    public int getMinHeight() {
        return this.f6543i;
    }

    public int getMinWidth() {
        return this.f6542h;
    }

    public int getOptimizationLevel() {
        return this.f6541g.f316194w0;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a6  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            r19 = this;
            r0 = r19
            int r1 = r19.getChildCount()
            boolean r2 = r19.isInEditMode()
            r3 = 0
            r4 = r3
        Lc:
            if (r4 >= r1) goto Lae
            android.view.View r5 = r0.getChildAt(r4)
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r6 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r6
            o3.i r7 = r6.f6575k0
            int r8 = r5.getVisibility()
            r9 = 8
            if (r8 != r9) goto L2e
            boolean r8 = r6.X
            if (r8 != 0) goto L2e
            boolean r8 = r6.Y
            if (r8 != 0) goto L2e
            if (r2 != 0) goto L2e
            goto La6
        L2e:
            boolean r6 = r6.Z
            if (r6 == 0) goto L34
            goto La6
        L34:
            int r6 = r7.M
            int r8 = r7.O
            int r6 = r6 + r8
            int r8 = r7.N
            int r9 = r7.P
            int r8 = r8 + r9
            int r9 = r7.l()
            int r9 = r9 + r6
            int r7 = r7.h()
            int r7 = r7 + r8
            r5.layout(r6, r8, r9, r7)
            boolean r10 = r5 instanceof androidx.constraintlayout.widget.Placeholder
            if (r10 == 0) goto La6
            androidx.constraintlayout.widget.Placeholder r5 = (androidx.constraintlayout.widget.Placeholder) r5
            android.view.View r5 = r5.getContent()
            if (r5 == 0) goto La6
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.lang.ThreadLocal r10 = je0.c.f279565a
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            r15.add(r10)
            java.util.Collections.reverse(r15)
            java.lang.Object[] r11 = r15.toArray()
            java.lang.String r12 = "androidx/constraintlayout/widget/ConstraintLayout"
            java.lang.String r13 = "onLayout"
            java.lang.String r14 = "(ZIIII)V"
            java.lang.String r16 = "android/view/View_EXEC_"
            java.lang.String r17 = "setVisibility"
            java.lang.String r18 = "(I)V"
            r10 = r5
            r20 = r1
            r1 = r15
            r15 = r16
            r16 = r17
            r17 = r18
            ie0.a.d(r10, r11, r12, r13, r14, r15, r16, r17)
            java.lang.Object r1 = r1.get(r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r5.setVisibility(r1)
            java.lang.String r11 = "androidx/constraintlayout/widget/ConstraintLayout"
            java.lang.String r12 = "onLayout"
            java.lang.String r13 = "(ZIIII)V"
            java.lang.String r14 = "android/view/View_EXEC_"
            java.lang.String r15 = "setVisibility"
            java.lang.String r16 = "(I)V"
            r10 = r5
            ie0.a.f(r10, r11, r12, r13, r14, r15, r16)
            r5.layout(r6, r8, r9, r7)
            goto La8
        La6:
            r20 = r1
        La8:
            int r4 = r4 + 1
            r1 = r20
            goto Lc
        Lae:
            java.util.ArrayList r1 = r0.f6539e
            int r2 = r1.size()
            if (r2 <= 0) goto Lc4
        Lb6:
            if (r3 >= r2) goto Lc4
            java.lang.Object r4 = r1.get(r3)
            androidx.constraintlayout.widget.ConstraintHelper r4 = (androidx.constraintlayout.widget.ConstraintHelper) r4
            r4.c(r0)
            int r3 = r3 + 1
            goto Lb6
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:1020:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:1040:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:1043:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:1045:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:770:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:781:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:846:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:849:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:855:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:858:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:865:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:868:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:875:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:951:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x056d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r49, int r50) throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2945
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        i iVarE = e(view);
        if ((view instanceof Guideline) && !(iVarE instanceof l)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            l lVar = new l();
            layoutParams.f6575k0 = lVar;
            layoutParams.X = true;
            lVar.A(layoutParams.R);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.e();
            ((LayoutParams) view.getLayoutParams()).Y = true;
            ArrayList arrayList = this.f6539e;
            if (!arrayList.contains(constraintHelper)) {
                arrayList.add(constraintHelper);
            }
        }
        this.f6538d.put(view.getId(), view);
        this.f6546o = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f6538d.remove(view.getId());
        i iVarE = e(view);
        this.f6541g.f316238i0.remove(iVarE);
        iVarE.D = null;
        this.f6539e.remove(view);
        this.f6540f.remove(iVarE);
        this.f6546o = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        this.f6546o = true;
        this.f6551t = -1;
        this.f6552u = -1;
    }

    public void setConstraintSet(c cVar) {
        this.f6548q = cVar;
    }

    @Override // android.view.View
    public void setId(int i16) {
        int id6 = getId();
        SparseArray sparseArray = this.f6538d;
        sparseArray.remove(id6);
        super.setId(i16);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i16) {
        if (i16 == this.f6545n) {
            return;
        }
        this.f6545n = i16;
        requestLayout();
    }

    public void setMaxWidth(int i16) {
        if (i16 == this.f6544m) {
            return;
        }
        this.f6544m = i16;
        requestLayout();
    }

    public void setMinHeight(int i16) {
        if (i16 == this.f6543i) {
            return;
        }
        this.f6543i = i16;
        requestLayout();
    }

    public void setMinWidth(int i16) {
        if (i16 == this.f6542h) {
            return;
        }
        this.f6542h = i16;
        requestLayout();
    }

    public void setOptimizationLevel(int i16) {
        this.f6541g.f316194w0 = i16;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:304:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x02ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(int r27, int r28) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.x(int, int):void");
    }

    public void y(int i16, Object obj, Object obj2) {
        if (i16 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f6550s == null) {
                this.f6550s = new HashMap();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.f6550s.put(strSubstring, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6538d = new SparseArray();
        this.f6539e = new ArrayList(4);
        this.f6540f = new ArrayList(100);
        this.f6541g = new j();
        this.f6542h = 0;
        this.f6543i = 0;
        this.f6544m = Integer.MAX_VALUE;
        this.f6545n = Integer.MAX_VALUE;
        this.f6546o = true;
        this.f6547p = 7;
        this.f6548q = null;
        this.f6549r = -1;
        this.f6550s = new HashMap();
        this.f6551t = -1;
        this.f6552u = -1;
        w(attributeSet);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f6538d = new SparseArray();
        this.f6539e = new ArrayList(4);
        this.f6540f = new ArrayList(100);
        this.f6541g = new j();
        this.f6542h = 0;
        this.f6543i = 0;
        this.f6544m = Integer.MAX_VALUE;
        this.f6545n = Integer.MAX_VALUE;
        this.f6546o = true;
        this.f6547p = 7;
        this.f6548q = null;
        this.f6549r = -1;
        this.f6550s = new HashMap();
        this.f6551t = -1;
        this.f6552u = -1;
        w(attributeSet);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public float A;
        public String B;
        public final int C;
        public float D;
        public float E;
        public int F;
        public int G;
        public int H;
        public int I;

        /* renamed from: J */
        public int f6553J;
        public int K;
        public int L;
        public int M;
        public float N;
        public float O;
        public int P;
        public int Q;
        public int R;
        public boolean S;
        public boolean T;
        public boolean U;
        public boolean V;
        public boolean W;
        public boolean X;
        public boolean Y;
        public boolean Z;

        /* renamed from: a */
        public int f6554a;

        /* renamed from: a0 */
        public int f6555a0;

        /* renamed from: b */
        public int f6556b;

        /* renamed from: b0 */
        public int f6557b0;

        /* renamed from: c */
        public float f6558c;

        /* renamed from: c0 */
        public int f6559c0;

        /* renamed from: d */
        public int f6560d;

        /* renamed from: d0 */
        public int f6561d0;

        /* renamed from: e */
        public int f6562e;

        /* renamed from: e0 */
        public int f6563e0;

        /* renamed from: f */
        public int f6564f;

        /* renamed from: f0 */
        public int f6565f0;

        /* renamed from: g */
        public int f6566g;

        /* renamed from: g0 */
        public float f6567g0;

        /* renamed from: h */
        public int f6568h;

        /* renamed from: h0 */
        public int f6569h0;

        /* renamed from: i */
        public int f6570i;

        /* renamed from: i0 */
        public int f6571i0;

        /* renamed from: j */
        public int f6572j;

        /* renamed from: j0 */
        public float f6573j0;

        /* renamed from: k */
        public int f6574k;

        /* renamed from: k0 */
        public i f6575k0;

        /* renamed from: l */
        public int f6576l;

        /* renamed from: m */
        public int f6577m;

        /* renamed from: n */
        public int f6578n;

        /* renamed from: o */
        public float f6579o;

        /* renamed from: p */
        public int f6580p;

        /* renamed from: q */
        public int f6581q;

        /* renamed from: r */
        public int f6582r;

        /* renamed from: s */
        public int f6583s;

        /* renamed from: t */
        public final int f6584t;

        /* renamed from: u */
        public int f6585u;

        /* renamed from: v */
        public final int f6586v;

        /* renamed from: w */
        public int f6587w;

        /* renamed from: x */
        public int f6588x;

        /* renamed from: y */
        public int f6589y;

        /* renamed from: z */
        public float f6590z;

        public LayoutParams(Context context, AttributeSet attributeSet) throws NumberFormatException {
            int i16;
            super(context, attributeSet);
            this.f6554a = -1;
            this.f6556b = -1;
            this.f6558c = -1.0f;
            this.f6560d = -1;
            this.f6562e = -1;
            this.f6564f = -1;
            this.f6566g = -1;
            this.f6568h = -1;
            this.f6570i = -1;
            this.f6572j = -1;
            this.f6574k = -1;
            this.f6576l = -1;
            this.f6577m = -1;
            this.f6578n = 0;
            this.f6579o = 0.0f;
            this.f6580p = -1;
            this.f6581q = -1;
            this.f6582r = -1;
            this.f6583s = -1;
            this.f6584t = -1;
            this.f6585u = -1;
            this.f6586v = -1;
            this.f6587w = -1;
            this.f6588x = -1;
            this.f6589y = -1;
            this.f6590z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.f6553J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = true;
            this.V = true;
            this.W = false;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f6555a0 = -1;
            this.f6557b0 = -1;
            this.f6559c0 = -1;
            this.f6561d0 = -1;
            this.f6563e0 = -1;
            this.f6565f0 = -1;
            this.f6567g0 = 0.5f;
            this.f6575k0 = new i();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i17 = 0; i17 < indexCount; i17++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i17);
                int i18 = a.f6607a.get(index);
                switch (i18) {
                    case 1:
                        this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f6577m);
                        this.f6577m = resourceId;
                        if (resourceId == -1) {
                            this.f6577m = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f6578n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6578n);
                        break;
                    case 4:
                        float f16 = typedArrayObtainStyledAttributes.getFloat(index, this.f6579o) % 360.0f;
                        this.f6579o = f16;
                        if (f16 < 0.0f) {
                            this.f6579o = (360.0f - f16) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f6554a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6554a);
                        break;
                    case 6:
                        this.f6556b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f6556b);
                        break;
                    case 7:
                        this.f6558c = typedArrayObtainStyledAttributes.getFloat(index, this.f6558c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6560d);
                        this.f6560d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f6560d = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6562e);
                        this.f6562e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f6562e = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6564f);
                        this.f6564f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f6564f = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6566g);
                        this.f6566g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f6566g = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6568h);
                        this.f6568h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f6568h = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6570i);
                        this.f6570i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f6570i = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6572j);
                        this.f6572j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f6572j = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6574k);
                        this.f6574k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f6574k = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6576l);
                        this.f6576l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f6576l = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6580p);
                        this.f6580p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f6580p = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6581q);
                        this.f6581q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f6581q = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6582r);
                        this.f6582r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f6582r = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f6583s);
                        this.f6583s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f6583s = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f6584t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6584t);
                        break;
                    case 22:
                        this.f6585u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6585u);
                        break;
                    case 23:
                        this.f6586v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6586v);
                        break;
                    case 24:
                        this.f6587w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6587w);
                        break;
                    case 25:
                        this.f6588x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6588x);
                        break;
                    case 26:
                        this.f6589y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6589y);
                        break;
                    case 27:
                        this.S = typedArrayObtainStyledAttributes.getBoolean(index, this.S);
                        break;
                    case 28:
                        this.T = typedArrayObtainStyledAttributes.getBoolean(index, this.T);
                        break;
                    case 29:
                        this.f6590z = typedArrayObtainStyledAttributes.getFloat(index, this.f6590z);
                        break;
                    case 30:
                        this.A = typedArrayObtainStyledAttributes.getFloat(index, this.A);
                        break;
                    case 31:
                        this.H = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.I = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 33:
                        try {
                            this.f6553J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f6553J);
                            break;
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f6553J) == -2) {
                                this.f6553J = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.N = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.N));
                        break;
                    case 36:
                        try {
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.O));
                        break;
                    default:
                        switch (i18) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.B = string;
                                this.C = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i16 = 0;
                                    } else {
                                        String strSubstring = this.B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase(ExifInterface.LONGITUDE_WEST)) {
                                            this.C = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.C = 1;
                                        }
                                        i16 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.B.substring(i16);
                                        if (strSubstring2.length() > 0) {
                                            Float.parseFloat(strSubstring2);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        String strSubstring3 = this.B.substring(i16, iIndexOf2);
                                        String strSubstring4 = this.B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                            break;
                                        } else {
                                            try {
                                                float f17 = Float.parseFloat(strSubstring3);
                                                float f18 = Float.parseFloat(strSubstring4);
                                                if (f17 <= 0.0f || f18 <= 0.0f) {
                                                    break;
                                                } else if (this.C == 1) {
                                                    Math.abs(f18 / f17);
                                                    break;
                                                } else {
                                                    Math.abs(f17 / f18);
                                                    break;
                                                }
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                                break;
                            case 45:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            case 46:
                                this.E = typedArrayObtainStyledAttributes.getFloat(index, this.E);
                                break;
                            case 47:
                                this.F = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                                this.P = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.P);
                                break;
                            case 50:
                                this.Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                                break;
                        }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.X = false;
            this.U = true;
            this.V = true;
            int i16 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i16 == -2 && this.S) {
                this.U = false;
                this.H = 1;
            }
            int i17 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i17 == -2 && this.T) {
                this.V = false;
                this.I = 1;
            }
            if (i16 == 0 || i16 == -1) {
                this.U = false;
                if (i16 == 0 && this.H == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.S = true;
                }
            }
            if (i17 == 0 || i17 == -1) {
                this.V = false;
                if (i17 == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.T = true;
                }
            }
            if (this.f6558c == -1.0f && this.f6554a == -1 && this.f6556b == -1) {
                return;
            }
            this.X = true;
            this.U = true;
            this.V = true;
            if (!(this.f6575k0 instanceof l)) {
                this.f6575k0 = new l();
            }
            ((l) this.f6575k0).A(this.R);
        }

        /* JADX WARN: Removed duplicated region for block: B:119:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:125:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x0080  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r7) {
            /*
                Method dump skipped, instructions count: 261
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.resolveLayoutDirection(int):void");
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f6554a = -1;
            this.f6556b = -1;
            this.f6558c = -1.0f;
            this.f6560d = -1;
            this.f6562e = -1;
            this.f6564f = -1;
            this.f6566g = -1;
            this.f6568h = -1;
            this.f6570i = -1;
            this.f6572j = -1;
            this.f6574k = -1;
            this.f6576l = -1;
            this.f6577m = -1;
            this.f6578n = 0;
            this.f6579o = 0.0f;
            this.f6580p = -1;
            this.f6581q = -1;
            this.f6582r = -1;
            this.f6583s = -1;
            this.f6584t = -1;
            this.f6585u = -1;
            this.f6586v = -1;
            this.f6587w = -1;
            this.f6588x = -1;
            this.f6589y = -1;
            this.f6590z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.f6553J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = true;
            this.V = true;
            this.W = false;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f6555a0 = -1;
            this.f6557b0 = -1;
            this.f6559c0 = -1;
            this.f6561d0 = -1;
            this.f6563e0 = -1;
            this.f6565f0 = -1;
            this.f6567g0 = 0.5f;
            this.f6575k0 = new i();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6554a = -1;
            this.f6556b = -1;
            this.f6558c = -1.0f;
            this.f6560d = -1;
            this.f6562e = -1;
            this.f6564f = -1;
            this.f6566g = -1;
            this.f6568h = -1;
            this.f6570i = -1;
            this.f6572j = -1;
            this.f6574k = -1;
            this.f6576l = -1;
            this.f6577m = -1;
            this.f6578n = 0;
            this.f6579o = 0.0f;
            this.f6580p = -1;
            this.f6581q = -1;
            this.f6582r = -1;
            this.f6583s = -1;
            this.f6584t = -1;
            this.f6585u = -1;
            this.f6586v = -1;
            this.f6587w = -1;
            this.f6588x = -1;
            this.f6589y = -1;
            this.f6590z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.f6553J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = true;
            this.V = true;
            this.W = false;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f6555a0 = -1;
            this.f6557b0 = -1;
            this.f6559c0 = -1;
            this.f6561d0 = -1;
            this.f6563e0 = -1;
            this.f6565f0 = -1;
            this.f6567g0 = 0.5f;
            this.f6575k0 = new i();
        }
    }
}
