package com.tencent.mm.plugin.voip.model;

import wq4.aq6;
import wq4.bc5;

/* loaded from: classes13.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ aq6 f166487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f166488e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j3 f166489f;

    public g3(j3 j3Var, aq6 aq6Var, boolean z16) {
        this.f166489f = j3Var;
        this.f166487d = aq6Var;
        this.f166488e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] byteArray;
        byte[] byteArray2;
        aq6 aq6Var = this.f166487d;
        if (aq6Var == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("__onGotNewConnData begin local conn set seq ");
        j3 j3Var = this.f166489f;
        sb6.append(j3Var.f166638a.K);
        sb6.append(" recv conn set seq ");
        sb6.append(aq6Var.f395019m);
        nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", sb6.toString());
        int i16 = aq6Var.f395019m;
        g1 g1Var = j3Var.f166638a;
        if (i16 <= g1Var.K) {
            nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "the recieved conn set is too old");
            return;
        }
        g1Var.K = i16;
        nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "new relay conn cnt: " + aq6Var.f395013d.f395451d + " new direct conn cnt: " + aq6Var.f395014e.f396288d);
        try {
            byteArray = aq6Var.f395013d.toByteArray();
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipSyncHandle", "conn info to byte array fail..", null);
            byteArray = null;
        }
        int iAddNewRelayConns = j3Var.f166638a.f166478x.AddNewRelayConns(byteArray, byteArray.length, 0, false);
        if (iAddNewRelayConns != 0) {
            nd4.d0.b("MicroMsg.Voip.VoipSyncHandle", "add new relay conns fail ret:" + iAddNewRelayConns);
        }
        try {
            byteArray2 = aq6Var.f395014e.toByteArray();
        } catch (Exception unused2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipSyncHandle", "conn info to byte array fail..", null);
            byteArray2 = null;
        }
        int iAddNewDirectConns = j3Var.f166638a.f166478x.AddNewDirectConns(byteArray2, byteArray2.length, 0);
        if (iAddNewDirectConns != 0) {
            nd4.d0.b("MicroMsg.Voip.VoipSyncHandle", "add new direct conns fail ret:" + iAddNewDirectConns);
        }
        for (int i17 = 0; i17 < aq6Var.f395015f; i17++) {
            int iActivateConn = j3Var.f166638a.f166478x.ActivateConn(((Integer) aq6Var.f395016g.get(i17)).intValue());
            if (iActivateConn != 0) {
                nd4.d0.b("MicroMsg.Voip.VoipSyncHandle", "activate conn " + aq6Var.f395016g.get(i17) + " ret:" + iActivateConn);
            }
        }
        for (int i18 = 0; i18 < aq6Var.f395017h; i18++) {
            int iInactivateConn = j3Var.f166638a.f166478x.InactivateConn(((Integer) aq6Var.f395018i.get(i18)).intValue());
            if (iInactivateConn != 0) {
                nd4.d0.b("MicroMsg.Voip.VoipSyncHandle", "inactivate conn " + aq6Var.f395018i.get(i18) + " ret:" + iInactivateConn);
            }
        }
        nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "redirect relay conn cnt: " + aq6Var.f395020n.f395451d);
        bc5 bc5Var = aq6Var.f395020n;
        if (bc5Var.f395451d > 0) {
            try {
                byteArray = bc5Var.toByteArray();
            } catch (Exception unused3) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipSyncHandle", "conn info to byte array fail..", null);
            }
            int iAddNewRelayConns2 = j3Var.f166638a.f166478x.AddNewRelayConns(byteArray, byteArray.length, 1, this.f166488e);
            if (iAddNewRelayConns2 != 0) {
                nd4.d0.b("MicroMsg.Voip.VoipSyncHandle", "redirect relay conns fail ret:" + iAddNewRelayConns2);
            }
        }
        nd4.d0.c("MicroMsg.Voip.VoipSyncHandle", "__onGotNewConnData end");
    }
}
