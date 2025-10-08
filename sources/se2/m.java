package se2;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f355069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f355070e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, int i16) {
        super(0);
        this.f355069d = nVar;
        this.f355070e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f355069d;
        View view = nVar.T;
        int i16 = this.f355070e;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin$setFooterTvVisibility$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveAnchorLotteryCardPlugin$setFooterTvVisibility$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = nVar.U;
        if (textView != null) {
            textView.setVisibility(i16);
        }
        return oh5.f0.f319900a;
    }
}
