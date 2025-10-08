package com.tencent.mm.ui.widget.sortlist;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;
import java.util.Collections;
import q55.b;
import q55.c;
import q55.e;
import q55.f;
import q55.h;
import q55.i;
import q55.j;
import q55.k;
import q55.l;
import q55.m;
import q55.n;
import q55.o;
import q55.p;
import q55.q;
import q55.r;
import q55.s;
import q55.u;
import s55.a;

/* loaded from: classes12.dex */
public class DragSortListView extends ListView {
    public static final /* synthetic */ int B1 = 0;
    public final int A;
    public boolean A1;
    public int B;
    public int C;
    public int D;
    public View[] E;
    public final k F;
    public float G;
    public float H;
    public int I;

    /* renamed from: J */
    public int f199076J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float P;
    public j Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public boolean W;

    /* renamed from: d */
    public View f199077d;

    /* renamed from: e */
    public final Point f199078e;

    /* renamed from: f */
    public final Point f199079f;

    /* renamed from: g */
    public int f199080g;

    /* renamed from: h */
    public boolean f199081h;

    /* renamed from: i */
    public final DataSetObserver f199082i;

    /* renamed from: l1 */
    public final float f199083l1;

    /* renamed from: m */
    public final float f199084m;

    /* renamed from: n */
    public float f199085n;

    /* renamed from: o */
    public int f199086o;

    /* renamed from: p */
    public int f199087p;

    /* renamed from: p0 */
    public p f199088p0;

    /* renamed from: p1 */
    public float f199089p1;

    /* renamed from: q */
    public int f199090q;

    /* renamed from: q1 */
    public h f199091q1;

    /* renamed from: r */
    public final boolean f199092r;

    /* renamed from: r1 */
    public final boolean f199093r1;

    /* renamed from: s */
    public int f199094s;

    /* renamed from: s1 */
    public final m f199095s1;

    /* renamed from: t */
    public int f199096t;

    /* renamed from: t1 */
    public boolean f199097t1;

    /* renamed from: u */
    public int f199098u;

    /* renamed from: u1 */
    public boolean f199099u1;

    /* renamed from: v */
    public i f199100v;

    /* renamed from: v1 */
    public final q f199101v1;

    /* renamed from: w */
    public o f199102w;

    /* renamed from: w1 */
    public final r f199103w1;

    /* renamed from: x */
    public s f199104x;

    /* renamed from: x0 */
    public final MotionEvent f199105x0;

    /* renamed from: x1 */
    public final n f199106x1;

    /* renamed from: y */
    public boolean f199107y;

    /* renamed from: y0 */
    public int f199108y0;

    /* renamed from: y1 */
    public boolean f199109y1;

    /* renamed from: z */
    public int f199110z;

    /* renamed from: z1 */
    public float f199111z1;

