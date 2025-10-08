package rb2;

import g32.i4;
import java.util.LinkedList;
import md2.j4;
import md2.k4;
import wq4.j47;
import wq4.kd;
import wq4.oh5;
import wq4.rm1;
import wq4.sm1;
import wq4.su1;

/* loaded from: classes3.dex */
public final class w0 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final String f344070u;

    /* renamed from: v, reason: collision with root package name */
    public final v0 f344071v;

    /* renamed from: w, reason: collision with root package name */
    public final rm1 f344072w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(long j16, byte[] bArr, String str, long j17, j47 tabType, com.tencent.mm.protobuf.g gVar, v0 callback) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(tabType, "tabType");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f344070u = "Finder.CgiFinderLiveGetMusicTabList";
        this.f344071v = callback;
        rm1 rm1Var = new rm1();
        this.f344072w = rm1Var;
        rm1Var.set(1, i4.f235504a.a(11752));
        rm1Var.set(3, Long.valueOf(j16));
        rm1Var.set(5, com.tencent.mm.protobuf.g.b(bArr));
        rm1Var.set(2, str);
        rm1Var.set(4, Long.valueOf(j17));
        rm1Var.set(6, gVar);
        rm1Var.set(7, Integer.valueOf(tabType.f402084d));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = rm1Var;
        sm1 sm1Var = new sm1();
        sm1Var.set(0, new kd());
        kd kdVar = (kd) sm1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = sm1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetmusictablist";
        lVar.f66577d = 11752;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("CgiFinderLiveGetMusicTabList init ");
        sb6.append(rm1Var.getLong(3));
        sb6.append(',');
        sb6.append(rm1Var.getString(2));
        sb6.append(",tab type:");
        sb6.append(rm1Var.getInteger(7));
        sb6.append(",liveCookies is null:");
        sb6.append(rm1Var.getByteString(5) == null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveGetMusicTabList", sb6.toString(), null);
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        sm1 resp = (sm1) fVar;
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
        String str2 = this.f344070u;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string, null);
        if (j4.f304079a.E()) {
            LinkedList<su1> list2 = resp.getList(1);
            StringBuilder sb7 = new StringBuilder("\u641c\u7d22 tab:" + this.f344072w.getInteger(7) + '\n');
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
        k72.h hVar = (k72.h) this.f344071v;
        hVar.getClass();
        ah0.v.V(new k72.g(i17, hVar.f286784a, i16, str, hVar.f286785b, resp, hVar.f286786c));
    }
}
