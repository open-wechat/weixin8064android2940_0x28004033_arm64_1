package rb2;

import g32.i4;
import java.util.LinkedList;
import java.util.List;
import wq4.ag1;
import wq4.bg1;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes3.dex */
public final class e0 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f343953u;

    /* renamed from: v, reason: collision with root package name */
    public final d0 f343954v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(long j16, byte[] bArr, String str, long j17, int i16, List songInfoList, d0 d0Var) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(songInfoList, "songInfoList");
        this.f343953u = "Finder.CgiFinderLiveBatchGetMusicInfo";
        this.f343954v = d0Var;
        ag1 ag1Var = new ag1();
        ag1Var.set(1, i4.f235504a.a(6887));
        ag1Var.set(6, Long.valueOf(j16));
        ag1Var.set(5, com.tencent.mm.protobuf.g.b(bArr));
        ag1Var.set(2, str);
        ag1Var.set(7, Long.valueOf(j17));
        ag1Var.set(4, Integer.valueOf(i16));
        ag1Var.set(3, new LinkedList());
        ag1Var.set(8, new LinkedList(songInfoList));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ag1Var;
        bg1 bg1Var = new bg1();
        bg1Var.set(0, new kd());
        kd kdVar = (kd) bg1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = bg1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivebatchgetmusicinfo";
        lVar.f66577d = 6887;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("CgiFinderLiveBatchGetMusicInfo init ");
        sb6.append(ag1Var.getLong(6));
        sb6.append(',');
        sb6.append(ag1Var.getString(2));
        sb6.append(',');
        sb6.append(ag1Var.getInteger(4));
        sb6.append(",liveCookies is null:");
        sb6.append(ag1Var.getByteString(5) == null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveBatchGetMusicInfo", sb6.toString(), null);
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        bg1 resp = (bg1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread();
        String str3 = this.f343953u;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        d0 d0Var = this.f343954v;
        if (d0Var != null) {
            d0Var.a(i16, i17, str, resp);
        }
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "FinderLiveBatchGetMusicInfoResponse:" + ah0.b0.g(resp), null);
        }
    }
}
