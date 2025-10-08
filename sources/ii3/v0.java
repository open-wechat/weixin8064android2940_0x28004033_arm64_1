package ii3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.r11;
import wq4.rq0;
import wq4.s11;

/* loaded from: classes2.dex */
public final class v0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f270424d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f270425e;

    /* renamed from: f, reason: collision with root package name */
    public final String f270426f = "Finder.NetSceneAudioPanelGetFinderLikedList";

    public v0(com.tencent.mm.protobuf.g gVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3965;
        r11 r11Var = new r11();
        r11Var.set(1, 0L);
        r11Var.set(3, gVar);
        r11Var.set(2, ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(null));
        r11Var.set(5, "");
        r11Var.set(6, 0);
        rq0 rq0Var = new rq0();
        rq0Var.set(1, 101);
        r11Var.set(4, rq0Var);
        lVar.f66574a = r11Var;
        lVar.f66577d = 3965;
        lVar.f66575b = new s11();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetlikedlist";
        this.f270424d = lVar.a();
        m2.j("Finder.NetSceneAudioPanelGetFinderLikedList", " init:NetSceneAudioPanelGetFinderLikedList " + r11Var.getString(2), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f270425e = u0Var;
        return dispatch(sVar, this.f270424d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3965;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j(this.f270426f, "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f270425e;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
