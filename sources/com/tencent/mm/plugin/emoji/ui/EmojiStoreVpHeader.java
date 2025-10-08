package com.tencent.mm.plugin.emoji.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMDotView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.of0;
import wq4.pf0;
import wq4.rf0;

/* loaded from: classes10.dex */
public class EmojiStoreVpHeader extends LinearLayout implements ViewPager.OnPageChangeListener {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f92445q = 0;

    /* renamed from: d, reason: collision with root package name */
    public MMDotView f92446d;

    /* renamed from: e, reason: collision with root package name */
    public ViewPager f92447e;

    /* renamed from: f, reason: collision with root package name */
    public View f92448f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f92449g;

    /* renamed from: h, reason: collision with root package name */
    public View f92450h;

    /* renamed from: i, reason: collision with root package name */
    public ot1.c0 f92451i;

    /* renamed from: m, reason: collision with root package name */
    public float f92452m;

    /* renamed from: n, reason: collision with root package name */
    public float f92453n;

    /* renamed from: o, reason: collision with root package name */
    public h3 f92454o;

    /* renamed from: p, reason: collision with root package name */
    public volatile boolean f92455p;

    public EmojiStoreVpHeader(Context context) {
        super(context);
        setOrientation(1);
    }

    public static int[] a(Context context) {
        int[] iArr = new int[2];
        if (context instanceof Activity) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            iArr[0] = displayMetrics.widthPixels;
            iArr[1] = displayMetrics.heightPixels;
        } else {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            iArr[0] = defaultDisplay.getWidth();
            iArr[1] = defaultDisplay.getHeight();
        }
        return iArr;
    }

    public void b() {
        View viewInflate = View.inflate(getContext(), R.layout.a8r, null);
        this.f92450h = viewInflate;
        this.f92448f = viewInflate.findViewById(R.id.f40805de2);
        this.f92446d = (MMDotView) this.f92450h.findViewById(R.id.f40804de1);
        this.f92447e = (ViewPager) this.f92450h.findViewById(R.id.f40806de3);
        this.f92454o = new h3(this, null);
        int i16 = ((a(getContext())[0] * 3) / 8) + 1;
        View view = this.f92448f;
        if (view != null) {
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, i16));
        }
        addView(this.f92450h, new LinearLayout.LayoutParams(-1, -2));
    }

    public final void c() throws Resources.NotFoundException {
        LinkedList linkedList;
        if (this.f92447e == null || (linkedList = this.f92449g) == null) {
            return;
        }
        if (linkedList.size() <= 0) {
            View view = this.f92448f;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiStoreVpHeader", "initViewPager", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmojiStoreVpHeader", "initViewPager", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        View view2 = this.f92448f;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiStoreVpHeader", "initViewPager", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/EmojiStoreVpHeader", "initViewPager", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f92447e.setOnPageChangeListener(this);
        if (this.f92451i != null) {
            post(new f3(this));
            return;
        }
        ot1.c0 c0Var = new ot1.c0(getContext(), this.f92449g);
        this.f92451i = c0Var;
        this.f92447e.setAdapter(c0Var);
        this.f92447e.setOffscreenPageLimit(1);
        ViewPager viewPager = this.f92447e;
        if (viewPager == null) {
            return;
        }
        viewPager.setCurrentItem(this.f92449g.size() * 30, false);
    }

    public void d(LinkedList linkedList, LinkedList linkedList2) {
        pf0 pf0Var;
        pf0 pf0Var2;
        if (linkedList == null) {
            return;
        }
        LinkedList linkedList3 = this.f92449g;
        if (linkedList3 == null) {
            this.f92449g = new LinkedList();
        } else {
            linkedList3.clear();
        }
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            rf0 rf0Var = (rf0) it.next();
            if (rf0Var != null && (pf0Var2 = rf0Var.f409003d) != null && !x8.K0(pf0Var2.f407335g)) {
                this.f92449g.add(new com.tencent.mm.plugin.emoji.model.b(null, rf0Var, true));
            }
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            of0 of0Var = (of0) it5.next();
            if (of0Var != null && (pf0Var = of0Var.f406528e) != null && !x8.K0(pf0Var.f407335g)) {
                this.f92449g.add(new com.tencent.mm.plugin.emoji.model.b(of0Var, null, false));
            }
        }
        synchronized (this) {
            if (this.f92449g == null) {
                throw new IllegalAccessError("must has emoji baner list first");
            }
            if (this.f92450h == null) {
                b();
            }
            MMDotView mMDotView = this.f92446d;
            if (mMDotView != null) {
                LinkedList linkedList4 = this.f92449g;
                mMDotView.setDotCount(linkedList4 == null ? 0 : linkedList4.size());
                this.f92446d.setSelectedDot(0);
                this.f92446d.setVisibility(8);
            }
            c();
        }
    }

    public void e() {
        if (this.f92454o == null) {
            this.f92454o = new h3(this, null);
        }
        this.f92455p = true;
        this.f92454o.removeMessages(0);
        this.f92454o.sendEmptyMessageDelayed(0, 5000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            int r0 = r9.getAction()
            int r1 = r9.getAction()
            float r2 = r9.getRawX()
            float r3 = r9.getRawY()
            r4 = 0
            r5 = 3
            r6 = 1
            if (r1 == 0) goto L48
            if (r1 == r6) goto L39
            r7 = 2
            if (r1 == r7) goto L1d
            if (r1 == r5) goto L39
            goto L4c
        L1d:
            float r1 = r8.f92452m
            float r2 = r2 - r1
            int r1 = (int) r2
            float r2 = r8.f92453n
            float r3 = r3 - r2
            int r2 = (int) r3
            int r1 = java.lang.Math.abs(r1)
            int r2 = java.lang.Math.abs(r2)
            if (r1 <= r2) goto L4c
            android.view.ViewParent r1 = r8.getParent()
            if (r1 == 0) goto L4c
            r1.requestDisallowInterceptTouchEvent(r6)
            goto L4c
        L39:
            r1 = 0
            r8.f92452m = r1
            r8.f92453n = r1
            android.view.ViewParent r1 = r8.getParent()
            if (r1 == 0) goto L4c
            r1.requestDisallowInterceptTouchEvent(r4)
            goto L4c
        L48:
            r8.f92452m = r2
            r8.f92453n = r3
        L4c:
            if (r0 == 0) goto L57
            if (r0 == r6) goto L53
            if (r0 == r5) goto L53
            goto L63
        L53:
            r8.e()
            goto L63
        L57:
            com.tencent.mm.plugin.emoji.ui.h3 r0 = r8.f92454o
            if (r0 != 0) goto L5c
            goto L63
        L5c:
            r8.f92455p = r4
            com.tencent.mm.plugin.emoji.ui.h3 r0 = r8.f92454o
            r0.removeMessages(r4)
        L63:
            boolean r9 = super.onInterceptTouchEvent(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.EmojiStoreVpHeader.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        LinkedList linkedList = this.f92449g;
        if (linkedList == null || linkedList.size() <= 1) {
            return;
        }
        if (i16 == 0 || i16 == this.f92451i.getCount() - 1) {
            this.f92450h.postDelayed(new g3(this), 350L);
        }
    }

    public EmojiStoreVpHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
    }
}
