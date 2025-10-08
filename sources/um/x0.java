package um;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;

/* loaded from: classes7.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z0 f374245d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(z0 z0Var) {
        super(0);
        this.f374245d = z0Var;
    }

    @Override // di5.a
    public Object invoke() {
        z0 z0Var = this.f374245d;
        boolean zG4 = d3.g4(z0Var.Q3());
        boolean z16 = (zG4 || d3.K3(z0Var.Q3())) ? false : true;
        m2.j("MicroMsg.SingleRoomOperationUIC", "isSingleChatConvBoxOpen switch:true isKefu:" + zG4 + " isEntryOpen:" + z16, null);
        return Boolean.valueOf(z16);
    }
}
