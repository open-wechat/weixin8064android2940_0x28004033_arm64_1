package wk4;

import android.os.Looper;
import aw0.b3;
import aw0.t2;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.u8;
import com.tencent.mm.storage.v8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.TPOptionalID;
import gb0.g1;
import gb0.i1;
import hb0.v0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import nt0.n8;
import rg0.j1;

/* loaded from: classes7.dex */
public class g0 implements hb0.s0, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public u8 f393189d;

    /* renamed from: e */
    public final HashMap f393190e = new HashMap();

    public g0() {
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: wk4.g0$$b
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                g0 g0Var = this.f393193d;
                g0Var.getClass();
                g0Var.f393189d = new u8();
                StringBuilder sb6 = new StringBuilder();
                j1.i();
                sb6.append(j1.u().h());
                sb6.append("syncmsgid.ini");
                byte[] bArrO = w6.O(sb6.toString(), 0, -1);
                if (x8.M0(bArrO)) {
                    return;
                }
                try {
                    g0Var.f393189d.parseFrom(bArrO);
                } catch (Exception unused) {
                    m2.s("MicroMsg.MultiTerminalSyncMgr", "task parse Error", null);
                }
            }
        }, "MultiTerminalSyncMgr");
        ((g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().b(this, Looper.getMainLooper());
        j1.d().a(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
    }

    public void a(final long j16, final String str) {
        if (!((Boolean) n8.b().q().m(y2.USERINFO_WEIXIN_MUL_TERMINAL_AUTOSYNC_BOOLEAN, Boolean.TRUE)).booleanValue()) {
            m2.j("MicroMsg.MultiTerminalSyncMgr", "autoSyncState close", null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: wk4.g0$$c
            @Override // java.lang.Runnable
            public final void run() {
                g0 g0Var = this.f393194d;
                g0Var.getClass();
                v8 v8Var = new v8();
                v8Var.f183843d = j16;
                v8Var.f183845f = x8.i1();
                v8Var.f183846g = str;
                g0Var.f393189d.f183822d.add(v8Var);
                g0Var.c();
                g0Var.b();
            }
        }, "MultiTerminalSyncMgr");
    }

    public void b() {
        ((rd5.t0) rd5.t0.f344539d).k(new Runnable() { // from class: wk4.g0$$d
            @Override // java.lang.Runnable
            public final void run() {
                char c16;
                g0 g0Var = this.f393197d;
                for (int i16 = 0; i16 < g0Var.f393189d.f183822d.size(); i16++) {
                    v8 v8Var = (v8) g0Var.f393189d.f183822d.get(i16);
                    if (x8.H1(v8Var.f183845f) > 259200) {
                        g0Var.f393189d.f183822d.remove(v8Var);
                        g0Var.c();
                        g0Var.b();
                        return;
                    }
                    long j16 = v8Var.f183844e;
                    if (j16 == 0 || x8.H1(j16) >= 900) {
                        i8 i8VarVe = sn0.g0.Ve(v8Var.f183846g, v8Var.f183843d, true);
                        if (i8VarVe.P0() == 0 || i8VarVe.C2()) {
                            m2.j("MicroMsg.MultiTerminalSyncMgr", "msg not exit or cleaned, msgLocalId:%d, talker:%s", Long.valueOf(v8Var.f183843d), v8Var.f183846g);
                            g0Var.f393189d.f183822d.remove(v8Var);
                            g0Var.c();
                            g0Var.b();
                            return;
                        }
                        m2.j("MicroMsg.MultiTerminalSyncMgr", "statusNotify sendCommand DownloadFile user:%s, msgSvrId:%d, msgLocalId:%d, path:%s", i8VarVe.V0(), Long.valueOf(i8VarVe.P0()), Long.valueOf(i8VarVe.getMsgId()), i8VarVe.I0());
                        if (i8VarVe.L2()) {
                            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                            com.tencent.mm.modelimage.e0 e0VarN2 = c2.ya().N2(i8VarVe.V0(), i8VarVe.P0());
                            Map mapC = da.c(i8VarVe.j(), "msg", null);
                            int iO = mapC != null ? x8.O((String) mapC.get(".msg.img.$length"), 0) : 0;
                            if (e0VarN2.f66876a > 0 && !e0VarN2.k() && iO != 0 && iO <= 26214400) {
                                if (iO <= 1048576 || w4.y(a3.f181960a)) {
                                    ((rd5.t0) rd5.t0.f344539d).B(new i0(g0Var, i8VarVe, iO, e0VarN2));
                                    c16 = 2;
                                } else {
                                    m2.j("MicroMsg.MultiTerminalSyncMgr", "autoDownload image too big, totalLen:%d", Integer.valueOf(iO));
                                    c16 = 3;
                                }
                            }
                            c16 = 1;
                        } else if (i8VarVe.getType() == 43 || i8VarVe.getType() == 44 || i8VarVe.getType() == 62) {
                            v0 v0Var = (v0) bv4.n0.c(v0.class);
                            String strI0 = i8VarVe.I0();
                            ((i1) v0Var).getClass();
                            t2 t2VarG = b3.g(strI0);
                            if (t2VarG == null) {
                                m2.e("MicroMsg.MultiTerminalSyncMgr", "autoDownload failed cause video info not found! The path is " + i8VarVe.I0(), null);
                            } else {
                                int i17 = t2VarG.f9969f;
                                if (t2VarG.f9972i != 199 && i17 != 0 && i17 <= 26214400) {
                                    if (i17 <= 1048576 || w4.y(a3.f181960a)) {
                                        ((rd5.t0) rd5.t0.f344539d).B(new j0(g0Var, i8VarVe, i17));
                                        c16 = 2;
                                    } else {
                                        m2.j("MicroMsg.MultiTerminalSyncMgr", "autoDownload video too big, totalLen:%d", Integer.valueOf(i17));
                                        c16 = 3;
                                    }
                                }
                            }
                            c16 = 1;
                        } else {
                            if (i8VarVe.n2()) {
                                rn0.q qVarU = rn0.q.u(i8VarVe.j());
                                if (qVarU == null || qVarU.f347435i != 6) {
                                    Object[] objArr = new Object[1];
                                    objArr[0] = Integer.valueOf(qVarU == null ? 0 : qVarU.f347435i);
                                    m2.j("MicroMsg.MultiTerminalSyncMgr", "appMsg not support, subType:%d", objArr);
                                } else {
                                    long j17 = qVarU.f347447l;
                                    if (j17 <= 26214400) {
                                        if (j17 <= 1048576 || w4.y(a3.f181960a)) {
                                            com.tencent.mm.pluginsdk.model.app.d dVarI = com.tencent.mm.pluginsdk.model.app.t0.i(i8VarVe);
                                            if (dVarI == null) {
                                                m2.j("MicroMsg.MultiTerminalSyncMgr", "attachInfo is null", null);
                                            } else if (!dVarI.y0() && j17 != 0) {
                                                m2.j("MicroMsg.MultiTerminalSyncMgr", "autoDownload attach, totalLen:%d", Long.valueOf(j17));
                                                com.tencent.mm.pluginsdk.model.app.t0.d(i8VarVe, null);
                                                c16 = 2;
                                            }
                                        } else {
                                            m2.j("MicroMsg.MultiTerminalSyncMgr", "autoDownload attach too big, totalLen:%d", Long.valueOf(j17));
                                            c16 = 3;
                                        }
                                    }
                                }
                            } else {
                                m2.j("MicroMsg.MultiTerminalSyncMgr", "msgType not support:%d", Integer.valueOf(i8VarVe.getType()));
                            }
                            c16 = 1;
                        }
                        if (c16 == 1) {
                            g0Var.f393189d.f183822d.remove(v8Var);
                            g0Var.c();
                        } else {
                            v8Var.f183844e = x8.i1();
                            g0Var.c();
                        }
                        g0Var.b();
                        return;
                    }
                }
            }
        }, 500L, "MultiTerminalSyncMgr");
    }

    public final void c() {
        try {
            byte[] byteArray = this.f393189d.toByteArray();
            StringBuilder sb6 = new StringBuilder();
            j1.i();
            sb6.append(j1.u().h());
            sb6.append("syncmsgid.ini");
            w6.T(sb6.toString(), byteArray, 0, byteArray.length);
        } catch (IOException unused) {
            m2.s("MicroMsg.MultiTerminalSyncMgr", "task to file Error", null);
        }
    }

    @Override // hb0.s0
    public void l(hb0.p0 p0Var) {
        HashMap map = this.f393190e;
        i8 i8Var = (i8) map.get(p0Var.f260401a);
        if (i8Var == null) {
            return;
        }
        v0 v0Var = (v0) bv4.n0.c(v0.class);
        String strI0 = i8Var.I0();
        ((i1) v0Var).getClass();
        t2 t2VarG = b3.g(strI0);
        if (t2VarG == null) {
            return;
        }
        if (!i8Var.C2() && t2VarG.f9972i != 199) {
            if (i8Var.S0() == 198) {
                map.remove(i8Var.I0());
            }
        } else {
            m2.j("MicroMsg.MultiTerminalSyncMgr", "download video end: %d, status:%d", Long.valueOf(i8Var.getMsgId()), Integer.valueOf(t2VarG.f9972i));
            long msgId = i8Var.getMsgId();
            ((rd5.t0) rd5.t0.f344539d).h(new g0$$a(this, msgId), "MultiTerminalSyncMgr");
            map.remove(i8Var.I0());
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0 && (n1Var instanceof oh3.l0)) {
            long j16 = ((oh3.l0) n1Var).f319741m;
            ((rd5.t0) rd5.t0.f344539d).h(new g0$$a(this, j16), "MultiTerminalSyncMgr");
            m2.j("MicroMsg.MultiTerminalSyncMgr", "download attach end: %d", Long.valueOf(j16));
        }
    }
}
