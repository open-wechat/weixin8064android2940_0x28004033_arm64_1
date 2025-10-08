package xd2;

import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.LinkedList;
import wq4.b12;
import wq4.bj1;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class l {
    public l(kotlin.jvm.internal.i iVar) {
    }

    public final jp1 a(m liveData) {
        bj1 bj1Var;
        kotlin.jvm.internal.o.g(liveData, "liveData");
        jp1 jp1Var = new jp1();
        jp1Var.set(0, Long.valueOf(liveData.f422690d.f64540e));
        jp1Var.set(3, liveData.f422690d.f64548p);
        b12 b12Var = new b12();
        b12Var.set(0, Integer.valueOf(liveData.f422690d.f64549q));
        jp1Var.set(9, b12Var);
        jp1Var.set(29, liveData.f422690d.U);
        jp1Var.set(42, Integer.valueOf(liveData.f422690d.P));
        LiveConfig liveConfig = liveData.f422690d;
        kotlin.jvm.internal.o.g(liveConfig, "<this>");
        if (liveConfig.Q != 0) {
            bj1Var = new bj1();
            bj1Var.set(0, Integer.valueOf(liveConfig.Q));
            bj1Var.set(1, Integer.valueOf(liveConfig.R));
            bj1Var.set(2, Integer.valueOf(liveConfig.S));
            bj1Var.set(3, Integer.valueOf(liveConfig.T));
        } else {
            bj1Var = null;
        }
        jp1Var.set(45, bj1Var);
        return jp1Var;
    }

    public final FinderObject b(m liveData) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        FinderObject finderObject = new FinderObject();
        finderObject.setLiveInfo(m.f422689r.a(liveData));
        finderObject.setObjectNonceId(liveData.f422690d.f64556x);
        finderObject.setId(liveData.f422690d.f64551s);
        finderObject.setUsername(liveData.f422690d.f64545m);
        FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
        finderObjectDesc.setDescription(liveData.f422690d.f64552t);
        LinkedList<FinderMedia> linkedList = new LinkedList<>();
        FinderMedia finderMedia = new FinderMedia();
        finderMedia.setThumbUrl(liveData.f422690d.f64544i);
        linkedList.add(finderMedia);
        finderObjectDesc.setMedia(linkedList);
        finderObject.setObjectDesc(finderObjectDesc);
        finderObject.setSessionBuffer(liveData.f422690d.D);
        finderObject.setNickname(liveData.f422690d.K);
        return finderObject;
    }
}
