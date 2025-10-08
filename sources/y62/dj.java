package y62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.c42;

/* loaded from: classes7.dex */
public final class dj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kj f430466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c42 f430467e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(kj kjVar, c42 c42Var) {
        super(0);
        this.f430466d = kjVar;
        this.f430467e = c42Var;
    }

    @Override // di5.a
    public Object invoke() {
        c42 c42Var;
        c42 c42Var2;
        int i16;
        kj kjVar = this.f430466d;
        ViewGroup viewGroupO3 = kj.O3(kjVar);
        if (viewGroupO3 != null) {
            View viewFindViewById = viewGroupO3.findViewById(R.id.gzp);
            MMPAGView mMPAGView = (MMPAGView) viewGroupO3.findViewById(R.id.gzq);
            TextView textView = (TextView) viewGroupO3.findViewById(R.id.gzo);
            c42 c42Var3 = this.f430467e;
            kjVar.f431120o = c42Var3.getInteger(0);
            int integer = c42Var3.getInteger(0);
            if (integer == 1) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                c42Var = c42Var3;
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveHeatController$updateAnchorHeatTips$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/controller/LiveHeatController$updateAnchorHeatTips$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                mMPAGView.setVisibility(0);
                textView.setText(viewGroupO3.getContext().getString(R.string.d5_));
                ld2.u.p(kjVar, kotlinx.coroutines.p1.f293216c, null, new aj(mMPAGView, kjVar, null), 2, null);
            } else if (integer != 2) {
                c42Var2 = c42Var3;
                i16 = 1;
                viewGroupO3.setOnClickListener(new vi((FinderJumpInfo) c42Var2.getCustom(i16), kjVar, viewGroupO3));
                viewGroupO3.post(new cj(viewGroupO3, kjVar));
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveHeatController$updateAnchorHeatTips$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/controller/LiveHeatController$updateAnchorHeatTips$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                mMPAGView.setVisibility(8);
                textView.setText(viewGroupO3.getContext().getString(R.string.d59));
                kjVar.f431121p = ld2.u.p(kjVar, null, null, new bj(c42Var3, viewGroupO3, kjVar, null), 3, null);
                c42Var = c42Var3;
            }
            c42Var2 = c42Var;
            i16 = 1;
            viewGroupO3.setOnClickListener(new vi((FinderJumpInfo) c42Var2.getCustom(i16), kjVar, viewGroupO3));
            viewGroupO3.post(new cj(viewGroupO3, kjVar));
        }
        return oh5.f0.f319900a;
    }
}
