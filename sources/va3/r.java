package va3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import rd5.t0;
import wq4.wz0;

/* loaded from: classes9.dex */
public final class r implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ v f380680a;

    /* renamed from: b */
    public final /* synthetic */ FrameLayout f380681b;

    public r(v vVar, FrameLayout frameLayout) {
        this.f380680a = vVar;
        this.f380681b = frameLayout;
    }

    @Override // a65.a
    public Object call(Object obj) {
        FinderObject finderObject;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        if (((i16 == 0 && fVar.f66521b == 0) || j42.o.b(i16, fVar.f66521b)) && (finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2)) != null) {
            v vVar = this.f380680a;
            FrameLayout frameLayout = this.f380681b;
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
            cl2.k.f24702a.n(finderItemA, cl2.j.f24700l);
            vVar.f380688e = finderItemA.getUserName();
            FinderContact contact = finderItemA.getFeedObject().getContact();
            ((t0) t0.f344539d).B(new q(vVar, frameLayout, contact != null ? contact.getHeadUrl() : null));
        }
        return oh5.f0.f319900a;
    }
}
