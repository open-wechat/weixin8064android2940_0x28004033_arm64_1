package rb2;

import g32.i4;
import java.util.LinkedList;
import md2.j4;
import md2.k4;
import wq4.e12;
import wq4.f12;
import wq4.kd;
import wq4.oh5;
import wq4.su1;

/* loaded from: classes3.dex */
public final class x1 extends y {

    /* renamed from: u */
    public final String f344075u;

    /* renamed from: v */
    public final w1 f344076v;

    /* renamed from: w */
    public final e12 f344077w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(long j16, byte[] bArr, String str, long j17, String query, com.tencent.mm.protobuf.g gVar, w1 callback) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f344075u = "Finder.CgiFinderLiveSearchMusicList";
        this.f344076v = callback;
        e12 e12Var = new e12();
        this.f344077w = e12Var;
        e12Var.set(1, i4.f235504a.a(6291));
        e12Var.set(4, Long.valueOf(j16));
        e12Var.set(3, com.tencent.mm.protobuf.g.b(bArr));
        e12Var.set(2, str);
        e12Var.set(5, Long.valueOf(j17));
        e12Var.set(6, query);
        e12Var.set(7, gVar);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = e12Var;
        f12 f12Var = new f12();
        f12Var.set(0, new kd());
        kd kdVar = (kd) f12Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = f12Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivesearchmusiclist";
        lVar.f66577d = 6291;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("CgiFinderLiveSearchMusicList init ");
        sb6.append(e12Var.getLong(4));
        sb6.append(',');
        sb6.append(e12Var.getString(2));
        sb6.append(",query:");
        sb6.append(e12Var.getString(6));
        sb6.append(",liveCookies is null:");
        sb6.append(e12Var.getByteString(3) == null);
        sb6.append(", last_buffer:");
        sb6.append(e12Var.getByteString(7));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveSearchMusicList", sb6.toString(), null);
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        f12 resp = (f12) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" resp size:");
        LinkedList list = resp.getList(1);
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        sb6.append(" continueFlag:");
        sb6.append(resp.getInteger(3));
        sb6.append(" thread=");
        sb6.append(Thread.currentThread());
        String string = sb6.toString();
        String str2 = this.f344075u;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string, null);
        if (j4.f304079a.E()) {
            LinkedList<su1> list2 = resp.getList(1);
            StringBuilder sb7 = new StringBuilder("\u641c\u7d22\u5185\u5bb9:" + this.f344077w.getString(6) + '\n');
            kotlin.jvm.internal.o.d(list2);
            for (su1 su1Var : list2) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(su1Var.getString(1));
                sb8.append('(');
                sb8.append(su1Var.getString(2));
                sb8.append("),url is empty:");
                String string2 = su1Var.getString(7);
                sb8.append(string2 == null || string2.length() == 0);
                sb8.append(", playable:");
                sb8.append(su1Var.getBoolean(6));
                sb8.append('\n');
                sb7.append(sb8.toString());
            }
            k4 k4Var = k4.f304092a;
            String string3 = sb7.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            k4Var.M2(str2, string3);
        }
        this.f344076v.a(i16, i17, str, resp);
    }
}
