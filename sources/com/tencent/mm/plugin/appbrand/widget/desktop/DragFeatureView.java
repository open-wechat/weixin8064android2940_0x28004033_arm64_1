package com.tencent.mm.plugin.appbrand.widget.desktop;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import td1.f0;
import td1.g0;
import td1.h;
import td1.h0;
import td1.i0;
import td1.k0;
import td1.n0;
import td1.q0;
import td1.z;
import ud1.c;
import ud1.f;
import ud1.g;
import w71.m;

/* loaded from: classes9.dex */
public abstract class DragFeatureView extends FrameLayout implements GestureDetector.OnGestureListener, View.OnTouchListener {
    public static float F = Float.MAX_VALUE;
    public boolean A;
    public Runnable B;
    public final Rect C;
    public final Paint D;
    public final Animator.AnimatorListener E;

    /* renamed from: d */
    public final int f85852d;

    /* renamed from: e */
    public Runnable f85853e;

    /* renamed from: f */
    public c f85854f;

    /* renamed from: g */
    public RecyclerView f85855g;

    /* renamed from: h */
    public GestureDetector f85856h;

    /* renamed from: i */
    public h3 f85857i;

    /* renamed from: m */
    public int f85858m;

    /* renamed from: n */
    public Vibrator f85859n;

    /* renamed from: o */
    public View f85860o;

    /* renamed from: p */
    public final Rect f85861p;

    /* renamed from: q */
    public final Rect f85862q;

    /* renamed from: r */
    public final Rect f85863r;

    /* renamed from: s */
    public final Vibrator f85864s;

    /* renamed from: t */
    public boolean f85865t;

    /* renamed from: u */
    public i0 f85866u;

    /* renamed from: v */
    public i0 f85867v;

    /* renamed from: w */
    public boolean f85868w;

    /* renamed from: x */
    public boolean f85869x;

    /* renamed from: y */
    public boolean f85870y;

    /* renamed from: z */
    public boolean f85871z;

