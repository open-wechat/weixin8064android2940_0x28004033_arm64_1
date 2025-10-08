package rb2;

import g32.i4;
import wq4.at1;
import wq4.bt1;
import wq4.kd;
import wq4.oh5;
import wq4.sf1;

/* loaded from: classes3.dex */
public final class d1 extends y {

    /* renamed from: u */
    public final String f343946u;

    /* renamed from: v */
    public final int f343947v;

    /* renamed from: w */
    public final c1 f343948w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(long j16, byte[] bArr, String str, long j17, sf1 musicInfo, int i16, c1 callback) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(musicInfo, "musicInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f343946u = "Finder.CgiFinderLiveModBackgroundMusic";
        this.f343947v = i16;
        this.f343948w = callback;
        at1 at1Var = new at1();
        at1Var.set(1, i4.f235504a.a(6813));
        at1Var.set(5, Long.valueOf(j16));
        at1Var.set(4, com.tencent.mm.protobuf.g.b(bArr));
        at1Var.set(2, str);
        at1Var.set(6, Long.valueOf(j17));
        at1Var.set(3, musicInfo);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = at1Var;
        bt1 bt1Var = new bt1();
        bt1Var.set(0, new kd());
        kd kdVar = (kd) bt1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = bt1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivemodbackgroundmusic";
        lVar.f66577d = 6813;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("CgiFinderLiveModBackgroundMusic init ");
        sb6.append(at1Var.getLong(5));
        sb6.append(',');
        sb6.append(at1Var.getString(2));
        sb6.append(", times:");
        sb6.append(i16);
        sb6.append(", song_id_list:");
        sf1 sf1Var = (sf1) at1Var.getCustom(3);
        sb6.append(sf1Var != null ? sf1Var.getList(0) : null);
        sb6.append(",liveCookies is null:");
        sb6.append(at1Var.getByteString(4) == null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveModBackgroundMusic", sb6.toString(), null);
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        bt1 resp = (bt1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" times:");
        int i18 = this.f343947v;
        sb6.append(i18);
        sb6.append(" thread=");
        sb6.append(Thread.currentThread());
        com.tencent.mm.sdk.platformtools.m2.j(this.f343946u, sb6.toString(), null);
        jd2.a aVar = (jd2.a) this.f343948w;
        aVar.getClass();
        if (!(i16 == 0 && i17 == 0) && i18 < 3) {
            long j16 = aVar.f279345a;
            byte[] bArr = aVar.f279346b;
            String str2 = aVar.f279347c;
            long j17 = aVar.f279348d;
            sf1 musicInfo = aVar.f279349e;
            kotlin.jvm.internal.o.g(musicInfo, "musicInfo");
            new d1(j16, bArr, str2, j17, musicInfo, i18 + 1, new jd2.a(j16, bArr, str2, j17, musicInfo)).j();
        }
    }
}
