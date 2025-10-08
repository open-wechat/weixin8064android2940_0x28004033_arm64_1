package com.tencent.mm.plugin.voip.model;

import android.os.Looper;
import android.os.Message;
import android.telephony.TelephonyManager;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import wq4.gp6;
import wq4.hp6;
import wq4.hq6;
import wq4.nh5;
import wq4.sq6;

/* loaded from: classes13.dex */
public class v0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f166761a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(g1 g1Var, Looper looper) {
        super(looper);
        this.f166761a = g1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        String strE;
        if (message == null || message.what != 59998) {
            return;
        }
        int i16 = message.arg1;
        g1 g1Var = this.f166761a;
        if (i16 == 1) {
            if (g1Var.f166478x.f166832q == 0) {
                nd4.d0.b("MicroMsg.Voip.VoipContext", "JNI_DOSYNC without roomid , igored!");
                return;
            }
            nd4.d0.c("MicroMsg.Voip.VoipContext", "need dosync for cmd from channel...");
            byte[] bArr = (byte[]) message.obj;
            j3 j3Var = g1Var.B;
            int i17 = message.arg2;
            j3Var.getClass();
            hq6 hq6Var = new hq6();
            hq6Var.f400975d = 1;
            nh5 nh5Var = new nh5();
            nh5Var.d(bArr);
            hq6Var.f400976e = nh5Var;
            nh5 nh5Var2 = new nh5();
            try {
                nh5Var2.d(hq6Var.toByteArray());
                gp6 gp6Var = new gp6();
                gp6Var.f400141d = i17;
                gp6Var.f400142e = nh5Var2;
                gp6Var.f400143f = nt0.w1.s();
                hp6 hp6Var = new hp6();
                hp6Var.f400954d = 1;
                hp6Var.f400955e.add(gp6Var);
                j3Var.a(hp6Var, true, 2);
                return;
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip.VoipSyncHandle", e16, "", new Object[0]);
                return;
            }
        }
        if (i16 == 4) {
            if (g1Var.f166478x.f166832q == 0) {
                nd4.d0.b("MicroMsg.Voip.VoipContext", "JNI_STARTDEVFAILED without roomid , igored!");
                return;
            }
            nd4.d0.c("MicroMsg.Voip.VoipContext", "need hangUP for startTalk failed. ");
            g1Var.f166478x.Q1.f166663a = 107;
            g1Var.v(1, -9004, "", -1);
            return;
        }
        if (i16 == 6) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "OnChannelConnected from JNI");
            v2protocal v2protocalVar = g1Var.f166478x;
            if (v2protocalVar.f166832q == 0) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "OnChannelConnected roomid null, ignored");
                return;
            }
            g1Var.f166459e = true;
            v2protocalVar.Q1.f166680q = 1;
            boolean z16 = g1Var.f166461g;
            if (!z16 && !g1Var.f166460f) {
                v2protocalVar.M0 = 1;
            }
            if (v2protocalVar.f166846u1 && z16 && !g1Var.f166462h) {
                g1Var.y(1);
            }
            g1Var.f166478x.setInactive();
            nd4.d0.c("MicroMsg.Voip.VoipContext", "Voip.Channel setInactive");
            g1Var.K();
            return;
        }
        if (i16 == 3) {
            g1Var.f166454a = 5;
            return;
        }
        if (i16 == 5) {
            if (message.arg2 == 14) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap((byte[]) message.obj);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                int i18 = byteBufferWrap.getInt();
                if (i18 != 0 && i18 != 1) {
                    if (i18 == 2) {
                        l1 l1Var = g1Var.f166478x.Q1;
                        l1Var.f166663a = 113;
                        l1Var.f166682s = 6;
                        g1Var.v(1, -9000, "", -1);
                        return;
                    }
                    return;
                }
                if (g1Var.f166478x.f166832q != 0) {
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "close room req from teg reason " + i18);
                    g1Var.f166478x.Q1.f166663a = 114;
                    g1Var.v(6, 0, "", -1);
                    return;
                }
                return;
            }
            nd4.d0.c("MicroMsg.Voip.VoipContext", "need hangUP for disconnect from channel..envent = " + message.arg2);
            if (g1Var.f166454a >= 5) {
                g1Var.f166478x.Q1.f166663a = 108;
            } else {
                g1Var.f166478x.Q1.f166663a = 106;
            }
            int i19 = message.arg2;
            if (i19 == 5) {
                g1Var.f166478x.Q1.f166682s = 1;
                nd4.d0.c("MicroMsg.Voip.VoipContext", "channel broken...");
            } else if (i19 == 8) {
                if (g1Var.f166464j) {
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "channel connect fail while pre-connect");
                    g1Var.f166463i = true;
                    return;
                } else {
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "channel connect fail...");
                    g1Var.f166459e = false;
                    g1Var.f166478x.Q1.f166682s = 5;
                }
            } else if (i19 == 2) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "channel closed...");
                l1 l1Var2 = g1Var.f166478x.Q1;
                l1Var2.f166663a = 113;
                l1Var2.f166682s = 6;
            }
            Object obj = message.obj;
            if (obj != null) {
                try {
                    if (((byte[]) obj)[0] == 1) {
                        g1Var.v(1, -9000, "", 3);
                        return;
                    }
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipContext", "parse msg obj failed cause %s", e17.getMessage());
                }
            }
            g1Var.v(1, -9000, "", -1);
            return;
        }
        if (i16 == 100) {
            nd4.d0.h((byte[]) message.obj, "MicroMsg.Voip.VoipContext", message.arg2);
            return;
        }
        if (i16 == 101) {
            nd4.d0.h((byte[]) message.obj, "MicroMsg.v2Core", message.arg2);
            return;
        }
        if (i16 == 7) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "NOTIFY_FROM_JNI_SPEEDTESTRESULT handle");
            byte[] bArr2 = (byte[]) message.obj;
            int i26 = message.arg2;
            String simOperatorName = null;
            try {
                strE = com.tencent.mm.sdk.platformtools.v0.f182545a.e(false);
            } catch (Exception unused) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "Get wifiName failed in voip speedTest!");
                strE = null;
            }
            try {
                simOperatorName = ((TelephonyManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("phone")).getSimOperatorName();
            } catch (Exception unused2) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "Get netName failed in voip speedTest!");
            }
            new ed4.w(g1Var.f166469o, g1Var.f166468n, g1Var.f166470p, simOperatorName, strE, 0.0d, 0.0d, g1Var.f166471q, i26, bArr2).O();
            return;
        }
        if (i16 == 8) {
            g1Var.w((byte[]) message.obj);
            return;
        }
        if (i16 == 9) {
            l1 l1Var3 = g1Var.f166478x.Q1;
            if (0 == l1Var3.E) {
                l1Var3.E = System.currentTimeMillis();
                nd4.d0.c("MicroMsg.VoipDailReport", "first pkt received timestamp:" + l1Var3.E);
            }
            nd4.d0.c("MicroMsg.Voip.VoipContext", "get first pkt for voip, enable data accept " + g1Var.f166478x.f166843t1);
            if (1 == g1Var.f166478x.f166843t1) {
                sq6 sq6Var = new sq6();
                sq6Var.f410113e = 1;
                g1Var.B.c(sq6Var, 2);
                return;
            }
            return;
        }
        if (i16 == 11) {
            g1Var.S = 2;
            return;
        }
        if (i16 == 12) {
            g1Var.S = 1;
            return;
        }
        if (i16 == 13) {
            v2protocal v2protocalVar2 = g1Var.f166478x;
            new ed4.s(v2protocalVar2.f166832q, v2protocalVar2.f166841t, v2protocalVar2.f166838s, 5, 0, null, null).O();
        } else if (i16 == 15) {
            g1Var.j(message.arg2, false);
        } else if (i16 == 16) {
            x3.h(new u0(this, message.arg2 == 0));
        }
    }
}
