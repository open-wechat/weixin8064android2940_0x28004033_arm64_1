package ie2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.fc1;
import wq4.pd1;

/* loaded from: classes3.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ pd1 f269578d;

    /* renamed from: e */
    public final /* synthetic */ t f269579e;

    /* renamed from: f */
    public final /* synthetic */ fc1 f269580f;

    /* renamed from: g */
    public final /* synthetic */ View f269581g;

    public r(pd1 pd1Var, t tVar, fc1 fc1Var, View view) {
        this.f269578d = pd1Var;
        this.f269579e = tVar;
        this.f269580f = fc1Var;
        this.f269581g = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveGamePromoteBulletItem$getView$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) this.f269578d.getCustom(4);
        if (finderJumpInfo != null) {
            fc1 fc1Var = this.f269580f;
            String string = fc1Var.getString(4);
            if (string == null) {
                string = "";
            }
            com.tencent.mm.protobuf.g byteString = fc1Var.getByteString(5);
            t tVar = this.f269579e;
            tVar.g(2, 3, string, byteString);
            Context context = this.f269581g.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string2 = fc1Var.getString(6);
            t.e(tVar, context, finderJumpInfo, string2 != null ? string2 : "", "FinderLiveAppMsgGameGuessLikeInfo");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveGamePromoteBulletItem$getView$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
