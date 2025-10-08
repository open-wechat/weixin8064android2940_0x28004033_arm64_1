package oh3;

import android.util.SparseArray;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.pluginsdk.model.app.x3;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigAppMsgDeleteInfoAfterCgi;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import org.xml.sax.SAXException;
import r53.i3;
import wq4.s95;
import wq4.zk0;

/* loaded from: classes7.dex */
public class t2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: f */
    public hs.d0 f319837f;

    /* renamed from: i */
    public final int f319840i;

    /* renamed from: d */
    public boolean f319835d = false;

    /* renamed from: e */
    public int f319836e = -1;

    /* renamed from: g */
    public final SparseArray f319838g = new SparseArray();

    /* renamed from: h */
    public final LinkedList f319839h = new LinkedList();

    public t2() {
        this.f319840i = 7;
        rg0.j1.n().f345592b.a(632, this);
        rg0.j1.n().f345592b.a(222, this);
        try {
            this.f319840i = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_recordmsg_send_waiting_time, 7);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RecordMsgSendService", e16, "RecordMsgSendService init error.", new Object[0]);
        }
    }

    public static void a(t2 t2Var, String str) {
        t2Var.getClass();
        ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ca(str, 19, null, null);
    }

    public final void b(mh3.b0 b0Var, boolean z16) {
        hs.d0 d0Var = this.f319837f;
        if (d0Var != null) {
            long j16 = b0Var.field_msgId;
            if (((x3) d0Var).f178900g == j16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "doSendContinue currentAppMsgScene same msgId %s", Long.valueOf(j16));
                return;
            }
        }
        i8 i8VarCh = sn0.g0.ch(b0Var.field_toUser, b0Var.field_msgId);
        Object[] objArr = new Object[6];
        objArr[0] = Boolean.valueOf(i8VarCh == null);
        objArr[1] = Long.valueOf(i8VarCh == null ? -1L : i8VarCh.getMsgId());
        objArr[2] = Long.valueOf(b0Var.field_msgId);
        objArr[3] = Integer.valueOf(b0Var.field_localId);
        objArr[4] = Boolean.valueOf(z16);
        objArr[5] = b0Var.field_toUser;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "[record] update msg content, msg null ? %B, msgId %d recordInfoId %d, recordInfo.localId:%d, afterCdnUpload %s, toUser:%s", objArr);
        if (i8VarCh != null) {
            long msgId = i8VarCh.getMsgId();
            long j17 = b0Var.field_msgId;
            if (msgId == j17) {
                i8VarCh.g1(g2.h(b0Var.field_title, b0Var.field_desc, b0Var.field_dataProto, b0Var.field_favFrom, j17, b0Var.field_toUser));
                i8VarCh.C1(1);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(b0Var.field_msgId, i8VarCh, true);
            }
        }
        rn0.t tVarX0 = ((com.tencent.mm.pluginsdk.model.app.g0) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).da()).x0(b0Var.field_toUser, b0Var.field_msgId);
        if (tVarX0 != null) {
            tVarX0.field_xml = i8VarCh.j();
            ((com.tencent.mm.pluginsdk.model.app.g0) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).da()).S0(tVarX0, new String[]{"msgId"});
        }
        if (nt0.b2.M(b0Var.field_toUser) || qy1.d.g().c(new RepairerConfigAppMsgDeleteInfoAfterCgi()) == 0) {
            ((c2) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma()).x0(b0Var.field_localId);
        }
        this.f319838g.remove(b0Var.field_localId);
        if (i8VarCh != null && i8VarCh.getCreateTime() + (this.f319840i * 24 * 3600 * 1000) < kc.c()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "doSendContinue, out of wait time, " + i8VarCh.getCreateTime(), null);
            i8VarCh.C1(5);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(b0Var.field_msgId, i8VarCh, true);
            return;
        }
        if (g2.I(b0Var.field_toUser, b0Var.field_msgId, true, "")) {
            return;
        }
        mh3.v vVar = (mh3.v) bv4.n0.c(mh3.v.class);
        String str = b0Var.field_toUser;
        long j18 = b0Var.field_msgId;
        ((x1) vVar).getClass();
        this.f319837f = l5.ma().b(str, j18);
    }

    public final void c(String str, long j16, int i16, String str2) {
        i8 i8VarCh = sn0.g0.ch(str, j16);
        if (i8VarCh != null && i8VarCh.getMsgId() == j16) {
            i8VarCh.g1(str2);
            i8VarCh.C1(1);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(j16, i8VarCh, true);
        }
        rn0.t tVarX0 = ((com.tencent.mm.pluginsdk.model.app.g0) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).da()).x0(str, j16);
        if (tVarX0 != null) {
            tVarX0.field_xml = i8VarCh.j();
            ((com.tencent.mm.pluginsdk.model.app.g0) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).da()).S0(tVarX0, new String[]{"msgId"});
        }
        this.f319838g.remove(i16);
        ((x1) ((mh3.v) bv4.n0.c(mh3.v.class))).getClass();
        l5.ma().b(str, j16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "batch tran cdn ok, talker[%s], msgId[%d], recordLocalId[%d], begin send appmsg", str, Long.valueOf(j16), Integer.valueOf(i16));
    }

    public final boolean d(mh3.y yVar, List list, int i16) throws SAXException, IOException {
        boolean z16;
        Iterator it = list.iterator();
        loop0: while (true) {
            z16 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                zk0 zk0Var = (zk0) it.next();
                if (zk0Var.I == 17) {
                    s95 s95VarA = g2.A(zk0Var.Q1);
                    if (s95VarA == null) {
                        break;
                    }
                    boolean zD = d(yVar, s95VarA.f409735f, i16 + 1);
                    if (zD) {
                        zk0Var.E0(g2.i(s95VarA, zk0Var.Q1));
                    }
                    z16 = zD;
                } else if (yVar.field_dataId.equals(g2.w(zk0Var.T, i16))) {
                    zk0Var.d0(yVar.field_cdnKey);
                    zk0Var.e0(yVar.field_cdnUrl);
                    boolean z17 = x8.f182599a;
                    z16 = true;
                    if (!(i16 == 1) && !x8.K0(zk0Var.T)) {
                        zk0Var.h0(g2.p(zk0Var.toString(), zk0Var.I));
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "replaceOtherCdnInfoEmbeddedRecord() msgData == null", null);
        }
        return z16;
    }

    public final boolean e(mh3.y yVar, List list, int i16) throws SAXException, IOException {
        boolean z16;
        Iterator it = list.iterator();
        loop0: while (true) {
            z16 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                zk0 zk0Var = (zk0) it.next();
                if (zk0Var.I == 17) {
                    s95 s95VarA = g2.A(zk0Var.Q1);
                    if (s95VarA == null) {
                        break;
                    }
                    boolean zE = e(yVar, s95VarA.f409735f, i16 + 1);
                    if (zE) {
                        zk0Var.E0(g2.i(s95VarA, zk0Var.Q1));
                    }
                    z16 = zE;
                } else if (yVar.field_dataId.equals(g2.w(g2.F(zk0Var.T), i16))) {
                    zk0Var.f0(yVar.field_cdnKey);
                    zk0Var.g0(yVar.field_cdnUrl);
                    boolean z17 = x8.f182599a;
                    z16 = true;
                    if (!(i16 == 1) && !x8.K0(zk0Var.T)) {
                        zk0Var.h0(g2.p(zk0Var.toString(), zk0Var.I));
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "replaceThumbCdnInfomEbeddedRecord() msgData == null", null);
        }
        return z16;
    }

    public void f(mh3.b0 b0Var, boolean z16) {
        j2 j2Var = new j2(this, b0Var, z16);
        ug0.f fVar = ug0.g.f372751e;
        if (b0Var == null) {
            lh3.i iVar = (lh3.i) bv4.n0.c(lh3.i.class);
            kotlin.jvm.internal.o.d(iVar);
            ((h1) fVar.a(iVar, h1.class)).L3();
            rg0.j1.e().j(j2Var);
            return;
        }
        if (b0Var.field_type != 1) {
            rg0.j1.e().j(j2Var);
            return;
        }
        lh3.i iVar2 = (lh3.i) bv4.n0.c(lh3.i.class);
        kotlin.jvm.internal.o.d(iVar2);
        ((h1) fVar.a(iVar2, h1.class)).L3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x007f  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r16, int r17, java.lang.String r18, com.tencent.mm.modelbase.n1 r19) {
        /*
            Method dump skipped, instructions count: 687
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.t2.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
