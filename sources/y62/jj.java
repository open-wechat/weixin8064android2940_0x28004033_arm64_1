package y62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.a42;

/* loaded from: classes7.dex */
public final class jj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kj f431019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a42 f431020e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj(kj kjVar, a42 a42Var) {
        super(0);
        this.f431019d = kjVar;
        this.f431020e = a42Var;
    }

    @Override // di5.a
    public Object invoke() {
        a42 a42Var;
        int i16;
        kj kjVar = this.f431019d;
        ViewGroup viewGroupO3 = kj.O3(kjVar);
        if (viewGroupO3 != null) {
            View viewFindViewById = viewGroupO3.findViewById(R.id.gzp);
            MMPAGView mMPAGView = (MMPAGView) viewGroupO3.findViewById(R.id.gzq);
            TextView textView = (TextView) viewGroupO3.findViewById(R.id.gzo);
            a42 a42Var2 = this.f431020e;
            if (a42Var2.getLong(0) > 0) {
                textView.setText(md2.k4.f304092a.T(a42Var2.getLong(0), 4));
            } else if (a42Var2.getInteger(1) == 2) {
                textView.setText(viewGroupO3.getContext().getString(R.string.d59));
            } else {
                textView.setText(viewGroupO3.getContext().getString(R.string.d5_));
            }
            if (kjVar.f431120o != a42Var2.getInteger(1)) {
                kjVar.f431120o = a42Var2.getInteger(1);
                int integer = a42Var2.getInteger(1);
                if (integer == 1) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveHeatController$updateVisitorHeatTips$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/controller/LiveHeatController$updateVisitorHeatTips$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    mMPAGView.setVisibility(0);
                    a42Var = a42Var2;
                    ld2.u.p(kjVar, kotlinx.coroutines.p1.f293216c, null, new gj(mMPAGView, kjVar, null), 2, null);
                } else if (integer != 2) {
                    a42Var = a42Var2;
                    i16 = 2;
                    viewGroupO3.setOnClickListener(new vi((FinderJumpInfo) a42Var.getCustom(i16), kjVar, viewGroupO3));
                    viewGroupO3.post(new ij(viewGroupO3, kjVar));
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveHeatController$updateVisitorHeatTips$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/controller/LiveHeatController$updateVisitorHeatTips$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    mMPAGView.setVisibility(8);
                    kjVar.f431121p = ld2.u.p(kjVar, null, null, new hj(a42Var2, viewGroupO3, kjVar, null), 3, null);
                    a42Var = a42Var2;
                }
                i16 = 2;
                viewGroupO3.setOnClickListener(new vi((FinderJumpInfo) a42Var.getCustom(i16), kjVar, viewGroupO3));
                viewGroupO3.post(new ij(viewGroupO3, kjVar));
            }
        }
        return oh5.f0.f319900a;
    }
}
