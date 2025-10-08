package ut;

import com.tencent.mm.autogen.events.MsgSynchronizeStartEvent;
import dl.yj;

/* loaded from: classes7.dex */
public class x2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MsgSynchronizeStartEvent f375553d;

    public x2(y2 y2Var, MsgSynchronizeStartEvent msgSynchronizeStartEvent) {
        this.f375553d = msgSynchronizeStartEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        MsgSynchronizeStartEvent msgSynchronizeStartEvent = this.f375553d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupCore", "receive msgSynchronizeStartEvent run userCloseMsgSync[%b]", Boolean.valueOf(msgSynchronizeStartEvent.f51847g.f214651c));
        yj yjVar = msgSynchronizeStartEvent.f51847g;
        if (yjVar.f214651c) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(466L, 13L, 1L, false);
            return;
        }
        byte[] bArr = yjVar.f214649a;
        if (bArr == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BackupCore", "msgsynchronize loginconfirmok key is null!", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(466L, 14L, 1L, false);
            return;
        }
        int i16 = yjVar.f214650b;
        n73.k kVar = n73.k.f309290f;
        if (kVar == null) {
            n73.k.f309290f = new n73.k();
        } else {
            kVar.a();
            n73.k.f309290f = new n73.k();
        }
        n73.k kVar2 = n73.k.f309290f;
        String str = yjVar.f214652d;
        kVar2.f309292b = i16;
        kVar2.d("afterLogin", "", bArr, str);
    }
}
