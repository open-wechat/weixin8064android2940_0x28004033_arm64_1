package i42;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class h extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f266708d;

    /* renamed from: e, reason: collision with root package name */
    public c f266709e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayoutManager f266710f;

    /* renamed from: g, reason: collision with root package name */
    public int f266711g;

    /* renamed from: h, reason: collision with root package name */
    public int f266712h;

    /* renamed from: i, reason: collision with root package name */
    public final g f266713i;

    /* renamed from: m, reason: collision with root package name */
    public int f266714m;

    /* renamed from: n, reason: collision with root package name */
    public int f266715n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f266716o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f266717p;

    public h(RecyclerView mRecyclerView) {
        o.g(mRecyclerView, "mRecyclerView");
        this.f266708d = mRecyclerView;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) mRecyclerView.getLayoutManager();
        o.d(linearLayoutManager);
        this.f266710f = linearLayoutManager;
        this.f266713i = new g();
        b();
    }

    public final void a(int i16) {
        if ((this.f266711g == 3 && this.f266712h == 0) || this.f266712h == i16) {
            return;
        }
        this.f266712h = i16;
        c cVar = this.f266709e;
        if (cVar != null) {
            o.d(cVar);
            cVar.b(this.f266708d, i16);
        }
    }

    public final void b() {
        this.f266711g = 0;
        this.f266712h = 0;
        g gVar = this.f266713i;
        gVar.f266705a = -1;
        gVar.f266706b = 0.0f;
        gVar.f266707c = 0;
        this.f266714m = -1;
        this.f266715n = -1;
        this.f266716o = false;
        this.f266717p = false;
    }

    public final void c(boolean z16) {
        this.f266711g = z16 ? 4 : 1;
        int i16 = this.f266715n;
        if (i16 != -1) {
            this.f266714m = i16;
            this.f266715n = -1;
        } else if (this.f266714m == -1) {
            this.f266714m = this.f266710f.w();
        }
        a(1);
    }

    public final void d() {
        int top;
        LinearLayoutManager linearLayoutManager = this.f266710f;
        int iW = linearLayoutManager.w();
        g gVar = this.f266713i;
        gVar.f266705a = iW;
        if (iW == -1) {
            gVar.f266705a = -1;
            gVar.f266706b = 0.0f;
            gVar.f266707c = 0;
            return;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iW);
        if (viewFindViewByPosition == null) {
            gVar.f266705a = -1;
            gVar.f266706b = 0.0f;
            gVar.f266707c = 0;
            return;
        }
        int leftDecorationWidth = linearLayoutManager.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = linearLayoutManager.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = linearLayoutManager.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = linearLayoutManager.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        boolean z16 = linearLayoutManager.H() == 0;
        RecyclerView recyclerView = this.f266708d;
        if (z16) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - recyclerView.getPaddingLeft();
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - recyclerView.getPaddingTop();
        }
        int i16 = -top;
        gVar.f266707c = i16;
        if (i16 < 0) {
            String str = String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
            o.f(str, "format(...)");
            m2.e("FinderScrollEventAdapter", str, null);
        }
        gVar.f266706b = height != 0 ? gVar.f266707c / height : 0.0f;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        c cVar;
        c cVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/event/recyclerview/FinderScrollEventAdapter", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        int i17 = this.f266711g;
        boolean z16 = true;
        if (!(i17 == 1 && this.f266712h == 1) && i16 == 1) {
            c(false);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/event/recyclerview/FinderScrollEventAdapter", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
            return;
        }
        if ((i17 == 1 || i17 == 4) && i16 == 2) {
            if (this.f266717p) {
                a(2);
                this.f266716o = true;
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/event/recyclerview/FinderScrollEventAdapter", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
            return;
        }
        if ((i17 == 1 || i17 == 4) && i16 == 0) {
            d();
            boolean z17 = this.f266717p;
            RecyclerView recyclerView2 = this.f266708d;
            g gVar = this.f266713i;
            if (!z17) {
                int i18 = gVar.f266705a;
                if (i18 != -1 && (cVar2 = this.f266709e) != null) {
                    cVar2.c(recyclerView2, i18, 0.0f, 0);
                }
            } else if (gVar.f266707c == 0) {
                int i19 = this.f266714m;
                int i26 = gVar.f266705a;
                if (i19 != i26 && (cVar = this.f266709e) != null) {
                    cVar.a(recyclerView2, i26);
                }
            } else {
                z16 = false;
            }
            if (z16) {
                a(0);
                b();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/event/recyclerview/FinderScrollEventAdapter", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrolled(androidx.recyclerview.widget.RecyclerView r7, int r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/event/recyclerview/FinderScrollEventAdapter"
            java.lang.String r1 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            java.lang.String r2 = "onScrolled"
            java.lang.String r3 = "(Landroidx/recyclerview/widget/RecyclerView;II)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            r4.add(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)
            r4.add(r5)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.o.g(r7, r0)
            r7 = 1
            r6.f266717p = r7
            r6.d()
            boolean r0 = r6.f266716o
            androidx.recyclerview.widget.RecyclerView r1 = r6.f266708d
            r2 = -1
            i42.g r3 = r6.f266713i
            r4 = 0
            if (r0 == 0) goto L6b
            r6.f266716o = r4
            if (r9 > 0) goto L50
            if (r9 != 0) goto L4e
            if (r8 >= 0) goto L4a
            r8 = r7
            goto L4b
        L4a:
            r8 = r4
        L4b:
            if (r8 != 0) goto L4e
            goto L50
        L4e:
            r8 = r4
            goto L51
        L50:
            r8 = r7
        L51:
            if (r8 == 0) goto L5b
            int r8 = r3.f266707c
            if (r8 == 0) goto L5b
            int r8 = r3.f266705a
            int r8 = r8 + r7
            goto L5d
        L5b:
            int r8 = r3.f266705a
        L5d:
            r6.f266715n = r8
            int r9 = r6.f266714m
            if (r9 == r8) goto L7b
            i42.c r9 = r6.f266709e
            if (r9 == 0) goto L7b
            r9.a(r1, r8)
            goto L7b
        L6b:
            int r8 = r6.f266711g
            if (r8 != 0) goto L7b
            int r8 = r3.f266705a
            if (r8 != r2) goto L74
            r8 = r4
        L74:
            i42.c r9 = r6.f266709e
            if (r9 == 0) goto L7b
            r9.a(r1, r8)
        L7b:
            int r8 = r3.f266705a
            if (r8 != r2) goto L80
            r8 = r4
        L80:
            float r9 = r3.f266706b
            int r0 = r3.f266707c
            i42.c r5 = r6.f266709e
            if (r5 == 0) goto L8b
            r5.c(r1, r8, r9, r0)
        L8b:
            int r8 = r3.f266705a
            int r9 = r6.f266715n
            if (r8 == r9) goto L93
            if (r9 != r2) goto La1
        L93:
            int r8 = r3.f266707c
            if (r8 != 0) goto La1
            int r8 = r6.f266712h
            if (r8 == r7) goto La1
            r6.a(r4)
            r6.b()
        La1:
            java.lang.String r7 = "com/tencent/mm/plugin/finder/event/recyclerview/FinderScrollEventAdapter"
            java.lang.String r8 = "androidx/recyclerview/widget/RecyclerView$OnScrollListener"
            java.lang.String r9 = "onScrolled"
            java.lang.String r0 = "(Landroidx/recyclerview/widget/RecyclerView;II)V"
            ie0.a.h(r6, r7, r8, r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i42.h.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
