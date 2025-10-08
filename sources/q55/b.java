package q55;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.mm.ui.widget.sortlist.DragSortListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class b extends u implements View.OnTouchListener, GestureDetector.OnGestureListener {
    public boolean A;
    public final int B;
    public final int C;
    public final int D;
    public boolean E;
    public final DragSortListView F;
    public int G;

    /* renamed from: h, reason: collision with root package name */
    public int f333371h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f333372i;

    /* renamed from: m, reason: collision with root package name */
    public int f333373m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f333374n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f333375o;

    /* renamed from: p, reason: collision with root package name */
    public final GestureDetector f333376p;

    /* renamed from: q, reason: collision with root package name */
    public final GestureDetector f333377q;

    /* renamed from: r, reason: collision with root package name */
    public final int f333378r;

    /* renamed from: s, reason: collision with root package name */
    public int f333379s;

    /* renamed from: t, reason: collision with root package name */
    public int f333380t;

    /* renamed from: u, reason: collision with root package name */
    public int f333381u;

    /* renamed from: v, reason: collision with root package name */
    public final int[] f333382v;

    /* renamed from: w, reason: collision with root package name */
    public int f333383w;

    /* renamed from: x, reason: collision with root package name */
    public int f333384x;

    /* renamed from: y, reason: collision with root package name */
    public int f333385y;

    /* renamed from: z, reason: collision with root package name */
    public int f333386z;

    public b(DragSortListView dragSortListView, int i16, int i17, int i18, int i19, int i26) {
        super(dragSortListView);
        this.f333371h = 0;
        this.f333372i = true;
        this.f333374n = false;
        this.f333375o = false;
        this.f333379s = -1;
        this.f333380t = -1;
        this.f333381u = -1;
        this.f333382v = new int[2];
        this.A = false;
        a aVar = new a(this);
        this.F = dragSortListView;
        this.f333376p = new GestureDetector(dragSortListView.getContext(), this);
        GestureDetector gestureDetector = new GestureDetector(dragSortListView.getContext(), aVar);
        this.f333377q = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.f333378r = ViewConfiguration.get(dragSortListView.getContext()).getScaledTouchSlop();
        this.B = i16;
        this.C = i19;
        this.D = i26;
        this.f333373m = i18;
        this.f333371h = i17;
    }

    public boolean a(int i16, int i17, int i18) {
        int i19 = (!this.f333372i || this.f333375o) ? 0 : 12;
        if (this.f333374n && this.f333375o) {
            i19 = i19 | 1 | 2;
        }
        DragSortListView dragSortListView = this.F;
        boolean zW = dragSortListView.w(i16 - dragSortListView.getHeaderViewsCount(), i19, i17, i18);
        this.A = zW;
        return zW;
    }

    public int b(MotionEvent motionEvent, int i16) {
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        DragSortListView dragSortListView = this.F;
        int iPointToPosition = dragSortListView.pointToPosition(x16, y16);
        int headerViewsCount = dragSortListView.getHeaderViewsCount();
        int footerViewsCount = dragSortListView.getFooterViewsCount();
        int count = dragSortListView.getCount();
        if (iPointToPosition != -1 && iPointToPosition >= headerViewsCount && iPointToPosition < count - footerViewsCount) {
            View childAt = dragSortListView.getChildAt(iPointToPosition - dragSortListView.getFirstVisiblePosition());
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            View viewFindViewById = i16 == 0 ? childAt : childAt.findViewById(i16);
            if (viewFindViewById != null) {
                int[] iArr = this.f333382v;
                viewFindViewById.getLocationOnScreen(iArr);
                int i17 = iArr[0];
                if (rawX > i17 && rawY > iArr[1] && rawX < i17 + viewFindViewById.getWidth() && rawY < iArr[1] + viewFindViewById.getHeight()) {
                    this.f333383w = childAt.getLeft();
                    this.f333384x = childAt.getTop();
                    return iPointToPosition;
                }
            }
        }
        return -1;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        if (this.f333374n && this.f333373m == 0) {
            this.f333381u = b(motionEvent, this.C);
        }
        int iB = b(motionEvent, this.B);
        this.f333379s = iB;
        if (iB != -1 && this.f333371h == 0) {
            a(iB, ((int) motionEvent.getX()) - this.f333383w, ((int) motionEvent.getY()) - this.f333384x);
        }
        this.f333375o = false;
        this.E = true;
        this.G = 0;
        this.f333380t = this.f333373m == 1 ? b(motionEvent, this.D) : -1;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/sortlist/DragSortController", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        if (this.f333379s != -1 && this.f333371h == 2) {
            this.F.performHapticFeedback(0);
            a(this.f333379s, this.f333385y - this.f333383w, this.f333386z - this.f333384x);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/sortlist/DragSortController", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        int i16;
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        int x17 = (int) motionEvent2.getX();
        int y17 = (int) motionEvent2.getY();
        int i17 = x17 - this.f333383w;
        int i18 = y17 - this.f333384x;
        if (this.E && !this.A && ((i16 = this.f333379s) != -1 || this.f333380t != -1)) {
            int i19 = this.f333378r;
            if (i16 != -1) {
                if (this.f333371h == 1 && Math.abs(y17 - y16) > i19 && this.f333372i) {
                    a(this.f333379s, i17, i18);
                } else if (this.f333371h != 0 && Math.abs(x17 - x16) > i19 && this.f333374n) {
                    this.f333375o = true;
                    a(this.f333380t, i17, i18);
                }
            } else if (this.f333380t != -1) {
                if (Math.abs(x17 - x16) > i19 && this.f333374n) {
                    this.f333375o = true;
                    a(this.f333380t, i17, i18);
                } else if (Math.abs(y17 - y16) > i19) {
                    this.E = false;
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/sortlist/DragSortController", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        if (this.f333374n && this.f333373m == 0 && (i16 = this.f333381u) != -1) {
            DragSortListView dragSortListView = this.F;
            int headerViewsCount = i16 - dragSortListView.getHeaderViewsCount();
            dragSortListView.f199109y1 = false;
            dragSortListView.u(headerViewsCount, 0.0f);
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/sortlist/DragSortController", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/sortlist/DragSortController", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        DragSortListView dragSortListView = this.F;
        if (!dragSortListView.f199107y || dragSortListView.A1) {
            ie0.a.i(false, this, "com/tencent/mm/ui/widget/sortlist/DragSortController", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        GestureDetector gestureDetector = this.f333376p;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(motionEvent);
        Collections.reverse(arrayList2);
        ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/ui/widget/sortlist/DragSortController", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0)), "com/tencent/mm/ui/widget/sortlist/DragSortController", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (this.f333374n && this.A && this.f333373m == 1) {
            GestureDetector gestureDetector2 = this.f333377q;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(motionEvent);
            Collections.reverse(arrayList3);
            ie0.a.d(gestureDetector2, arrayList3.toArray(), "com/tencent/mm/ui/widget/sortlist/DragSortController", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            ie0.a.g(gestureDetector2, gestureDetector2.onTouchEvent((MotionEvent) arrayList3.get(0)), "com/tencent/mm/ui/widget/sortlist/DragSortController", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f333385y = (int) motionEvent.getX();
            this.f333386z = (int) motionEvent.getY();
        } else if (action != 1) {
            if (action == 3) {
                this.f333375o = false;
                this.A = false;
            }
        } else if (this.f333374n && this.f333375o) {
            int i16 = this.G;
            if (i16 < 0) {
                i16 = -i16;
            }
            if (i16 > dragSortListView.getWidth() / 2) {
                dragSortListView.f199109y1 = true;
                dragSortListView.x(true, 0.0f);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/widget/sortlist/DragSortController", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
