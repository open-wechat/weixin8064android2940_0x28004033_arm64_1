package od2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.gx1;

/* loaded from: classes.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ gx1 f317996d;

    /* renamed from: e */
    public final /* synthetic */ Context f317997e;

    public b0(gx1 gx1Var, Context context) {
        this.f317996d = gx1Var;
        this.f317997e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) this.f317996d.getCustom(5);
        if (finderJumpInfo != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            Context context = this.f317997e;
            kotlin.jvm.internal.o.d(context);
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorPromoteInfoAdapter$onBindViewHolder$1$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
