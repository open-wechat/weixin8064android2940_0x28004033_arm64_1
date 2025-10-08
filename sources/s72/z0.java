package s72;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a1 f353507d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f353508e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(a1 a1Var, di5.a aVar) {
        super(0);
        this.f353507d = a1Var;
        this.f353508e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        c75.s0 s0Var = this.f353507d.f369882d.f369890i;
        View viewN = s0Var != null ? s0Var.n(R.id.dk3) : null;
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.3f));
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertGuideBubbleController$showGuideBubble$bubble$2", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewN.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertGuideBubbleController$showGuideBubble$bubble$2", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        this.f353508e.invoke();
        return oh5.f0.f319900a;
    }
}
