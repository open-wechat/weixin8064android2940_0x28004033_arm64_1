package sm2;

import ah0.v;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import fk2.k2;
import im2.e0;
import im2.w;
import java.util.concurrent.CountDownLatch;
import oh5.f0;
import wq4.bi2;

/* loaded from: classes2.dex */
public final class d implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f357453a;

    public d(f fVar) {
        this.f357453a = fVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        FinderObject finderObject = (FinderObject) ((bi2) fVar.f66523d).getCustom(1);
        if (finderObject != null) {
            finderObject.getId();
        }
        f fVar2 = this.f357453a;
        FinderItem finderItem = fVar2.f357455h;
        finderItem.trackPost("doPostSceneEnd");
        CountDownLatch countDownLatch = fVar2.f357458n;
        if (i16 == 0 && i17 == 0) {
            fVar2.f357457m = new h(finderItem);
            countDownLatch.countDown();
        } else {
            k2.f230402a.O(finderItem.getLocalId(), i16, i17);
            if (finderItem.isPostFailed()) {
                e0 e0Var = e0.f270956a;
                v.V(new w(finderItem.getLocalId()));
            }
            fVar2.f357457m = new n(finderItem, 2);
            countDownLatch.countDown();
        }
        return f0.f319900a;
    }
}
