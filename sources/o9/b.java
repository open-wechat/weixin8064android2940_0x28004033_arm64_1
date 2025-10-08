package o9;

import android.view.View;
import androidx.customview.widget.k;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class b extends k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f317352a;

    public b(BottomSheetBehavior bottomSheetBehavior) {
        this.f317352a = bottomSheetBehavior;
    }

    @Override // androidx.customview.widget.k
    public int a(View view, int i16, int i17) {
        return view.getLeft();
    }

    @Override // androidx.customview.widget.k
    public int b(View view, int i16, int i17) {
        BottomSheetBehavior bottomSheetBehavior = this.f317352a;
        return a4.a.b(i16, bottomSheetBehavior.z(), bottomSheetBehavior.f26074p ? bottomSheetBehavior.f26081w : bottomSheetBehavior.f26073o);
    }

    @Override // androidx.customview.widget.k
    public int d(View view) {
        BottomSheetBehavior bottomSheetBehavior = this.f317352a;
        return bottomSheetBehavior.f26074p ? bottomSheetBehavior.f26081w : bottomSheetBehavior.f26073o;
    }

    @Override // androidx.customview.widget.k
    public void h(int i16) {
        if (i16 == 1) {
            this.f317352a.C(1);
        }
    }

    @Override // androidx.customview.widget.k
    public void i(View view, int i16, int i17, int i18, int i19) {
        this.f317352a.w(i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r2
  0x001c: PHI (r2v7 int) = (r2v0 int), (r2v6 int), (r2v0 int) binds: [B:37:0x0085, B:31:0x0072, B:8:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.customview.widget.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(android.view.View r8, float r9, float r10) {
        /*
            r7 = this;
            r0 = 0
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r2 = 0
            r3 = 6
            r4 = 3
            com.google.android.material.bottomsheet.BottomSheetBehavior r5 = r7.f317352a
            if (r1 >= 0) goto L21
            boolean r9 = r5.f26065d
            if (r9 == 0) goto L12
            int r9 = r5.f26071m
            goto La0
        L12:
            int r9 = r8.getTop()
            int r10 = r5.f26072n
            if (r9 <= r10) goto L1c
            r2 = r10
            goto L1d
        L1c:
            r3 = r4
        L1d:
            r9 = r2
            r4 = r3
            goto La0
        L21:
            boolean r1 = r5.f26074p
            if (r1 == 0) goto L43
            boolean r1 = r5.D(r8, r10)
            if (r1 == 0) goto L43
            int r1 = r8.getTop()
            int r6 = r5.f26073o
            if (r1 > r6) goto L3f
            float r1 = java.lang.Math.abs(r9)
            float r6 = java.lang.Math.abs(r10)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 >= 0) goto L43
        L3f:
            int r9 = r5.f26081w
            r4 = 5
            goto La0
        L43:
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r1 = 4
            if (r0 == 0) goto L59
            float r9 = java.lang.Math.abs(r9)
            float r10 = java.lang.Math.abs(r10)
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 <= 0) goto L55
            goto L59
        L55:
            int r9 = r5.f26073o
            r4 = r1
            goto La0
        L59:
            int r9 = r8.getTop()
            boolean r10 = r5.f26065d
            if (r10 == 0) goto L79
            int r10 = r5.f26071m
            int r10 = r9 - r10
            int r10 = java.lang.Math.abs(r10)
            int r0 = r5.f26073o
            int r9 = r9 - r0
            int r9 = java.lang.Math.abs(r9)
            if (r10 >= r9) goto L75
            int r2 = r5.f26071m
            goto L1c
        L75:
            int r2 = r5.f26073o
        L77:
            r3 = r1
            goto L1d
        L79:
            int r10 = r5.f26072n
            if (r9 >= r10) goto L8b
            int r10 = r5.f26073o
            int r10 = r9 - r10
            int r10 = java.lang.Math.abs(r10)
            if (r9 >= r10) goto L88
            goto L1c
        L88:
            int r2 = r5.f26072n
            goto L1d
        L8b:
            int r10 = r9 - r10
            int r10 = java.lang.Math.abs(r10)
            int r0 = r5.f26073o
            int r9 = r9 - r0
            int r9 = java.lang.Math.abs(r9)
            if (r10 >= r9) goto L9d
            int r2 = r5.f26072n
            goto L1d
        L9d:
            int r2 = r5.f26073o
            goto L77
        La0:
            androidx.customview.widget.l r10 = r5.f26077s
            int r0 = r8.getLeft()
            boolean r9 = r10.s(r0, r9)
            if (r9 == 0) goto Lbb
            r9 = 2
            r5.C(r9)
            o9.d r9 = new o9.d
            r9.<init>(r5, r8, r4)
            java.util.WeakHashMap r10 = g4.o1.f235921a
            g4.x0.m(r8, r9)
            goto Lbe
        Lbb:
            r5.C(r4)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o9.b.j(android.view.View, float, float):void");
    }

    @Override // androidx.customview.widget.k
    public boolean k(View view, int i16) {
        WeakReference weakReference;
        View view2;
        BottomSheetBehavior bottomSheetBehavior = this.f317352a;
        int i17 = bottomSheetBehavior.f26076r;
        if (i17 == 1 || bottomSheetBehavior.D) {
            return false;
        }
        return ((i17 == 3 && bottomSheetBehavior.B == i16 && (view2 = (View) bottomSheetBehavior.f26083y.get()) != null && view2.canScrollVertically(-1)) || (weakReference = bottomSheetBehavior.f26082x) == null || weakReference.get() != view) ? false : true;
    }
}
