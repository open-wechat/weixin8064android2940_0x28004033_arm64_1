package vm2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import y42.l0;
import y42.t2;

/* loaded from: classes2.dex */
public final /* synthetic */ class k extends kotlin.jvm.internal.m implements di5.a {
    public k(Object obj) {
        super(0, obj, m.class, "onClickPreView", "onClickPreView()V", 0);
    }

    @Override // di5.a
    public Object invoke() {
        m mVar = (m) this.receiver;
        FinderJumpInfo finderJumpInfo = mVar.f384641f;
        if (finderJumpInfo != null) {
            t2.g(t2.f429717a, mVar.f384639d, new l0(finderJumpInfo), 0, null, 12, null);
        }
        return oh5.f0.f319900a;
    }
}