    public DragFeatureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f85852d = a.f(getContext(), R.dimen.ma) + a.f(getContext(), R.dimen.m_);
        this.f85858m = -1;
        this.f85861p = new Rect();
        this.f85862q = new Rect();
        this.f85863r = new Rect();
        this.f85864s = (Vibrator) getContext().getSystemService("vibrator");
        this.f85865t = true;
        this.f85868w = false;
        this.f85869x = false;
        this.f85870y = false;
        this.f85871z = true;
        this.A = false;
        this.C = new Rect();
        this.D = new Paint();
        this.E = new h0(this);
        g(context);
    }

    private void setItemDragCallback(c cVar) {
        this.f85854f = cVar;
    }

    public abstract c a(h3 h3Var);

    public boolean b(MotionEvent motionEvent) {
        if (getTopScrollRect().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            if (this.B == null) {
                f0 f0Var = new f0(this, true);
                this.B = f0Var;
                postDelayed(f0Var, 250L);
            }
            return true;
        }
        if (getBottomScrollRect().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            if (this.B == null) {
                f0 f0Var2 = new f0(this, false);
                this.B = f0Var2;
                postDelayed(f0Var2, 250L);
            }
            return true;
        }
        if (!getRubbishRect().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return false;
        }
        removeCallbacks(this.f85853e);
        removeCallbacks(this.B);
        this.B = null;
        return true;
    }

    public final boolean c(float f16, float f17) {
        int i16 = (int) f17;
        return getRubbishRect().contains((int) f16, i16) || getRubbishRect().top < i16;
    }

    public final boolean d(float f16) {
        return this.f85866u.getVisibility() == 0 && f16 < ((float) getRubbishRect().centerX());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.D;
        paint.setStyle(style);
        paint.setColor(-65536);
        Rect rect = this.f85861p;
        if (rect != null) {
            canvas.drawRect(rect, paint);
        }
        paint.setColor(-16711936);
        Rect rect2 = this.f85862q;
        if (rect2 != null) {
            canvas.drawRect(rect2, paint);
        }
    }

    public void e(boolean z16) {
        m2.j("MicroMsg.DragFeatureView", "enableStar %b", Boolean.valueOf(z16));
        this.f85866u.setVisibility(z16 ? 0 : 8);
        this.f85866u.getParent().requestLayout();
    }

    public h3 f(float f16, float f17, boolean z16) {
        int i16 = (int) f16;
        int i17 = (int) f17;
        if (this.f85861p.contains(i16, i17)) {
            return null;
        }
        for (int i18 = 0; i18 < getRecyclerView().getChildCount(); i18++) {
            h3 h3VarV0 = getRecyclerView().v0(getRecyclerView().getChildAt(i18));
            View view = h3VarV0.itemView;
            Rect rect = this.C;
            view.getGlobalVisibleRect(rect);
            if (rect.contains(i16, i17)) {
                return h3VarV0;
            }
        }
        this.f85862q.contains(i16, i17);
        return null;
    }

    public final void g(Context context) {
        setVisibility(8);
        this.f85856h = new GestureDetector(context, this);
        this.f85859n = (Vibrator) context.getSystemService("vibrator");
        RoundedCornerFrameLayout roundedCornerFrameLayout = new RoundedCornerFrameLayout(getContext());
        float f16 = a.f(getContext(), R.dimen.dv);
        roundedCornerFrameLayout.b(f16, f16, 0.0f, 0.0f);
        roundedCornerFrameLayout.setId(R.id.m8i);
        int i16 = this.f85852d;
        roundedCornerFrameLayout.setTranslationY(i16);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, i16);
        layoutParams.gravity = 80;
        roundedCornerFrameLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        roundedCornerFrameLayout.addView(linearLayout);
        i0 i0Var = new i0(getContext());
        this.f85866u = i0Var;
        i0Var.c(R.raw.appbrand_icon_star_off, R.raw.appbrand_icon_star_on, R.string.l0, R.string.l1, R.color.d4, R.color.d5);
        linearLayout.addView(this.f85866u);
        i0 i0Var2 = new i0(getContext());
        this.f85867v = i0Var2;
        i0Var2.c(R.raw.icons_filled_delete, R.raw.icons_filled_delete_on, R.string.kz, R.string.l2, R.color.d0, R.color.d1);
        linearLayout.addView(this.f85867v);
        addView(roundedCornerFrameLayout);
    }

    public Rect getBottomScrollRect() {
        return this.f85861p;
    }

    public c getItemDragCallback() {
        return this.f85854f;
    }

    public q0 getRecyclerScrollComputer() {
        return null;
    }

    public RecyclerView getRecyclerView() {
        return this.f85855g;
    }

    public Rect getRubbishRect() {
        return this.f85863r;
    }

    public Rect getTopScrollRect() {
        return this.f85862q;
    }

    public void h(h3 h3Var, int i16) {
        if (getVisibility() == 8) {
            return;
        }
        m2.j("MicroMsg.DragFeatureView", "onBindViewHolder %d %d", Integer.valueOf(this.f85858m), Integer.valueOf(i16));
        if (this.f85858m == i16) {
            View view = h3Var.itemView;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = h3Var.itemView;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void i() {
        m2.j("MicroMsg.DragFeatureView", "resetRubbishView", null);
        this.f85868w = false;
        this.f85866u.b(false);
        this.f85867v.b(false);
    }

    public final void j(boolean z16) {
        m2.j("MicroMsg.DragFeatureView", "resetStatus %b", Boolean.valueOf(z16));
        removeCallbacks(this.f85853e);
        removeCallbacks(this.B);
        setRubbishViewVisible(8);
        int i16 = this.f85858m;
        this.f85858m = -1;
        this.f85868w = false;
        ((f) this.f85854f).b(getRecyclerView(), this.f85857i, i16, z16, true, new g0(this));
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        Rect rect = this.f85861p;
        getGlobalVisibleRect(rect);
        int i26 = rect.left;
        int i27 = rect.bottom;
        int i28 = this.f85852d;
        rect.set(i26, i27 - (i28 * 2), rect.right, i27 - i28);
        RecyclerView recyclerView = getRecyclerView();
        Rect rect2 = this.f85862q;
        recyclerView.getGlobalVisibleRect(rect2);
        rect2.set(rect2.left, 0, rect2.right, rect2.top + i28);
        findViewById(R.id.m8i).getGlobalVisibleRect(this.f85863r);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        View view;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        View view2 = null;
        if (this.f85870y) {
            m2.s("MicroMsg.DragFeatureView", "DragFeatureView onLongPress is in long press and ignore", null);
            this.f85870y = false;
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
            return;
        }
        m2.j("MicroMsg.DragFeatureView", m.NAME, null);
        h3 h3VarF = f(motionEvent.getRawX(), motionEvent.getRawY(), true);
        if (h3VarF == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
            return;
        }
        this.f85870y = true;
        setItemDragCallback(a(h3VarF));
        c cVar = this.f85854f;
        getRecyclerView();
        if (((f) cVar).f372174d == null || h3VarF.getItemViewType() == 2 || h3VarF.getItemViewType() == 1) {
            c cVar2 = this.f85854f;
            RecyclerView recyclerView = getRecyclerView();
            f fVar = (f) cVar2;
            fVar.getClass();
            View view3 = h3VarF.itemView;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/helper/ItemMoveHelper", "makeFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/widget/desktop/helper/ItemMoveHelper", "makeFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewM = ((h) fVar.f372174d).f363647a.m(recyclerView, (z) h3VarF);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(viewM, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/helper/ItemMoveHelper", "makeFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewM.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(viewM, "com/tencent/mm/plugin/appbrand/widget/desktop/helper/ItemMoveHelper", "makeFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewM.setScaleX(1.0f);
            viewM.setScaleY(1.0f);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewM, arrayList4.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/helper/ItemMoveHelper", "makeFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewM.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewM, "com/tencent/mm/plugin/appbrand/widget/desktop/helper/ItemMoveHelper", "makeFloatView", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fVar.f372172b = viewM;
            FrameLayout frameLayout = fVar.f372171a;
            frameLayout.addView(viewM);
            m2.j("MicroMsg.ItemMoveHelper", "[onDragBegin] position:" + h3VarF.getAdapterPosition(), null);
            if (h3VarF.getAdapterPosition() >= 0 || (view = fVar.f372172b) == null) {
                g gVar = fVar.f372176f;
                if (gVar != null) {
                    List list = fVar.f372173c;
                    if (list.size() > h3VarF.getAdapterPosition()) {
                        Object obj = list.get(h3VarF.getAdapterPosition());
                        int adapterPosition = h3VarF.getAdapterPosition();
                        k0 k0Var = ((td1.g) gVar).f363645a.H;
                        if (k0Var != null) {
                            k0Var.f(adapterPosition, true, false);
                        }
                        if (obj instanceof n0) {
                            n0 n0Var = (n0) obj;
                            n0 n0Var2 = new n0(n0Var.f363665b);
                            n0Var2.f363664a = n0Var.f363664a;
                            obj = n0Var2;
                        }
                        fVar.f372175e = obj;
                        int adapterPosition2 = h3VarF.getAdapterPosition();
                        fVar.f372177g = adapterPosition2;
                        fVar.f372178h = adapterPosition2;
                    }
                }
                view2 = fVar.f372172b;
            } else {
                frameLayout.removeView(view);
                fVar.f372172b = null;
            }
            this.f85860o = view2;
            if (view2 != null) {
                setVisibility(8);
                this.f85858m = h3VarF.getAdapterPosition();
                this.f85857i = h3VarF;
                announceForAccessibility(getContext().getString(R.string.kx));
                this.f85859n.vibrate(30L);
                setRubbishViewVisible(0);
                setVisibility(0);
            } else {
                setRubbishViewVisible(8);
                setVisibility(8);
            }
        } else {
            setVisibility(8);
        }
        motionEvent.setAction(0);
        GestureDetector gestureDetector = this.f85856h;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(motionEvent);
        Collections.reverse(arrayList5);
        ie0.a.d(gestureDetector, arrayList5.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", m.NAME, "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList5.get(0)), "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", m.NAME, "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        motionEvent.setAction(3);
        GestureDetector gestureDetector2 = this.f85856h;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(motionEvent);
        Collections.reverse(arrayList6);
        ie0.a.d(gestureDetector2, arrayList6.toArray(), "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", m.NAME, "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector2, gestureDetector2.onTouchEvent((MotionEvent) arrayList6.get(0)), "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", m.NAME, "(Landroid/view/MotionEvent;)V", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x003d  */
    @Override // android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onScroll(android.view.MotionEvent r24, android.view.MotionEvent r25, float r26, float r27) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/widget/desktop/DragFeatureView", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00c2  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        this.f85855g = recyclerView;
    }

    public void setRecyclerViewScrollComputer(q0 q0Var) {
    }

    public void setRubbishViewVisible(int i16) {
        View viewFindViewById = findViewById(R.id.m8i);
        if (viewFindViewById == null) {
            return;
        }
        m2.j("MicroMsg.DragFeatureView", "setRubbishViewVisible %d", Integer.valueOf(i16));
        Animator.AnimatorListener animatorListener = this.E;
        if (i16 == 0) {
            viewFindViewById.requestLayout();
            viewFindViewById.animate().translationY(0.0f).setDuration(300L).setListener(animatorListener).start();
        } else {
            this.A = true;
            viewFindViewById.animate().translationY(viewFindViewById.getHeight()).setDuration(300L).setListener(animatorListener).start();
        }
    }

    public void setTouchEnabled(boolean z16) {
        this.f85865t = z16;
    }

    public DragFeatureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f85852d = a.f(getContext(), R.dimen.ma) + a.f(getContext(), R.dimen.m_);
        this.f85858m = -1;
        this.f85861p = new Rect();
        this.f85862q = new Rect();
        this.f85863r = new Rect();
        this.f85864s = (Vibrator) getContext().getSystemService("vibrator");
        this.f85865t = true;
        this.f85868w = false;
        this.f85869x = false;
        this.f85870y = false;
        this.f85871z = true;
        this.A = false;
        this.C = new Rect();
        this.D = new Paint();
        this.E = new h0(this);
        g(context);
    }
}
