package fk2;

import android.app.Activity;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import nt0.kc;

/* loaded from: classes9.dex */
public final class g0 {

    /* renamed from: a */
    public static final g0 f230330a = new g0();

    /* renamed from: b */
    public static final ArrayMap f230331b = new ArrayMap();

    /* renamed from: c */
    public static long f230332c;

    public final FinderRefreshLayout a(View view) {
        if (view instanceof FinderRefreshLayout) {
            return (FinderRefreshLayout) view;
        }
        FinderRefreshLayout finderRefreshLayoutA = null;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                g0 g0Var = f230330a;
                View childAt = viewGroup.getChildAt(i16);
                kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
                finderRefreshLayoutA = g0Var.a(childAt);
                if (finderRefreshLayoutA != null) {
                    break;
                }
            }
        }
        return finderRefreshLayoutA;
    }

    public final RefreshLoadMoreLayout b(View view) {
        if (view instanceof RefreshLoadMoreLayout) {
            return (RefreshLoadMoreLayout) view;
        }
        RefreshLoadMoreLayout refreshLoadMoreLayoutB = null;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                g0 g0Var = f230330a;
                View childAt = viewGroup.getChildAt(i16);
                kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
                refreshLoadMoreLayoutB = g0Var.b(childAt);
                if (refreshLoadMoreLayoutB != null) {
                    break;
                }
            }
        }
        return refreshLoadMoreLayoutB;
    }

    public final d0 c(int i16, boolean z16) {
        ArrayMap arrayMap = f230331b;
        if (!z16) {
            return (d0) arrayMap.get(Integer.valueOf(i16));
        }
        d0 d0Var = new d0();
        arrayMap.put(Integer.valueOf(i16), d0Var);
        return d0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(int r22, android.app.Activity r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.g0.d(int, android.app.Activity):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(int r7) {
        /*
            r6 = this;
            r0 = 0
            fk2.d0 r7 = r6.c(r7, r0)
            r1 = 0
            if (r7 == 0) goto L1a
            long r2 = r7.f230239e
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L16
            long r2 = r7.f230240f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L17
        L16:
            r0 = 1
        L17:
            if (r0 == 0) goto L1a
            goto L1b
        L1a:
            r7 = r1
        L1b:
            if (r7 != 0) goto L1e
            goto L24
        L1e:
            long r0 = nt0.kc.c()
            r7.f230240f = r0
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.g0.e(int):void");
    }

    public final void f(int i16) {
        d0 d0VarC = c(i16, false);
        if (d0VarC != null) {
            if (!(d0VarC.f230239e == 0)) {
                d0VarC = null;
            }
            if (d0VarC != null) {
                d0VarC.f230239e = kc.c();
                d0VarC.f230240f = 0L;
            }
        }
    }

    public final void g(View parentView, Activity activity) {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        kotlin.jvm.internal.o.g(activity, "activity");
        RefreshLoadMoreLayout refreshLoadMoreLayoutB = b(parentView);
        if (refreshLoadMoreLayoutB != null) {
            refreshLoadMoreLayoutB.setReportCallback(new f0(activity));
        }
        FinderRefreshLayout finderRefreshLayoutA = a(parentView);
        if (finderRefreshLayoutA != null) {
            finderRefreshLayoutA.setReportAction(new e0(activity));
        }
    }
}
