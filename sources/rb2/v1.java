package rb2;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.assist.d9;
import com.tencent.mm.plugin.finder.live.plugin.sn;
import com.tencent.mm.plugin.finder.live.plugin.tn;
import com.tencent.mm.plugin.finder.live.plugin.vk0;
import g32.i4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import md2.k4;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.o3;
import qb2.q3;
import qb2.r3;
import qb2.s3;
import qb2.w6;
import wq4.aj1;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.p02;
import wq4.r02;
import wq4.rq0;
import wq4.s02;
import wq4.s56;

/* loaded from: classes3.dex */
public final class v1 extends y {
    public final u1 A;
    public final JSONObject B;
    public final r02 C;

    /* renamed from: u, reason: collision with root package name */
    public final String f344059u;

    /* renamed from: v, reason: collision with root package name */
    public final int f344060v;

    /* renamed from: w, reason: collision with root package name */
    public final int f344061w;

    /* renamed from: x, reason: collision with root package name */
    public final List f344062x;

    /* renamed from: y, reason: collision with root package name */
    public final String f344063y;

    /* renamed from: z, reason: collision with root package name */
    public final String f344064z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(long j16, long j17, String str, int i16, String str2, int i17, String str3, String str4, String sendGiftTargetUserName, al2 al2Var, String str5, int i18, com.tencent.mm.protobuf.g gVar, byte[] bArr, Integer num, List prepareRewardSendInfo, String str6, String str7, u1 u1Var) throws JSONException {
        s56 s56VarS0;
        super(null, 1, null);
        kotlin.jvm.internal.o.g(sendGiftTargetUserName, "sendGiftTargetUserName");
        kotlin.jvm.internal.o.g(prepareRewardSendInfo, "prepareRewardSendInfo");
        this.f344059u = str;
        this.f344060v = i16;
        this.f344061w = i18;
        this.f344062x = prepareRewardSendInfo;
        this.f344063y = str6;
        this.f344064z = str7;
        this.A = u1Var;
        this.B = new JSONObject();
        r02 r02Var = new r02();
        this.C = r02Var;
        int i19 = i17 * i16;
        r02Var.set(1, i4.f235504a.b(5891, al2Var));
        if (num != null) {
            int iIntValue = num.intValue();
            rq0 rq0Var = (rq0) r02Var.getCustom(1);
            if (rq0Var != null) {
                rq0Var.set(6, Integer.valueOf(iIntValue));
            }
        }
        r02Var.set(4, Long.valueOf(j16));
        r02Var.set(3, Long.valueOf(j17));
        r02Var.set(5, str);
        r02Var.set(6, Integer.valueOf(i16));
        r02Var.set(7, Integer.valueOf(i19));
        r02Var.set(2, str2);
        r02Var.set(8, str3);
        r02Var.set(9, str4);
        r02Var.set(12, sendGiftTargetUserName);
        r02Var.set(13, str5);
        r02Var.set(14, Integer.valueOf(i18));
        r02Var.set(15, gVar);
        r02Var.set(18, str6);
        r02Var.set(17, str7);
        r02Var.set(10, com.tencent.mm.protobuf.g.b(bArr));
        LinkedList list = r02Var.getList(16);
        ArrayList arrayList = new ArrayList();
        for (Object obj : prepareRewardSendInfo) {
            p02 p02Var = ((vk0) obj).f108753b;
            if ((p02Var == null || p02Var.getByteString(1) == null) ? false : true) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p02 p02Var2 = ((vk0) it.next()).f108753b;
            arrayList2.add(p02Var2 != null ? p02Var2.getByteString(1) : null);
        }
        list.addAll(arrayList2);
        List list2 = this.f344062x;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            p02 p02Var3 = ((vk0) obj2).f108753b;
            if ((p02Var3 == null || p02Var3.getList(3) == null) ? false : true) {
                arrayList3.add(obj2);
            }
        }
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            vk0 vk0Var = (vk0) it5.next();
            LinkedList list3 = this.C.getList(20);
            p02 p02Var4 = vk0Var.f108753b;
            List list4 = p02Var4 != null ? p02Var4.getList(3) : null;
            if (list4 == null) {
                list4 = ph5.p0.f327427d;
            }
            list3.addAll(list4);
        }
        this.B.put("reward_product_id", this.C.getString(5));
        this.B.put("reward_product_count", this.C.getInteger(6));
        z52.h hVarE = w6.f335063a.e(this.f344059u);
        String string = (hVarE == null || (s56VarS0 = hVarE.S0()) == null) ? null : s56VarS0.getString(0);
        this.C.set(19, string);
        StringBuilder sb6 = new StringBuilder("liveId:");
        sb6.append(j16);
        sb6.append(" objectId:");
        sb6.append(j17);
        sb6.append(" rewardProductId:");
        sb6.append(this.f344059u);
        sb6.append(" rewardProductCount:");
        sb6.append(this.f344060v);
        sb6.append(" fromUser:");
        sb6.append(str2);
        sb6.append(" toUser:");
        sb6.append(sendGiftTargetUserName);
        sb6.append(" requestId:");
        sb6.append(str3);
        sb6.append(" wecoin:");
        sb6.append(i17);
        sb6.append(",amountPrice:");
        sb6.append(i19);
        sb6.append(", reward_type:");
        sb6.append(this.f344061w);
        sb6.append(",reward_ext_info:");
        sb6.append(gVar != null ? gVar.i() : null);
        sb6.append(",live_identity:");
        rq0 rq0Var2 = (rq0) this.C.getCustom(1);
        sb6.append(rq0Var2 != null ? Integer.valueOf(rq0Var2.getInteger(6)) : null);
        sb6.append(", pkgBatchId:");
        sb6.append(this.f344063y);
        sb6.append(", pkgDurationId:");
        sb6.append(this.f344064z);
        sb6.append(", skinId:");
        sb6.append(string);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveReward", sb6.toString(), null);
        yo3.l.INSTANCE.Zf(540999695, 7);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = this.C;
        s02 s02Var = new s02();
        s02Var.set(0, new kd());
        kd kdVar = (kd) s02Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = s02Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivereward";
        lVar.f66577d = 5891;
        k(lVar.a());
    }

    @Override // qp2.j
    public List p() {
        return ph5.b0.c(new oh5.l("reward_type", String.valueOf(this.C.getInteger(14))));
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() {
        return this.B;
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        int i18;
        int i19;
        s3 s3Var;
        s02 resp = (s02) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveReward", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        u1 u1Var = this.A;
        if (u1Var != null) {
            s3 s3Var2 = (s3) u1Var;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "doPostGift errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str + ", bill_no:" + resp.getString(1), null);
            d9.f96622a.d(s3Var2.f334889a);
            tn tnVar = s3Var2.f334890b;
            if (i17 == 0 || i17 == -200042) {
                i18 = 3;
                com.tencent.mm.protobuf.g byteString = resp.getByteString(2);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                String str2 = s3Var2.f334894f;
                int i26 = s3Var2.f334895g;
                String str3 = s3Var2.f334896h;
                o3 o3Var = new o3(tnVar, str2, i26, str3);
                q3 q3Var = new q3(tnVar, str2, i26, str3);
                r3 r3Var = new r3(tnVar, str2, i26, str3);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "[WeCoin] sessionID:" + s3Var2.f334891c + " consumeGift:" + bArrG + " businessId:" + s3Var2.f334893e, null);
                Context context = s3Var2.f334892d;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ge4.l lVar = new ge4.l(1, (FragmentActivity) context, o3Var, q3Var, r3Var);
                if (bArrG == null) {
                    bArrG = new byte[0];
                }
                lVar.f237859g = bArrG;
                ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).getClass();
                new cf4.u(lVar).f();
            } else {
                if (tnVar != null) {
                    i19 = 1;
                    s3Var = s3Var2;
                    i18 = 3;
                    tn.b(tnVar, false, i17, sn.f108303e, null, null, 0, null, str, null, 272, null);
                } else {
                    i19 = 1;
                    s3Var = s3Var2;
                    i18 = 3;
                }
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(22129, Integer.valueOf(i19), s3Var.f334891c, "", Integer.valueOf(i19), Integer.valueOf(i18), Integer.valueOf(i17), str);
                g0Var.z(d9.f96629h, 80L);
            }
        } else {
            i18 = 3;
        }
        k4.f304092a.p1(i16, i17, (aj1) resp.getCustom(i18), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
    }
}
