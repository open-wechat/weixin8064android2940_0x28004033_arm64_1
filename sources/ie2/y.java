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
import wq4.od1;
import zd2.v0;

/* loaded from: classes2.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f269596d;

    /* renamed from: e */
    public final /* synthetic */ Object f269597e;

    /* renamed from: f */
    public final /* synthetic */ od1 f269598f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.h0 f269599g;

    public y(b0 b0Var, Object obj, od1 od1Var, kotlin.jvm.internal.h0 h0Var) {
        this.f269596d = b0Var;
        this.f269597e = obj;
        this.f269598f = od1Var;
        this.f269599g = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderObject finderObject;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveLikeRealTimeBulletItem$getView$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f269596d.e(2, 1);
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
            finderItemA.setFriendLikeCount(1);
        }
        if (finderItemA != null) {
            LinkedList<FinderCommentInfo> linkedList = new LinkedList<>();
            FinderCommentInfo finderCommentInfo = new FinderCommentInfo();
            finderCommentInfo.setUsername(this.f269598f.getString(0));
            finderCommentInfo.setNickname((String) this.f269599g.f292782d);
            linkedList.add(finderCommentInfo);
            finderItemA.setLikeList(linkedList);
        }
        if (finderItemA != null) {
            ((d2) ((pa) bv4.n0.c(pa.class))).Qb(this.f269597e, finderItemA);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveLikeRealTimeBulletItem$getView$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
