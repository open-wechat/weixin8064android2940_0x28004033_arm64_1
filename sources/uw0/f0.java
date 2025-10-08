package uw0;

import android.view.View;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f376312d;

    /* renamed from: e */
    public final /* synthetic */ SubscribeMsgTmpItem f376313e;

    /* renamed from: f */
    public final /* synthetic */ int f376314f;

    public f0(g0 g0Var, SubscribeMsgTmpItem subscribeMsgTmpItem, int i16) {
        this.f376312d = g0Var;
        this.f376313e = subscribeMsgTmpItem;
        this.f376314f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/msgsubscription/ui/SubscribeMsgListAdapter$filling$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f376312d.f376317n.a(this.f376313e, this.f376314f);
        ie0.a.h(this, "com/tencent/mm/msgsubscription/ui/SubscribeMsgListAdapter$filling$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
