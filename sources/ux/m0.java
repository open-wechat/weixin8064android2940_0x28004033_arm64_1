package ux;

import com.tencent.mm.storage.i8;
import com.tencent.pigeon.ecs.EcsGiftStatusInfoForUpdate;
import r53.i3;

/* loaded from: classes7.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EcsGiftStatusInfoForUpdate f376613d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f376614e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f376615f;

    public m0(EcsGiftStatusInfoForUpdate ecsGiftStatusInfoForUpdate, String str, o0 o0Var) {
        this.f376613d = ecsGiftStatusInfoForUpdate;
        this.f376614e = str;
        this.f376615f = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("updateEcsGiftMsgStatus, status:");
        EcsGiftStatusInfoForUpdate ecsGiftStatusInfoForUpdate = this.f376613d;
        sb6.append(ecsGiftStatusInfoForUpdate.getStatus());
        sb6.append(", wording:");
        sb6.append(ecsGiftStatusInfoForUpdate.getStatusWording());
        sb6.append(", version:");
        sb6.append(ecsGiftStatusInfoForUpdate.getStatusVersion());
        sb6.append(", style:");
        sb6.append(ecsGiftStatusInfoForUpdate.getStatusStyle());
        sb6.append(", detail wording:");
        sb6.append(ecsGiftStatusInfoForUpdate.getDetailStatusWording());
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", sb6.toString(), null);
        if (ecsGiftStatusInfoForUpdate.getStatus() == null || ecsGiftStatusInfoForUpdate.getStatusStyle() == null || ecsGiftStatusInfoForUpdate.getStatusVersion() == null || ecsGiftStatusInfoForUpdate.getStatusWording() == null || ecsGiftStatusInfoForUpdate.getDetailStatusWording() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "updateEcsGiftMsgStatus failed", null);
            return;
        }
        wx.f fVarA = wx.d.f417803a.a();
        String str = this.f376614e;
        wx.e eVarX0 = fVarA.x0(str);
        long j16 = eVarX0.field_msgLocalId;
        String str2 = eVarX0.field_talkerUserName;
        sn0.f0 f0Var = sn0.g0.U0;
        i8 i8VarK = f0Var.k(str2, j16);
        if (i8VarK != null) {
            qn4.c cVar = new qn4.c();
            String strJ = i8VarK.j();
            if (strJ == null) {
                strJ = "";
            }
            cVar.fromXml(strJ);
            bn4.b bVarM = cVar.m();
            cn4.a aVar = bVarM != null ? (cn4.a) bVarM.getCustom(bVarM.f17155e + 64) : null;
            if (aVar == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "updateEcsGiftMsgStatus, ecsGiftAppMsgInfo is null", null);
                return;
            }
            if (aVar.u().size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "updateEcsGiftMsgStatus, gift app msg gift list size is empty", null);
                return;
            }
            cn4.b bVar = (cn4.b) aVar.u().get(0);
            Long status = ecsGiftStatusInfoForUpdate.getStatus();
            kotlin.jvm.internal.o.d(status);
            bVar.z(status.longValue());
            cn4.b bVar2 = (cn4.b) aVar.u().get(0);
            Long statusVersion = ecsGiftStatusInfoForUpdate.getStatusVersion();
            kotlin.jvm.internal.o.d(statusVersion);
            bVar2.B(statusVersion.longValue());
            cn4.b bVar3 = (cn4.b) aVar.u().get(0);
            Long statusStyle = ecsGiftStatusInfoForUpdate.getStatusStyle();
            kotlin.jvm.internal.o.d(statusStyle);
            bVar3.A(statusStyle.longValue());
            cn4.b bVar4 = (cn4.b) aVar.u().get(0);
            String statusWording = ecsGiftStatusInfoForUpdate.getStatusWording();
            kotlin.jvm.internal.o.d(statusWording);
            bVar4.C(statusWording);
            cn4.b bVar5 = (cn4.b) aVar.u().get(0);
            String detailStatusWording = ecsGiftStatusInfoForUpdate.getDetailStatusWording();
            kotlin.jvm.internal.o.d(detailStatusWording);
            bVar5.y(detailStatusWording);
            String xml = cVar.toXml(false);
            o0 o0Var = this.f376615f;
            i8VarK.g1(o0Var.Ia(i8VarK, xml));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "updateEcsGiftMsgStatus, giftMsgId:" + str, null);
            i8 i8VarK2 = f0Var.k(str2, j16);
            if (i8VarK2 == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "updateEcsGiftMsgStatus, gift app msg gift list size is empty", null);
                return;
            }
            if (!o0Var.fa(i8VarK2, i8VarK)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "updateEcsGiftMsgStatus, update failed", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "updateEcsGiftMsgStatus, update msg by id: " + ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8VarK.getMsgId(), i8VarK, true), null);
        }
    }
}
