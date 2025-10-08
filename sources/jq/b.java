package jq;

import com.tencent.mm.modelbase.n1;
import java.util.List;
import java.util.UUID;
import rg0.j1;
import wq4.cc;
import wq4.dc;

/* loaded from: classes10.dex */
public final class b extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public final int f281913m;

    /* renamed from: n, reason: collision with root package name */
    public final String f281914n;

    public b(int i16, int i17, List md5List) {
        kotlin.jvm.internal.o.g(md5List, "md5List");
        this.f281913m = i16;
        String str = UUID.randomUUID().toString() + '_' + System.currentTimeMillis();
        this.f281914n = str;
        cc ccVar = new cc();
        dc dcVar = new dc();
        ccVar.f396297e = i17;
        ccVar.f396296d.addAll(md5List);
        ccVar.f396298f = i16;
        ccVar.f396300h = j1.u().d().v(du1.g.K(i16), null);
        ccVar.f396301i = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ccVar;
        lVar.f66575b = dcVar;
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmbackupemojioperate";
        lVar.f66577d = 698;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        int i18 = this.f281913m;
        if (i16 == 0 && i17 == 0) {
            j1.u().d().x(du1.g.K(i18), this.f281914n);
        } else if (i17 == -2048) {
            new t(i18, null).a();
        }
    }
}
