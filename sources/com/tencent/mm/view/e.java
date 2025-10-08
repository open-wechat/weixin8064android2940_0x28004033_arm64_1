package com.tencent.mm.view;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;
import s65.j4;
import s65.k4;
import s65.o3;
import s65.q3;

/* loaded from: classes9.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f200239d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f200240e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(q3 q3Var, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        super(0);
        this.f200239d = q3Var;
        this.f200240e = refreshLoadMoreLayout;
    }

    public static final int a(RefreshLoadMoreLayout refreshLoadMoreLayout, q3 q3Var) {
        int[] iArr = new int[2];
        View view = refreshLoadMoreLayout.f200111x;
        if (view == null) {
            return 0;
        }
        view.getLocationInWindow(iArr);
        int i16 = iArr[1];
        boolean z16 = q3Var.f352597j;
        Rect rect = new Rect();
        return refreshLoadMoreLayout.getGlobalVisibleRect(rect) ? rect.bottom - i16 : (int) (refreshLoadMoreLayout.getTranslationY() - (-refreshLoadMoreLayout.A));
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById;
        TextView textView;
        StringBuilder sb6 = new StringBuilder("[onFinishRefresh2] reason=");
        q3 q3Var = this.f200239d;
        sb6.append(q3Var);
        f0 f0Var = null;
        m2.j("MicroMsg.RLMoreLayout", sb6.toString(), null);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f200240e;
        refreshLoadMoreLayout.setRefreshing(false);
        k4 k4Var = new k4(refreshLoadMoreLayout, q3Var);
        int i16 = q3Var.f352595h;
        f0 f0Var2 = f0.f319900a;
        if (i16 <= 0) {
            boolean z16 = true;
            q3Var.f352596i = a(refreshLoadMoreLayout, q3Var) > 0;
            CharSequence charSequence = q3Var.f352590c;
            if (charSequence != null && charSequence.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                refreshLoadMoreLayout.isHasTopMore = false;
                View view = refreshLoadMoreLayout.refreshHeader;
                if (view != null && (textView = (TextView) view.findViewById(R.id.lr6)) != null) {
                    CharSequence charSequence2 = q3Var.f352590c;
                    if (charSequence2 != null) {
                        textView.setVisibility(0);
                        textView.setText(charSequence2);
                        f0Var = f0Var2;
                    }
                    if (f0Var == null) {
                        textView.setText(R.string.huw);
                    }
                }
                View view2 = refreshLoadMoreLayout.refreshHeader;
                if (view2 != null && (viewFindViewById = view2.findViewById(R.id.m6l)) != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout", "noRefreshMore", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/view/RefreshLoadMoreLayout", "noRefreshMore", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            o3 actionCallback = refreshLoadMoreLayout.getActionCallback();
            if (actionCallback != null) {
                actionCallback.e(q3Var);
            }
            o3 reportCallback = refreshLoadMoreLayout.getReportCallback();
            if (reportCallback != null) {
                reportCallback.e(q3Var);
            }
        } else if (q3Var.f352594g) {
            refreshLoadMoreLayout.t(new j4(k4Var, refreshLoadMoreLayout, q3Var));
        } else {
            k4Var.invoke();
            o3 actionCallback2 = refreshLoadMoreLayout.getActionCallback();
            if (actionCallback2 != null) {
                actionCallback2.e(q3Var);
            }
            o3 reportCallback2 = refreshLoadMoreLayout.getReportCallback();
            if (reportCallback2 != null) {
                reportCallback2.e(q3Var);
            }
        }
        refreshLoadMoreLayout.Q = false;
        RefreshLoadMoreLayout.StickTopLoadingLayout stickTopLoadingLayout = refreshLoadMoreLayout.getStickTopLoadingLayout();
        if (stickTopLoadingLayout != null) {
            stickTopLoadingLayout.f200118f = false;
            stickTopLoadingLayout.b();
            o3 o3Var = stickTopLoadingLayout.actionCallback;
            if (o3Var != null) {
                o3Var.e(q3Var);
            }
        }
        return f0Var2;
    }
}
