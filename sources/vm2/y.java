package vm2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import y42.l0;
import y42.t2;

/* loaded from: classes2.dex */
public final /* synthetic */ class y extends kotlin.jvm.internal.m implements di5.a {
    public y(Object obj) {
        super(0, obj, b0.class, "onClickPreView", "onClickPreView()V", 0);
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = (b0) this.receiver;
        FinderJumpInfo finderJumpInfo = b0Var.f384641f;
        if (finderJumpInfo != null) {
            t2.g(t2.f429717a, b0Var.f384639d, new l0(finderJumpInfo), 0, null, 12, null);
        }
        return oh5.f0.f319900a;
    }
}
