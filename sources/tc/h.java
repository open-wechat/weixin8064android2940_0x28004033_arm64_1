package tc;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import g4.a1;
import g4.o1;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public class h implements l {

    /* renamed from: e */
    public View f363428e;

    /* renamed from: a */
    public final int[] f363424a = new int[2];

    /* renamed from: b */
    public final Rect f363425b = new Rect();

    /* renamed from: c */
    public boolean f363426c = false;

    /* renamed from: d */
    public int f363427d = 0;

    /* renamed from: f */
    public final LinkedHashSet f363429f = new LinkedHashSet();

    public void a(g gVar) {
        if (gVar != null) {
            LinkedHashSet linkedHashSet = this.f363429f;
            if (linkedHashSet.contains(gVar)) {
                return;
            }
            linkedHashSet.add(gVar);
        }
    }

    public final Context b() {
        View view = this.f363428e;
        if (view != null) {
            return view.getContext();
        }
        Context context = gc.c.f237189b;
        if (context != null) {
            return context;
        }
        o.o("appContext");
        throw null;
    }

    public final int c() {
        View view = this.f363428e;
        if ((view == null ? null : view.getRootView()) == null) {
            return 0;
        }
        View view2 = this.f363428e;
        Rect rect = this.f363425b;
        if (view2 != null) {
            view2.getWindowVisibleDisplayFrame(rect);
            View view3 = this.f363428e;
            int[] iArr = this.f363424a;
            view3.getLocationInWindow(iArr);
            rect.top = iArr[1];
        }
        View view4 = this.f363428e;
        WeakHashMap weakHashMap = o1.f235921a;
        return (a1.c(view4) ? this.f363428e.getMeasuredHeight() : b().getResources().getDisplayMetrics().heightPixels) - rect.top;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.view.View r2, boolean r3, int r4, int r5, int r6, int r7) {
        /*
            r1 = this;
            r1.f363428e = r2
            r3 = 1
            android.graphics.Rect r4 = r1.f363425b
            if (r2 == 0) goto L15
            r2.getWindowVisibleDisplayFrame(r4)
            android.view.View r2 = r1.f363428e
            int[] r5 = r1.f363424a
            r2.getLocationInWindow(r5)
            r2 = r5[r3]
            r4.top = r2
        L15:
            int r2 = r4.height()
            r4 = -1
            r5 = 0
            if (r7 <= 0) goto L1f
            r6 = r7
            goto L3d
        L1f:
            android.content.Context r6 = r1.b()
            boolean r6 = tc.n.c(r6)
            if (r6 != 0) goto L32
            android.content.Context r6 = r1.b()
            int r6 = tc.n.b(r6, r4)
            goto L33
        L32:
            r6 = r5
        L33:
            int r0 = r1.c()
            int r0 = r0 - r2
            int r0 = r0 - r6
            int r6 = java.lang.Math.max(r0, r5)
        L3d:
            if (r7 <= 0) goto L40
            goto L62
        L40:
            android.content.Context r7 = r1.b()
            boolean r7 = tc.n.c(r7)
            if (r7 == 0) goto L5a
            android.content.Context r7 = r1.b()
            int r4 = tc.n.b(r7, r4)
            int r7 = r1.c()
            int r7 = r7 - r4
            if (r7 <= r2) goto L61
            goto L62
        L5a:
            int r4 = r1.c()
            if (r4 <= r2) goto L61
            goto L62
        L61:
            r3 = r5
        L62:
            boolean r2 = r1.f363426c
            if (r2 != r3) goto L6a
            int r2 = r1.f363427d
            if (r2 == r6) goto L86
        L6a:
            java.util.LinkedHashSet r2 = r1.f363429f
            java.lang.Object r2 = r2.clone()
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2
            java.util.Iterator r2 = r2.iterator()
        L76:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L86
            java.lang.Object r4 = r2.next()
            tc.g r4 = (tc.g) r4
            r4.a(r3, r6)
            goto L76
        L86:
            r1.f363426c = r3
            r1.f363427d = r6
            r2 = 0
            r1.f363428e = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tc.h.d(android.view.View, boolean, int, int, int, int):void");
    }
}
