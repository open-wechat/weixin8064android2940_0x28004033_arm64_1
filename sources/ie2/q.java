package ie2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.dc1;
import wq4.pd1;

/* loaded from: classes3.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ pd1 f269574d;

    /* renamed from: e */
    public final /* synthetic */ t f269575e;

    /* renamed from: f */
    public final /* synthetic */ dc1 f269576f;

    /* renamed from: g */
    public final /* synthetic */ View f269577g;

    public q(pd1 pd1Var, t tVar, dc1 dc1Var, View view) {
        this.f269574d = pd1Var;
        this.f269575e = tVar;
        this.f269576f = dc1Var;
        this.f269577g = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveGamePromoteBulletItem$getView$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) this.f269574d.getCustom(4);
        if (finderJumpInfo != null) {
            dc1 dc1Var = this.f269576f;
            String string = dc1Var.getString(4);
            if (string == null) {
                string = "";
            }
            com.tencent.mm.protobuf.g byteString = dc1Var.getByteString(5);
            t tVar = this.f269575e;
            tVar.g(2, 2, string, byteString);
            Context context = this.f269577g.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string2 = dc1Var.getString(6);
            t.e(tVar, context, finderJumpInfo, string2 != null ? string2 : "", "FinderLiveAppMsgGameAllPlayingInfo");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveGamePromoteBulletItem$getView$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
