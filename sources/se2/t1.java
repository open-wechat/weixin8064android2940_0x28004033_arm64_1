package se2;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f355113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f355114e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(u1 u1Var, int i16) {
        super(0);
        this.f355113d = u1Var;
        this.f355114e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        u1 u1Var = this.f355113d;
        View view = u1Var.f355127j;
        int i16 = this.f355114e;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardWinnerListWidget$setFooterTvVisibility$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardWinnerListWidget$setFooterTvVisibility$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = u1Var.f355128k;
        if (textView != null) {
            textView.setVisibility(i16);
        }
        return oh5.f0.f319900a;
    }
}
