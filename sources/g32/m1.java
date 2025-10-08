package g32;

import java.util.List;
import wq4.i51;
import wq4.j51;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class m1 extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public final String f235549m;

    public m1(List nicknameList, String str) {
        kotlin.jvm.internal.o.g(nicknameList, "nicknameList");
        this.f235549m = "Finder.CgiFinderGetUser";
        i51 i51Var = new i51();
        i51Var.getList(3).addAll(nicknameList);
        if (str != null) {
            i51Var.set(4, str);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = i51Var;
        j51 j51Var = new j51();
        j51Var.set(0, new kd());
        kd kdVar = (kd) j51Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = j51Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetuser";
        lVar.f66577d = 3512;
        k(lVar.a());
        String str2 = (String) ph5.n0.X(nicknameList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetUser", "init nickname:".concat(str2 == null ? "" : str2), null);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        j51 resp = (j51) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235549m, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
