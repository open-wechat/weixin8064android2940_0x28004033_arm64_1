package ie2;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.d2;
import dz0.pa;
import java.util.ArrayList;
import java.util.LinkedList;
import qb2.nc;
import wq4.ak1;
import wq4.w75;
import zd2.v0;

/* loaded from: classes2.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f269518d;

    /* renamed from: e */
    public final /* synthetic */ ak1 f269519e;

    /* renamed from: f */
    public final /* synthetic */ Object f269520f;

    public g(k kVar, ak1 ak1Var, Object obj) {
        this.f269518d = kVar;
        this.f269519e = ak1Var;
        this.f269520f = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderObject finderObject;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LikeRecommendBulletItem$getView$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ak1 ak1Var = this.f269519e;
        this.f269518d.e(2, ak1Var.getList(0).size());
        FinderObject finderObject2 = new FinderObject();
        v0 v0Var = (v0) nc.f334681a.i(v0.class);
        byte[] byteArray = (v0Var == null || (finderObject = v0Var.f444180m) == null) ? null : finderObject.toByteArray();
        if (byteArray == null) {
            finderObject2 = null;
        } else {
            try {
                finderObject2.parseFrom(byteArray);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        FinderItem finderItemA = finderObject2 != null ? FinderItem.Companion.a(finderObject2, 0) : null;
        if (finderItemA != null) {
            finderItemA.setFriendLikeCount(ak1Var.getList(0).size());
        }
        if (finderItemA != null) {
            LinkedList<FinderCommentInfo> linkedList = new LinkedList<>();
            LinkedList<w75> list = ak1Var.getList(0);
            kotlin.jvm.internal.o.f(list, "getFriend_list(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            for (w75 w75Var : list) {
                FinderCommentInfo finderCommentInfo = new FinderCommentInfo();
                finderCommentInfo.setUsername(w75Var.getString(1));
                finderCommentInfo.setNickname(w75Var.getString(2));
                finderCommentInfo.setHeadUrl(w75Var.getString(0));
                arrayList2.add(finderCommentInfo);
            }
            linkedList.addAll(arrayList2);
            finderItemA.setLikeList(linkedList);
        }
        if (finderItemA != null) {
            ((d2) ((pa) bv4.n0.c(pa.class))).Qb(this.f269520f, finderItemA);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LikeRecommendBulletItem$getView$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
