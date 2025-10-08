package rb2;

import g32.i4;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import wq4.kd;
import wq4.lz3;
import wq4.ma4;
import wq4.no0;
import wq4.oh5;
import wq4.oo0;

/* loaded from: classes3.dex */
public final class e extends y {

    /* renamed from: u, reason: collision with root package name */
    public final d f343950u;

    /* renamed from: v, reason: collision with root package name */
    public final String f343951v;

    /* renamed from: w, reason: collision with root package name */
    public final no0 f343952w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(long j16, long j17, String str, byte[] bArr, int i16, String str2, int i17, c micData, int i18, d dVar) {
        String string;
        super(null, 1, null);
        kotlin.jvm.internal.o.g(micData, "micData");
        this.f343950u = dVar;
        this.f343951v = "Finder.CgiFinderActivateLiveMic";
        no0 no0Var = new no0();
        this.f343952w = no0Var;
        no0Var.set(3, Long.valueOf(j16));
        no0Var.set(1, i4.f235504a.a(6802));
        no0Var.set(4, Long.valueOf(j17));
        no0Var.set(5, str);
        no0Var.set(7, np2.c.f(this.f338750n));
        no0Var.set(6, Integer.valueOf(i16));
        no0Var.set(2, com.tencent.mm.protobuf.g.b(bArr));
        no0Var.set(8, str2);
        no0Var.set(14, Integer.valueOf(i18));
        no0Var.set(9, Integer.valueOf(i17));
        no0Var.set(15, Long.valueOf(kc.c()));
        ma4 ma4Var = micData.f343936a;
        no0Var.set(16, ma4Var);
        no0Var.set(10, micData.f343937b);
        LinkedList linkedList = micData.f343938c;
        no0Var.set(11, linkedList == null ? new LinkedList() : linkedList);
        LinkedList<lz3> linkedList2 = micData.f343939d;
        no0Var.set(12, linkedList2 == null ? new LinkedList() : linkedList2);
        LinkedList linkedList3 = micData.f343940e;
        no0Var.set(13, linkedList3 == null ? new LinkedList() : linkedList3);
        StringBuilder sb6 = new StringBuilder("activate live mic id:");
        sb6.append(j16);
        sb6.append(" objectId:");
        sb6.append(j17);
        sb6.append(" objectNonceId:");
        sb6.append(str);
        sb6.append(" reportScene: ");
        sb6.append(i18);
        sb6.append(" sessionId:");
        sb6.append(str2);
        sb6.append(" micType: ");
        sb6.append(i17);
        sb6.append(" anchorSelfSeatPos: ");
        sb6.append(ma4Var.getInteger(4));
        sb6.append(" self: ");
        sb6.append(linkedList != null ? A(linkedList) : null);
        sb6.append(" otherInfo: ");
        if (linkedList2 != null) {
            StringBuilder sb7 = new StringBuilder();
            for (lz3 lz3Var : linkedList2) {
                LinkedList list = lz3Var.getList(1);
                String strA = list != null ? A(list) : "";
                StringBuilder sb8 = new StringBuilder("otherAnchorId: ");
                ma4 ma4Var2 = (ma4) lz3Var.getCustom(0);
                sb8.append(ma4Var2 != null ? ma4Var2.getString(0) : null);
                sb8.append(" anchorSession: ");
                ma4 ma4Var3 = (ma4) lz3Var.getCustom(0);
                sb8.append(ma4Var3 != null ? ma4Var3.getString(1) : null);
                sb8.append("  otherAudience: ");
                sb8.append(strA);
                sb7.append(sb8.toString());
            }
            string = sb7.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        } else {
            string = null;
        }
        sb6.append(string);
        sb6.append(" unrecognized: ");
        sb6.append(linkedList3 != null ? A(linkedList3) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderActivateLiveMic", sb6.toString(), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = this.f343952w;
        oo0 oo0Var = new oo0();
        oo0Var.set(0, new kd());
        kd kdVar = (kd) oo0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = oo0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderactivatelivemic";
        lVar.f66577d = 6802;
        k(lVar.a());
    }

    public final String A(LinkedList linkedList) {
        kotlin.jvm.internal.o.g(linkedList, "<this>");
        StringBuilder sb6 = new StringBuilder();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ma4 ma4Var = (ma4) it.next();
            sb6.append("sdkid: " + ma4Var.getString(0) + " seatPos: " + ma4Var.getInteger(4) + " session: " + ma4Var.getString(1) + " is_video_enabled: " + ma4Var.getBoolean(2) + " is_audio_enabled: " + ma4Var.getBoolean(3) + '\n');
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        oo0 resp = (oo0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343951v, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        d dVar = this.f343950u;
        if (dVar != null) {
            yb2.a aVar = (yb2.a) dVar;
            StringBuilder sb6 = new StringBuilder("doRefreshMicIntercom onCgiBack errCode:");
            sb6.append(i17);
            sb6.append(" reportScene: ");
            int i18 = aVar.f433605a;
            sb6.append(i18);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicHeartBeat", sb6.toString(), null);
            if (i17 != 0 && i18 == 1) {
                yb2.e.f433610h = true;
            }
            yb2.e eVar = aVar.f433606b;
            if (eVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicHeartBeat", "doRefreshMicIntercom onCgiBack isNeedClose: " + eVar.f433611e + " errCode:" + i17 + " heartbeat_interval: " + resp.getLong(2), null);
                eVar.f433613d.a();
                if (eVar.f433611e) {
                    return;
                }
                if (i17 == 0) {
                    eVar.a(resp.getLong(2) * 1000);
                } else {
                    eVar.a(20000L);
                }
            }
        }
    }
}
