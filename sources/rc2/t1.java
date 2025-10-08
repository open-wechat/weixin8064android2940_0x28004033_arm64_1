package rc2;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.plugin.c20;
import com.tencent.mm.plugin.finder.live.plugin.g20;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.b0 f344301d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f344302e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f344303f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(qd2.b0 b0Var, y1 y1Var, com.tencent.mm.protobuf.g gVar) {
        super(0);
        this.f344301d = b0Var;
        this.f344302e = y1Var;
        this.f344303f = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        com.tencent.mm.protobuf.g gVar = this.f344303f;
        byte[] bArrG = gVar != null ? gVar.g() : null;
        if (bArrG != null) {
            try {
                finderJumpInfo.parseFrom(bArrG);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        qd2.b0 b0Var = this.f344301d;
        b0Var.getClass();
        b0Var.f335569v = finderJumpInfo;
        c20 c20Var = g20.f106696m;
        Context contextM = this.f344302e.m();
        kotlin.jvm.internal.o.f(contextM, "access$getContext(...)");
        c20Var.a(contextM, new qd2.b0(b0Var.f335569v, b0Var.f335570w));
        return oh5.f0.f319900a;
    }
}
