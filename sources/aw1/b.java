package aw1;

import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.m2;
import yv1.h1;
import yv1.k1;

/* loaded from: classes10.dex */
public class b extends a implements d {

    /* renamed from: d, reason: collision with root package name */
    public final d f10050d;

    public b(mv1.d dVar, d dVar2) {
        super(dVar, dVar2);
        this.f10048b = this;
        this.f10050d = dVar2;
    }

    @Override // aw1.d
    public void a(long j16, int i16, int i17, String str) {
        int i18;
        m2.j("MicroMsg.exdevice.ExDeviceTaskSwitchViewPush", "onTaskSceneEnd, SwitchViewPush taskId = %d, errType = %d, errCode = %d, errMsg = %s", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str);
        mv1.d dVar = this.f10047a;
        sv1.n nVar = (sv1.n) ((mv1.i) dVar).f307299d;
        if (nVar == null) {
            m2.e("MicroMsg.exdevice.ExDeviceCmdSwitchViewPush", "null = pushReq", null);
            i18 = -1;
        } else {
            i18 = nVar.f359349e;
        }
        if (2 == i18) {
            m2.j("MicroMsg.exdevice.ExDeviceTaskSwitchViewPush", "Switch view push has been sended to device, now try to check close strategy", null);
            zv1.b bVarG1 = l3.ya().g1(dVar.f307296a + "");
            if (bVarG1 == null) {
                m2.e("MicroMsg.exdevice.ExDeviceTaskSwitchViewPush", "get hdinfo by mac failed!!!, Mac = %d", Long.valueOf(dVar.f307296a));
                d dVar2 = this.f10050d;
                if (dVar2 != null) {
                    dVar2.a(j16, i16, i17, str);
                    return;
                }
                return;
            }
            int i19 = bVarG1.field_closeStrategy;
            if (i19 == 1) {
                m2.j("MicroMsg.exdevice.ExDeviceTaskSwitchViewPush", "the close Strategy is %d, stop channel(device id = %d)", Integer.valueOf(i19), Long.valueOf(dVar.f307296a));
                if (h1.c().f93461a != null) {
                    ((k1) h1.c().f93461a).e(dVar.f307296a);
                }
            } else if (i19 != 2) {
                m2.e("MicroMsg.exdevice.ExDeviceTaskSwitchViewPush", "Error close strategy(%d)", Integer.valueOf(i19));
            } else {
                m2.j("MicroMsg.exdevice.ExDeviceTaskSwitchViewPush", "the close Strategy is %d, Record it(%d) in the shut down device list", Integer.valueOf(i19), Long.valueOf(dVar.f307296a));
                if (!zv1.a.a("shut_down_device", dVar.f307296a)) {
                    m2.e("MicroMsg.exdevice.ExDeviceTaskSwitchViewPush", "MMExDeviceCore.getDeviceInfoManager().addShutDownDevice failed!!!", null);
                }
            }
        }
        d dVar3 = this.f10050d;
        if (dVar3 != null) {
            dVar3.a(j16, i16, i17, str);
        }
    }
}
