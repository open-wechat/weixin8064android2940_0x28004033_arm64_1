package j72;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import y62.fl;
import y62.xk;

/* loaded from: classes3.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f278339d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f278340e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f278341f;

    public s1(View view, c2 c2Var, String str) {
        this.f278339d = view;
        this.f278340e = c2Var;
        this.f278341f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget$refreshVoteContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f278339d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget$refreshVoteContent$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget$refreshVoteContent$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c2 c2Var = this.f278340e;
        c2Var.f278139i = null;
        fl flVar = c2Var.f278132b;
        String str = this.f278341f;
        if (str == null) {
            str = "";
        }
        flVar.getClass();
        m2.j(flVar.f430646m, "backToLottery ".concat(str), null);
        View view3 = flVar.f430647n;
        if (view3 != null) {
            if (flVar.f430649p == null) {
                flVar.f430649p = new v0(view3, flVar);
            }
            kotlinx.coroutines.x0 x0Var = flVar.f430651r;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new xk(flVar, str, null), 3, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget$refreshVoteContent$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
