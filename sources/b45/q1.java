package b45;

import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.List;

/* loaded from: classes7.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12270d;

    public q1(MsgRetransmitUI msgRetransmitUI) {
        this.f12270d = msgRetransmitUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        char c16;
        int i16 = MsgRetransmitUI.B1;
        StringBuilder sb6 = new StringBuilder("recreateOriginCompressVideo, msgType = ");
        MsgRetransmitUI msgRetransmitUI = this.f12270d;
        sb6.append(msgRetransmitUI.f197580f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", sb6.toString(), null);
        int i17 = msgRetransmitUI.f197580f;
        long j17 = 0;
        int i18 = 0;
        i18 = 0;
        i18 = 0;
        i18 = 0;
        i18 = 0;
        i18 = 0;
        i18 = 0;
        i18 = 0;
        boolean z16 = false;
        char c17 = '\u521b';
        if (i17 == 1) {
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            String str = msgRetransmitUI.f197582h;
            ((gb0.i1) v0Var).getClass();
            aw0.t2 t2VarG = aw0.b3.g(str);
            if (t2VarG == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", "recreateOriginCompressVideo TYPE_VIDEO info == null, fileName = " + msgRetransmitUI.f197582h, null);
            } else if (t2VarG.S != null) {
                i8 i8VarCh = sn0.g0.ch(t2VarG.h(), t2VarG.f9977n);
                String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarCh, v55.w.f378990r, msgRetransmitUI.f197582h, false);
                String strCb2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarCh, v55.w.f378991s, msgRetransmitUI.f197582h, false);
                String str2 = t2VarG.S;
                ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
                aw0.t2 t2VarG2 = aw0.b3.g(str2);
                if (com.tencent.mm.vfs.w6.l(strCb2) == 0 && com.tencent.mm.vfs.w6.l(strCb) > 0 && t2VarG2 != null && t2VarG2.i()) {
                    ql3.f fVar = ql3.f.INSTANCE;
                    fVar.c(21019, 0, Long.valueOf(com.tencent.mm.vfs.w6.l(strCb)), 66666, "single", "" + msgRetransmitUI.f197580f);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    msgRetransmitUI.a7(strCb, strCb2);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    fVar.c(21019, 1, Long.valueOf(com.tencent.mm.vfs.w6.l(strCb)), 66667, "single", "" + msgRetransmitUI.f197580f, Long.valueOf(jCurrentTimeMillis2));
                    i18 = 1;
                }
            }
        } else if (i17 == 12 || i17 == 13) {
            ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
            aw0.m2.ya();
            List<i8> list = com.tencent.mm.ui.chatting.t3.f190173a.f190124a;
            if (list != null) {
                int i19 = 0;
                for (i8 i8Var : list) {
                    if (i8Var.isVideo()) {
                        hb0.v0 v0Var2 = (hb0.v0) bv4.n0.c(hb0.v0.class);
                        String strI0 = i8Var.I0();
                        ((gb0.i1) v0Var2).getClass();
                        aw0.t2 t2VarG3 = aw0.b3.g(strI0);
                        if (t2VarG3 == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", "recreateOriginCompressVideo TYPE_MULTI info == null, fileName = " + i8Var.I0(), null);
                        } else if (t2VarG3.S == null) {
                            continue;
                        } else {
                            if (msgRetransmitUI.isDestroyed()) {
                                break;
                            }
                            hb0.v0 v0Var3 = (hb0.v0) bv4.n0.c(hb0.v0.class);
                            String str3 = t2VarG3.S;
                            ((gb0.i1) v0Var3).getClass();
                            aw0.t2 t2VarG4 = aw0.b3.g(str3);
                            String strCb3 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378990r, t2VarG3.d(), z16);
                            String strCb4 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378991s, t2VarG3.d(), z16);
                            j16 = 0;
                            if (com.tencent.mm.vfs.w6.l(strCb4) != 0 || com.tencent.mm.vfs.w6.l(strCb3) <= 0 || t2VarG4 == null || !t2VarG4.i()) {
                                c16 = '\u521b';
                            } else {
                                ql3.f fVar2 = ql3.f.INSTANCE;
                                fVar2.c(21019, Integer.valueOf(z16 ? 1 : 0), Long.valueOf(com.tencent.mm.vfs.w6.l(strCb3)), 66666, "multi", "" + msgRetransmitUI.f197580f);
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                msgRetransmitUI.a7(strCb3, strCb4);
                                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                c16 = '\u521b';
                                fVar2.c(21019, 1, Long.valueOf(com.tencent.mm.vfs.w6.l(strCb3)), 66667, "multi", "" + msgRetransmitUI.f197580f, Long.valueOf(jCurrentTimeMillis4));
                                i19++;
                            }
                        }
                    } else {
                        j16 = j17;
                        c16 = c17;
                    }
                    c17 = c16;
                    j17 = j16;
                    z16 = false;
                }
                i18 = i19;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", "recreateOriginCompressVideo done, count = " + i18, null);
        msgRetransmitUI.f197609y0.countDown();
    }
}
