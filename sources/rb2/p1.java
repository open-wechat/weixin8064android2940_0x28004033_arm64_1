package rb2;

import gl.d4;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import p62.pb;
import wq4.bv0;
import wq4.cv0;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class p1 extends y {

    /* renamed from: u */
    public final String f344025u;

    /* renamed from: v */
    public final JSONObject f344026v;

    /* renamed from: w */
    public final JSONObject f344027w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(rq0 rq0Var, String str, String str2, long j16, long j17, int i16, long j18, int i17, l1 l1Var, int i18, kotlin.jvm.internal.i iVar) throws JSONException {
        super(null, 1, null);
        long j19 = (i18 & 8) != 0 ? 0L : j16;
        long j26 = (i18 & 16) == 0 ? j17 : 0L;
        int i19 = (i18 & 128) != 0 ? 0 : i17;
        this.f344025u = "Finder.CgiFinderLivePrepare";
        bv0 bv0Var = new bv0();
        JSONObject jSONObject = new JSONObject();
        this.f344026v = jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        this.f344027w = jSONObject2;
        bv0Var.set(1, rq0Var);
        bv0Var.set(2, str);
        bv0Var.set(3, str2);
        bv0Var.set(4, Long.valueOf(j19));
        bv0Var.set(5, Long.valueOf(j26));
        LinkedList linkedList = new LinkedList();
        h82.a0 a0Var = h82.a0.f259810a;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(h82.a0.f259812c);
        linkedList.addAll(arrayList);
        bv0Var.set(7, linkedList);
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        bv0Var.set(8, Long.valueOf(qa5.i.f334114a));
        bv0Var.set(9, Integer.valueOf(pb.f325060b));
        bv0Var.set(10, Integer.valueOf(i19));
        jSONObject2.put("mic_live_id", j26);
        jSONObject2.put("mic_object_id", j19);
        jSONObject.put(d4.COL_USERNAME, str2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLivePrepare", "CgiFinderLivePrepare finderUsername " + str + " micFinderUsername " + str2 + " micObjectId " + j19 + " micLiveId " + j26, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = bv0Var;
        cv0 cv0Var = new cv0();
        cv0Var.setBaseResponse(new kd());
        kd baseResponse = cv0Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        lVar.f66575b = cv0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercreateliveprepare";
        lVar.f66577d = 5874;
        k(lVar.a());
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f344026v;
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357891e;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.f344027w;
    }

    /* JADX WARN: Removed duplicated region for block: B:318:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x027a  */
    @Override // qp2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(int r21, int r22, java.lang.String r23, com.tencent.mm.protobuf.f r24, com.tencent.mm.modelbase.n1 r25) {
        /*
            Method dump skipped, instructions count: 1452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rb2.p1.z(int, int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.modelbase.n1):void");
    }
}