    public DragSortListView(Context context, AttributeSet attributeSet) {
        int i16;
        float f16;
        super(context, attributeSet);
        this.f199078e = new Point();
        this.f199079f = new Point();
        this.f199081h = false;
        this.f199084m = 1.0f;
        this.f199085n = 1.0f;
        this.f199092r = false;
        this.f199107y = true;
        this.f199110z = 0;
        this.A = 1;
        this.D = 0;
        this.E = new View[1];
        this.G = 0.33333334f;
        this.H = 0.33333334f;
        this.P = 0.5f;
        this.Q = new e(this);
        this.U = 0;
        this.V = false;
        this.W = false;
        this.f199088p0 = null;
        this.f199108y0 = 0;
        this.f199083l1 = 0.25f;
        this.f199089p1 = 0.0f;
        this.f199093r1 = false;
        this.f199097t1 = false;
        this.f199099u1 = false;
        this.f199101v1 = new q(this, 3, null);
        this.f199111z1 = 0.0f;
        this.A1 = false;
        int i17 = 150;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a.f352105g, 0, 0);
            this.A = Math.max(1, typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 1));
            boolean z16 = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.f199093r1 = z16;
            if (z16) {
                this.f199095s1 = new m(this);
            }
            float f17 = typedArrayObtainStyledAttributes.getFloat(8, 1.0f);
            this.f199084m = f17;
            this.f199085n = f17;
            this.f199107y = typedArrayObtainStyledAttributes.getBoolean(2, this.f199107y);
            float fMax = Math.max(0.0f, Math.min(1.0f, 1.0f - typedArrayObtainStyledAttributes.getFloat(14, 0.75f)));
            this.f199083l1 = fMax;
            this.f199092r = fMax > 0.0f;
            setDragScrollStart(typedArrayObtainStyledAttributes.getFloat(4, this.G));
            this.P = typedArrayObtainStyledAttributes.getFloat(10, this.P);
            int i18 = typedArrayObtainStyledAttributes.getInt(11, 150);
            i16 = typedArrayObtainStyledAttributes.getInt(6, 150);
            if (typedArrayObtainStyledAttributes.getBoolean(17, true)) {
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(12, false);
                int i19 = typedArrayObtainStyledAttributes.getInt(13, 1);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(15, true);
                int i26 = typedArrayObtainStyledAttributes.getInt(5, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(7, 0);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                int color = typedArrayObtainStyledAttributes.getColor(9, -16777216);
                b bVar = new b(this, resourceId, i26, i19, resourceId3, resourceId2);
                bVar.f333374n = z17;
                bVar.f333372i = z18;
                bVar.f333434f = color;
                this.f199088p0 = bVar;
                setOnTouchListener(bVar);
            }
            typedArrayObtainStyledAttributes.recycle();
            i17 = i18;
        } else {
            i16 = 150;
        }
        this.F = new k(this);
        if (i17 > 0) {
            f16 = 0.5f;
            this.f199103w1 = new r(this, 0.5f, i17, null);
        } else {
            f16 = 0.5f;
        }
        if (i16 > 0) {
            this.f199106x1 = new n(this, f16, i16, null);
        }
        this.f199105x0 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        this.f199082i = new f(this);
    }

    public final void b() {
        int firstVisiblePosition = getFirstVisiblePosition();
        int lastVisiblePosition = getLastVisiblePosition();
        int iMin = Math.min(lastVisiblePosition - firstVisiblePosition, ((getCount() - 1) - getFooterViewsCount()) - firstVisiblePosition);
        for (int iMax = Math.max(0, getHeaderViewsCount() - firstVisiblePosition); iMax <= iMin; iMax++) {
            View childAt = getChildAt(iMax);
            if (childAt != null) {
                c(firstVisiblePosition + iMax, childAt, false);
            }
        }
    }

    public final void c(int i16, View view, boolean z16) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iF = (i16 == this.f199094s || i16 == this.f199087p || i16 == this.f199090q) ? f(i16, p(i16, view, z16)) : -2;
        if (iF != layoutParams.height) {
            layoutParams.height = iF;
            view.setLayoutParams(layoutParams);
        }
        if (i16 == this.f199087p || i16 == this.f199090q) {
            int i17 = this.f199094s;
            if (i16 < i17) {
                ((c) view).setGravity(80);
            } else if (i16 > i17) {
                ((c) view).setGravity(48);
            }
        }
        int visibility = view.getVisibility();
        int i18 = (i16 != this.f199094s || this.f199077d == null) ? 0 : 4;
        if (i18 != visibility) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i18));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/sortlist/DragSortListView", "adjustItem", "(ILandroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/widget/sortlist/DragSortListView", "adjustItem", "(ILandroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void d() {
        int firstVisiblePosition = getFirstVisiblePosition();
        if (this.f199094s < firstVisiblePosition) {
            View childAt = getChildAt(0);
            setSelectionFromTop(firstVisiblePosition - 1, (childAt != null ? childAt.getTop() : 0) - getPaddingTop());
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f16;
        super.dispatchDraw(canvas);
        if (this.f199110z != 0) {
            int i16 = this.f199087p;
            if (i16 != this.f199094s) {
                m(i16, canvas);
            }
            int i17 = this.f199090q;
            if (i17 != this.f199087p && i17 != this.f199094s) {
                m(i17, canvas);
            }
        }
        View view = this.f199077d;
        if (view != null) {
            int width = view.getWidth();
            int height = this.f199077d.getHeight();
            int i18 = this.f199078e.x;
            int width2 = getWidth();
            if (i18 < 0) {
                i18 = -i18;
            }
            if (i18 < width2) {
                float f17 = (width2 - i18) / width2;
                f16 = f17 * f17;
            } else {
                f16 = 0.0f;
            }
            int i19 = (int) (this.f199085n * 255.0f * f16);
            canvas.save();
            canvas.translate(r2.x, r2.y);
            canvas.clipRect(0, 0, width, height);
            canvas.saveLayerAlpha(0.0f, 0.0f, width, height, i19, 31);
            this.f199077d.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    public final int f(int i16, int i17) {
        boolean z16 = this.f199092r && this.f199087p != this.f199090q;
        int i18 = this.B;
        int i19 = this.A;
        int i26 = i18 - i19;
        int i27 = (int) (this.f199089p1 * i26);
        int i28 = this.f199094s;
        return i16 == i28 ? i28 == this.f199087p ? z16 ? i27 + i19 : i18 : i28 == this.f199090q ? i18 - i27 : i19 : i16 == this.f199087p ? z16 ? i17 + i27 : i17 + i26 : i16 == this.f199090q ? (i17 + i26) - i27 : i17;
    }

    public void g() {
        if (this.f199110z == 4) {
            this.F.b(true);
            h();
            this.f199094s = -1;
            this.f199087p = -1;
            this.f199090q = -1;
            this.f199086o = -1;
            b();
            if (this.W) {
                this.f199110z = 3;
            } else {
                this.f199110z = 0;
            }
        }
    }

    public float getFloatAlpha() {
        return this.f199085n;
    }

    public ListAdapter getInputAdapter() {
        h hVar = this.f199091q1;
        if (hVar == null) {
            return null;
        }
        return hVar.f333391d;
    }

    public final void h() {
        View view = this.f199077d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/sortlist/DragSortListView", "destroyFloatView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/widget/sortlist/DragSortListView", "destroyFloatView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            p pVar = this.f199088p0;
            if (pVar != null) {
                View view2 = this.f199077d;
                u uVar = (u) pVar;
                uVar.getClass();
                if (view2 instanceof ImageView) {
                    ((ImageView) view2).setImageDrawable(null);
                }
                kk.c("MicroMsg.SimpleFloatViewManager", "bitmap recycle %s", uVar.f333432d.toString());
                uVar.f333432d.recycle();
                uVar.f333432d = null;
            }
            this.f199077d = null;
            invalidate();
        }
    }

    public final void i() {
        this.f199108y0 = 0;
        this.W = false;
        if (this.f199110z == 3) {
            this.f199110z = 0;
        }
        this.f199085n = this.f199084m;
        this.A1 = false;
        q qVar = this.f199101v1;
        qVar.f333412a.clear();
        qVar.f333413b.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x02a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(int r19, android.view.View r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.sortlist.DragSortListView.j(int, android.view.View, boolean):void");
    }

    public final void k(boolean z16) {
        int firstVisiblePosition = getFirstVisiblePosition() + (getChildCount() / 2);
        View childAt = getChildAt(getChildCount() / 2);
        if (childAt == null) {
            return;
        }
        j(firstVisiblePosition, childAt, z16);
    }

    public final void l(int i16) {
        this.f199110z = 1;
        s sVar = this.f199104x;
        if (sVar != null) {
            sVar.remove(i16);
        }
        h();
        d();
        this.f199094s = -1;
        this.f199087p = -1;
        this.f199090q = -1;
        this.f199086o = -1;
        if (this.W) {
            this.f199110z = 3;
        } else {
            this.f199110z = 0;
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public void layoutChildren() {
        super.layoutChildren();
        View view = this.f199077d;
        if (view != null) {
            if (view.isLayoutRequested() && !this.f199081h) {
                s();
            }
            View view2 = this.f199077d;
            view2.layout(0, 0, view2.getMeasuredWidth(), this.f199077d.getMeasuredHeight());
            this.f199081h = false;
        }
    }

    public final void m(int i16, Canvas canvas) {
        ViewGroup viewGroup;
        int i17;
        int top;
        Drawable divider = getDivider();
        int dividerHeight = getDividerHeight();
        if (divider == null || dividerHeight == 0 || (viewGroup = (ViewGroup) getChildAt(i16 - getFirstVisiblePosition())) == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int height = viewGroup.getChildAt(0).getHeight();
        if (i16 > this.f199094s) {
            top = viewGroup.getTop() + height;
            i17 = dividerHeight + top;
        } else {
            int bottom = viewGroup.getBottom() - height;
            int i18 = bottom - dividerHeight;
            i17 = bottom;
            top = i18;
        }
        canvas.save();
        canvas.clipRect(paddingLeft, top, width, i17);
        divider.setBounds(paddingLeft, top, width, i17);
        divider.draw(canvas);
        canvas.restore();
    }

    public final void n() {
        int i16;
        this.f199110z = 2;
        if (this.f199102w != null && (i16 = this.f199086o) >= 0 && i16 < getCount()) {
            int headerViewsCount = getHeaderViewsCount();
            this.f199102w.a(this.f199094s - headerViewsCount, this.f199086o - headerViewsCount);
        }
        h();
        d();
        this.f199094s = -1;
        this.f199087p = -1;
        this.f199090q = -1;
        this.f199086o = -1;
        b();
        if (this.W) {
            this.f199110z = 3;
        } else {
            this.f199110z = 0;
        }
    }

    public final int o(int i16) {
        View view;
        if (i16 == this.f199094s) {
            return 0;
        }
        View childAt = getChildAt(i16 - getFirstVisiblePosition());
        if (childAt != null) {
            return p(i16, childAt, false);
        }
        q qVar = this.f199101v1;
        int i17 = qVar.f333412a.get(i16, -1);
        if (i17 != -1) {
            return i17;
        }
        ListAdapter adapter = getAdapter();
        int itemViewType = adapter.getItemViewType(i16);
        int viewTypeCount = adapter.getViewTypeCount();
        if (viewTypeCount != this.E.length) {
            this.E = new View[viewTypeCount];
        }
        if (itemViewType >= 0) {
            View view2 = this.E[itemViewType];
            if (view2 == null) {
                view = adapter.getView(i16, null, this);
                this.E[itemViewType] = view;
            } else {
                view = adapter.getView(i16, view2, this);
            }
        } else {
            view = adapter.getView(i16, null, this);
        }
        int iP = p(i16, view, true);
        SparseIntArray sparseIntArray = qVar.f333412a;
        int i18 = sparseIntArray.get(i16, -1);
        if (i18 != iP) {
            ArrayList arrayList = qVar.f333413b;
            if (i18 != -1) {
                arrayList.remove(Integer.valueOf(i16));
            } else if (sparseIntArray.size() == qVar.f333414c) {
                sparseIntArray.delete(((Integer) arrayList.remove(0)).intValue());
            }
            sparseIntArray.put(i16, iP);
            arrayList.add(Integer.valueOf(i16));
        }
        return iP;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f199093r1) {
            m mVar = this.f199095s1;
            if (mVar.f333405e) {
                StringBuilder sb6 = mVar.f333401a;
                sb6.append("<DSLVState>\n");
                DragSortListView dragSortListView = mVar.f333406f;
                int childCount = dragSortListView.getChildCount();
                int firstVisiblePosition = dragSortListView.getFirstVisiblePosition();
                sb6.append("    <Positions>");
                for (int i16 = 0; i16 < childCount; i16++) {
                    sb6.append(firstVisiblePosition + i16);
                    sb6.append(",");
                }
                sb6.append("</Positions>\n");
                sb6.append("    <Tops>");
                for (int i17 = 0; i17 < childCount; i17++) {
                    sb6.append(dragSortListView.getChildAt(i17).getTop());
                    sb6.append(",");
                }
                sb6.append("</Tops>\n");
                sb6.append("    <Bottoms>");
                for (int i18 = 0; i18 < childCount; i18++) {
                    sb6.append(dragSortListView.getChildAt(i18).getBottom());
                    sb6.append(",");
                }
                sb6.append("</Bottoms>\n");
                sb6.append("    <FirstExpPos>");
                sb6.append(dragSortListView.f199087p);
                sb6.append("</FirstExpPos>\n");
                sb6.append("    <FirstExpBlankHeight>");
                sb6.append(dragSortListView.q(dragSortListView.f199087p) - dragSortListView.o(dragSortListView.f199087p));
                sb6.append("</FirstExpBlankHeight>\n");
                sb6.append("    <SecondExpPos>");
                sb6.append(dragSortListView.f199090q);
                sb6.append("</SecondExpPos>\n");
                sb6.append("    <SecondExpBlankHeight>");
                sb6.append(dragSortListView.q(dragSortListView.f199090q) - dragSortListView.o(dragSortListView.f199090q));
                sb6.append("</SecondExpBlankHeight>\n");
                sb6.append("    <SrcPos>");
                sb6.append(dragSortListView.f199094s);
                sb6.append("</SrcPos>\n");
                sb6.append("    <SrcHeight>");
                sb6.append(dragSortListView.B + dragSortListView.getDividerHeight());
                sb6.append("</SrcHeight>\n");
                sb6.append("    <ViewHeight>");
                sb6.append(dragSortListView.getHeight());
                sb6.append("</ViewHeight>\n");
                sb6.append("    <LastY>");
                sb6.append(dragSortListView.T);
                sb6.append("</LastY>\n");
                sb6.append("    <FloatY>");
                sb6.append(dragSortListView.f199080g);
                sb6.append("</FloatY>\n");
                sb6.append("    <ShuffleEdges>");
                for (int i19 = 0; i19 < childCount; i19++) {
                    sb6.append(dragSortListView.r(firstVisiblePosition + i19, dragSortListView.getChildAt(i19).getTop()));
                    sb6.append(",");
                }
                sb6.append("</ShuffleEdges>\n");
                sb6.append("</DSLVState>\n");
                int i26 = mVar.f333403c + 1;
                mVar.f333403c = i26;
                if (i26 > 1000) {
                    mVar.a();
                    mVar.f333403c = 0;
                }
            }
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z16;
        if (!this.f199107y) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        v(motionEvent);
        this.V = true;
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            if (this.f199110z != 0) {
                this.f199099u1 = true;
                return true;
            }
            this.W = true;
        }
        if (this.f199077d != null) {
            z16 = true;
        } else {
            if (super.onInterceptTouchEvent(motionEvent)) {
                this.A1 = true;
                z16 = true;
            } else {
                z16 = false;
            }
            if (action == 1 || action == 3) {
                i();
            } else if (z16) {
                this.f199108y0 = 1;
            } else {
                this.f199108y0 = 2;
            }
        }
        if (action == 1 || action == 3) {
            this.W = false;
        }
        return z16;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        View view = this.f199077d;
        if (view != null) {
            if (view.isLayoutRequested()) {
                s();
            }
            this.f199081h = true;
        }
        this.D = i16;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        y();
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z16 = false;
        if (this.f199099u1) {
            this.f199099u1 = false;
            return false;
        }
        if (!this.f199107y) {
            return super.onTouchEvent(motionEvent);
        }
        boolean z17 = this.V;
        this.V = false;
        if (!z17) {
            v(motionEvent);
        }
        int i16 = this.f199110z;
        if (i16 != 4) {
            if (i16 == 0 && super.onTouchEvent(motionEvent)) {
                z16 = true;
            }
            int action = motionEvent.getAction() & 255;
            if (action == 1 || action == 3) {
                i();
            } else if (z16) {
                this.f199108y0 = 1;
            }
            return z16;
        }
        int action2 = motionEvent.getAction() & 255;
        if (action2 == 1) {
            if (this.f199110z == 4) {
                this.f199109y1 = false;
                x(false, 0.0f);
            }
            i();
            return true;
        }
        if (action2 != 2) {
            if (action2 != 3) {
                return true;
            }
            if (this.f199110z == 4) {
                g();
            }
            i();
            return true;
        }
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        Point point = this.f199078e;
        point.x = x16 - this.f199096t;
        point.y = y16 - this.f199098u;
        k(true);
        int iMin = Math.min(y16, this.f199080g + this.C);
        int iMax = Math.max(y16, this.f199080g - this.C);
        k kVar = this.F;
        boolean z18 = kVar.f333399m;
        int i17 = z18 ? kVar.f333397h : -1;
        int i18 = this.T;
        DragSortListView dragSortListView = kVar.f333400n;
        if (iMin > i18 && iMin > this.f199076J && i17 != 1) {
            if (i17 != -1) {
                kVar.b(true);
            }
            if (kVar.f333399m) {
                return true;
            }
            kVar.f333393d = false;
            kVar.f333399m = true;
            kVar.f333394e = SystemClock.uptimeMillis();
            kVar.f333397h = 1;
            dragSortListView.post(kVar);
            return true;
        }
        if (iMax >= i18 || iMax >= this.I || i17 == 0) {
            if (iMax < this.I || iMin > this.f199076J || !z18) {
                return true;
            }
            kVar.b(true);
            return true;
        }
        if (i17 != -1) {
            kVar.b(true);
        }
        if (kVar.f333399m) {
            return true;
        }
        kVar.f333393d = false;
        kVar.f333399m = true;
        kVar.f333394e = SystemClock.uptimeMillis();
        kVar.f333397h = 0;
        dragSortListView.post(kVar);
        return true;
    }

    public final int p(int i16, View view, boolean z16) {
        int i17;
        if (i16 == this.f199094s) {
            return 0;
        }
        if (i16 >= getHeaderViewsCount() && i16 < getCount() - getFooterViewsCount()) {
            view = ((ViewGroup) view).getChildAt(0);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (i17 = layoutParams.height) > 0) {
            return i17;
        }
        int height = view.getHeight();
        if (height != 0 && !z16) {
            return height;
        }
        t(view);
        return view.getMeasuredHeight();
    }

    public final int q(int i16) {
        View childAt = getChildAt(i16 - getFirstVisiblePosition());
        return childAt != null ? childAt.getHeight() : f(i16, o(i16));
    }

    public final int r(int i16, int i17) {
        int headerViewsCount = getHeaderViewsCount();
        int footerViewsCount = getFooterViewsCount();
        if (i16 <= headerViewsCount || i16 >= getCount() - footerViewsCount) {
            return i17;
        }
        int dividerHeight = getDividerHeight();
        int i18 = this.B - this.A;
        int iO = o(i16);
        int iQ = q(i16);
        int i19 = this.f199090q;
        int i26 = this.f199094s;
        if (i19 <= i26) {
            if (i16 != i19 || this.f199087p == i19) {
                if (i16 > i19 && i16 <= i26) {
                }
            } else if (i16 == i26) {
                i17 += iQ;
                i18 = this.B;
            } else {
                i17 += iQ - iO;
            }
            i17 -= i18;
        } else if (i16 > i26 && i16 <= this.f199087p) {
            i17 += i18;
        } else if (i16 == i19 && this.f199087p != i19) {
            i17 += iQ - iO;
        }
        return i16 <= i26 ? i17 + (((this.B - dividerHeight) - o(i16 - 1)) / 2) : i17 + (((iO - dividerHeight) - this.B) / 2);
    }

    @Override // android.widget.AbsListView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f199097t1) {
            return;
        }
        super.requestLayout();
    }

    public final void s() {
        View view = this.f199077d;
        if (view != null) {
            t(view);
            int measuredHeight = this.f199077d.getMeasuredHeight();
            this.B = measuredHeight;
            this.C = measuredHeight / 2;
        }
    }

    public void setDragEnabled(boolean z16) {
        this.f199107y = z16;
    }

    public void setDragListener(i iVar) {
        this.f199100v = iVar;
    }

    public void setDragScrollProfile(j jVar) {
        if (jVar != null) {
            this.Q = jVar;
        }
    }

    public void setDragScrollStart(float f16) {
        if (f16 > 0.5f) {
            this.H = 0.5f;
        } else {
            this.H = f16;
        }
        if (f16 > 0.5f) {
            this.G = 0.5f;
        } else {
            this.G = f16;
        }
        if (getHeight() != 0) {
            y();
        }
    }

    public void setDragSortListener(l lVar) {
        setDropListener(lVar);
        setDragListener(lVar);
        setRemoveListener(lVar);
    }

    public void setDropListener(o oVar) {
        this.f199102w = oVar;
    }

    public void setFloatAlpha(float f16) {
        this.f199085n = f16;
    }

    public void setFloatViewManager(p pVar) {
        this.f199088p0 = pVar;
    }

    public void setMaxScrollSpeed(float f16) {
        this.P = f16;
    }

    public void setRemoveListener(s sVar) {
        this.f199104x = sVar;
    }

    public final void t(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new AbsListView.LayoutParams(-1, -2);
            view.setLayoutParams(layoutParams);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.D, getListPaddingLeft() + getListPaddingRight(), layoutParams.width);
        int i16 = layoutParams.height;
        view.measure(childMeasureSpec, i16 > 0 ? View.MeasureSpec.makeMeasureSpec(i16, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    public void u(int i16, float f16) {
        int i17 = this.f199110z;
        if (i17 == 0 || i17 == 4) {
            if (i17 == 0) {
                int headerViewsCount = getHeaderViewsCount() + i16;
                this.f199094s = headerViewsCount;
                this.f199087p = headerViewsCount;
                this.f199090q = headerViewsCount;
                this.f199086o = headerViewsCount;
                View childAt = getChildAt(headerViewsCount - getFirstVisiblePosition());
                if (childAt != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/ui/widget/sortlist/DragSortListView", "removeItem", "(IF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(childAt, "com/tencent/mm/ui/widget/sortlist/DragSortListView", "removeItem", "(IF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            this.f199110z = 1;
            this.f199111z1 = f16;
            if (this.W) {
                int i18 = this.f199108y0;
                MotionEvent motionEvent = this.f199105x0;
                if (i18 == 1) {
                    super.onTouchEvent(motionEvent);
                } else if (i18 == 2) {
                    super.onInterceptTouchEvent(motionEvent);
                }
            }
            r rVar = this.f199103w1;
            if (rVar == null) {
                l(i16);
                return;
            }
            rVar.f333423d = SystemClock.uptimeMillis();
            rVar.f333430n = false;
            rVar.c();
            rVar.f333431o.post(rVar);
        }
    }

    public final void v(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            this.T = this.S;
        }
        this.R = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        this.S = y16;
        if (action == 0) {
            this.T = y16;
        }
        motionEvent.getRawX();
        motionEvent.getRawY();
    }

    public boolean w(int i16, int i17, int i18, int i19) {
        p pVar;
        ImageView imageView;
        if (!this.W || (pVar = this.f199088p0) == null) {
            return false;
        }
        u uVar = (u) pVar;
        ListView listView = uVar.f333435g;
        View childAt = listView.getChildAt((i16 + listView.getHeaderViewsCount()) - listView.getFirstVisiblePosition());
        if (childAt == null) {
            imageView = null;
        } else {
            childAt.setPressed(false);
            childAt.setDrawingCacheEnabled(true);
            Bitmap drawingCache = childAt.getDrawingCache();
            ArrayList arrayList = new ArrayList();
            arrayList.add(drawingCache);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/widget/sortlist/SimpleFloatViewManager", "onCreateFloatView", "(I)Landroid/view/View;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/ui/widget/sortlist/SimpleFloatViewManager", "onCreateFloatView", "(I)Landroid/view/View;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;");
            uVar.f333432d = bitmapCreateBitmap;
            childAt.setDrawingCacheEnabled(false);
            if (uVar.f333433e == null) {
                uVar.f333433e = new ImageView(listView.getContext());
            }
            uVar.f333433e.setBackgroundColor(uVar.f333434f);
            uVar.f333433e.setPadding(0, 0, 0, 0);
            uVar.f333433e.setImageBitmap(uVar.f333432d);
            uVar.f333433e.setLayoutParams(new ViewGroup.LayoutParams(childAt.getWidth(), childAt.getHeight()));
            imageView = uVar.f333433e;
        }
        if (imageView == null || this.f199110z != 0 || !this.W || this.f199077d != null || !this.f199107y) {
            return false;
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        int headerViewsCount = i16 + getHeaderViewsCount();
        this.f199087p = headerViewsCount;
        this.f199090q = headerViewsCount;
        this.f199094s = headerViewsCount;
        this.f199086o = headerViewsCount;
        this.f199110z = 4;
        this.U = 0 | i17;
        this.f199077d = imageView;
        s();
        this.f199096t = i18;
        this.f199098u = i19;
        int i26 = this.S;
        Point point = this.f199078e;
        point.x = this.R - i18;
        point.y = i26 - i19;
        View childAt2 = getChildAt(this.f199094s - getFirstVisiblePosition());
        if (childAt2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(childAt2, arrayList2.toArray(), "com/tencent/mm/ui/widget/sortlist/DragSortListView", "startDrag", "(ILandroid/view/View;III)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            childAt2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(childAt2, "com/tencent/mm/ui/widget/sortlist/DragSortListView", "startDrag", "(ILandroid/view/View;III)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f199093r1) {
            m mVar = this.f199095s1;
            mVar.f333401a.append("<DSLVStates>\n");
            mVar.f333404d = 0;
            mVar.f333405e = true;
        }
        int i27 = this.f199108y0;
        MotionEvent motionEvent = this.f199105x0;
        if (i27 == 1) {
            super.onTouchEvent(motionEvent);
        } else if (i27 == 2) {
            super.onInterceptTouchEvent(motionEvent);
        }
        requestLayout();
        return true;
    }

    public boolean x(boolean z16, float f16) {
        if (this.f199077d == null) {
            return false;
        }
        this.F.b(true);
        if (z16) {
            u(this.f199094s - getHeaderViewsCount(), f16);
        } else {
            n nVar = this.f199106x1;
            if (nVar != null) {
                nVar.f333423d = SystemClock.uptimeMillis();
                nVar.f333430n = false;
                nVar.d();
                nVar.f333431o.post(nVar);
            } else {
                n();
            }
        }
        if (this.f199093r1) {
            m mVar = this.f199095s1;
            if (mVar.f333405e) {
                mVar.f333401a.append("</DSLVStates>\n");
                mVar.a();
                mVar.f333405e = false;
            }
        }
        return true;
    }

    public final void y() {
        int paddingTop = getPaddingTop();
        float height = (getHeight() - paddingTop) - getPaddingBottom();
        float f16 = paddingTop;
        float f17 = (this.G * height) + f16;
        this.L = f17;
        float f18 = ((1.0f - this.H) * height) + f16;
        this.K = f18;
        this.I = (int) f17;
        this.f199076J = (int) f18;
        this.M = f17 - f16;
        this.N = (paddingTop + r1) - f18;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        if (listAdapter != null) {
            this.f199091q1 = new h(this, listAdapter, null);
            listAdapter.registerDataSetObserver(this.f199082i);
            if (listAdapter instanceof o) {
                setDropListener((o) listAdapter);
            }
            if (listAdapter instanceof i) {
                setDragListener((i) listAdapter);
            }
            if (listAdapter instanceof s) {
                setRemoveListener((s) listAdapter);
            }
        } else {
            this.f199091q1 = null;
        }
        super.setAdapter((ListAdapter) this.f199091q1);
    }
}
