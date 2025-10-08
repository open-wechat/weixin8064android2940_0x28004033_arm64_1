package rc2;

import android.content.Context;
import wq4.jx1;
import wq4.w12;

/* loaded from: classes.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f344272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f344273e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jx1 f344274f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(y1 y1Var, com.tencent.mm.protobuf.g gVar, jx1 jx1Var) {
        super(0);
        this.f344272d = y1Var;
        this.f344273e = gVar;
        this.f344274f = jx1Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.live.plugin.j jVar = com.tencent.mm.plugin.finder.live.plugin.o.f107658n;
        y1 y1Var = this.f344272d;
        Context contextM = y1Var.m();
        kotlin.jvm.internal.o.f(contextM, "access$getContext(...)");
        tb2.e eVarS0 = y1Var.f344335e.S0();
        w12 w12Var = new w12();
        com.tencent.mm.protobuf.g gVar = this.f344273e;
        byte[] bArrG = gVar != null ? gVar.g() : null;
        if (bArrG != null) {
            try {
                w12Var.parseFrom(bArrG);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        qd2.h0 h0Var = new qd2.h0(w12Var);
        jx1 jx1Var = this.f344274f;
        h0Var.f335635s = jx1Var.getByteString(5);
        h0Var.f335636t = jx1Var.getByteString(6);
        String string = jx1Var.getString(4);
        h0Var.f335625f = string != null ? string : "";
        jVar.a(contextM, eVarS0, y1Var.f344336f, h0Var);
        return oh5.f0.f319900a;
    }
}
