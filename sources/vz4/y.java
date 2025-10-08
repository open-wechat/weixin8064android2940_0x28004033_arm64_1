package vz4;

import com.tencent.mm.autogen.mmdata.rpt.SendFileActionReportStruct;

/* loaded from: classes7.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f387793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bn4.b f387794e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f387795f;

    public y(int i16, bn4.b bVar, String str) {
        this.f387793d = i16;
        this.f387794e = bVar;
        this.f387795f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String lowerCase;
        bn4.a aVar;
        bn4.a aVar2;
        String strT;
        bn4.a aVar3;
        SendFileActionReportStruct sendFileActionReportStruct = new SendFileActionReportStruct();
        sendFileActionReportStruct.f57262d = this.f387793d;
        bn4.b bVar = this.f387794e;
        sendFileActionReportStruct.f57263e = (bVar == null || (aVar3 = (bn4.a) bVar.getCustom(bVar.f17155e + 8)) == null) ? 0L : aVar3.getLong(aVar3.f437857d + 0);
        Long lValueOf = null;
        if (bVar == null || (aVar2 = (bn4.a) bVar.getCustom(bVar.f17155e + 8)) == null || (strT = aVar2.t()) == null) {
            lowerCase = null;
        } else {
            lowerCase = strT.toLowerCase();
            kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        }
        sendFileActionReportStruct.f57264f = sendFileActionReportStruct.b("FileExt", lowerCase, true);
        sendFileActionReportStruct.f57265g = sendFileActionReportStruct.b("ChatName", this.f387795f, true);
        if (bVar != null && (aVar = (bn4.a) bVar.getCustom(bVar.f17155e + 8)) != null) {
            lValueOf = Long.valueOf(aVar.u());
        }
        sendFileActionReportStruct.f57266h = sendFileActionReportStruct.b("MsgSvrId", String.valueOf(lValueOf), true);
        sendFileActionReportStruct.f57267i = 1L;
        sendFileActionReportStruct.k();
    }
}
