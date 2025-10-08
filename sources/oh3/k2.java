package oh3;

import com.tencent.mm.repairer.config.msgsend.RepairerConfigAppMsgDeleteInfoAfterCgi;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gl.d4;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class k2 implements Runnable {

    /* renamed from: d */
    public final mh3.b0 f319733d;

    /* renamed from: e */
    public final /* synthetic */ t2 f319734e;

    public k2(t2 t2Var, mh3.b0 b0Var) {
        this.f319734e = t2Var;
        this.f319733d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        boolean z16;
        boolean z17;
        tl0 tl0Var;
        LinkedList linkedList;
        Iterator it;
        String str;
        mh3.b0 b0Var = this.f319733d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "dojob ChatDataCopyRunnable, info id:%s", Long.valueOf(b0Var.field_msgId));
        t2 t2Var = this.f319734e;
        if (b0Var == null || (tl0Var = b0Var.field_dataProto) == null || (linkedList = tl0Var.f410838f) == null) {
            z16 = false;
            z17 = false;
        } else {
            z16 = false;
            z17 = false;
            for (Iterator it5 = linkedList.iterator(); it5.hasNext(); it5 = it) {
                zk0 zk0Var = (zk0) it5.next();
                if (!x8.K0(zk0Var.f416107s) || w6.k(zk0Var.V)) {
                    String strD1 = zk0Var.V;
                    it = it5;
                    String strT = g2.t(zk0Var, b0Var.field_toUser, b0Var.field_msgId, 1);
                    if (com.tencent.mm.sdk.platformtools.y1.g(strD1)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "isWXGF", null);
                        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                        strD1 = com.tencent.mm.modelimage.c2.ya().d1(strD1);
                    }
                    if (w6.l(strT) != w6.l(strD1)) {
                        boolean z18 = w6.d(strD1, strT, true) > 0;
                        t2.a(t2Var, strT);
                        if (z18) {
                            if (x8.K0(zk0Var.M)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "summerrecord not find full md5, try to calculate", null);
                                zk0Var.t0(w6.q(strT));
                                z16 = true;
                            }
                            if (x8.K0(zk0Var.P)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "summerrecord not find head 256 md5, try to calculate", null);
                                byte[] bArrO = w6.O(strT, 0, 256);
                                zk0Var.v0(bArrO == null ? null : rj.k.g(bArrO));
                                z16 = true;
                            }
                        }
                    }
                    if (w6.l(strT) != 0) {
                        zk0Var.u0(w6.l(strT));
                    }
                    str = "isWXGF";
                    String strY = g2.y(zk0Var.T, b0Var.field_toUser, b0Var.field_msgId, false);
                    mh3.y yVarO0 = ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).O0(strY);
                    if (yVarO0 == null) {
                        mh3.y yVar = new mh3.y();
                        yVar.field_cdnKey = zk0Var.f416111u;
                        yVar.field_cdnUrl = zk0Var.f416107s;
                        yVar.field_dataId = zk0Var.T;
                        yVar.field_mediaId = strY;
                        yVar.field_totalLen = (int) zk0Var.R;
                        if (qy1.d.g().c(new RepairerConfigAppMsgDeleteInfoAfterCgi()) == 1) {
                            yVar.field_localId = zs4.b.f(yVar.field_mediaId);
                        } else {
                            yVar.field_localId = yVar.field_mediaId.hashCode();
                        }
                        yVar.field_path = g2.t(zk0Var, b0Var.field_toUser, b0Var.field_msgId, 1);
                        yVar.field_type = 2;
                        yVar.field_fileType = g2.r(zk0Var.I, (int) zk0Var.R);
                        yVar.field_recordLocalId = b0Var.field_localId;
                        yVar.field_toUser = b0Var.field_toUser;
                        yVar.field_isThumb = false;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "summerrecord insert localId[%d] result[%B] fileType[%d], mediaId[%s]", Integer.valueOf(yVar.field_localId), Boolean.valueOf(((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).insert(yVar)), Integer.valueOf(yVar.field_fileType), strY);
                    } else {
                        int i16 = yVarO0.field_status;
                        if (i16 != 2 && i16 != 3 && i16 != 4 && i16 != -1) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "hasInsertCdn, cdnInfo status:%s", Integer.valueOf(i16));
                        }
                    }
                    z17 = true;
                } else {
                    it = it5;
                    str = "isWXGF";
                }
                if (!x8.K0(zk0Var.f416085h) || w6.k(zk0Var.W)) {
                    String strD12 = zk0Var.W;
                    String strH = g2.H(zk0Var, b0Var.field_toUser, b0Var.field_msgId, 1);
                    if (com.tencent.mm.sdk.platformtools.y1.g(strD12)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", str, null);
                        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                        strD12 = com.tencent.mm.modelimage.c2.ya().d1(strD12);
                    }
                    if (w6.l(strH) != w6.l(strD12)) {
                        boolean z19 = w6.d(strD12, strH, true) > 0;
                        t2.a(t2Var, strH);
                        zk0Var.O0(w6.l(strH));
                        if (z19) {
                            if (x8.K0(zk0Var.X)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "not find ThumbMd5 md5, try to calculate", null);
                                zk0Var.Q0(w6.q(strH));
                                z16 = true;
                            }
                            if (x8.K0(zk0Var.Z)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "not find Thumb Head 256 Md5, try to calculate", null);
                                zk0Var.P0(rj.k.f(strH, 0, 256));
                                z16 = true;
                            }
                        }
                    }
                    String strF = g2.F(zk0Var.T);
                    String strY2 = g2.y(strF, b0Var.field_toUser, b0Var.field_msgId, false);
                    mh3.y yVarO02 = ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).O0(strY2);
                    if (yVarO02 == null) {
                        mh3.y yVar2 = new mh3.y();
                        yVar2.field_cdnKey = zk0Var.f416093m;
                        yVar2.field_cdnUrl = zk0Var.f416085h;
                        yVar2.field_dataId = strF;
                        yVar2.field_mediaId = strY2;
                        yVar2.field_totalLen = (int) zk0Var.f416118x0;
                        if (qy1.d.g().c(new RepairerConfigAppMsgDeleteInfoAfterCgi()) == 1) {
                            yVar2.field_localId = zs4.b.f(yVar2.field_mediaId);
                        } else {
                            yVar2.field_localId = yVar2.field_mediaId.hashCode();
                        }
                        yVar2.field_path = g2.H(zk0Var, b0Var.field_toUser, b0Var.field_msgId, 1);
                        yVar2.field_type = 2;
                        yVar2.field_fileType = 1;
                        yVar2.field_recordLocalId = b0Var.field_localId;
                        yVar2.field_toUser = b0Var.field_toUser;
                        yVar2.field_isThumb = true;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "insert localId[%d] result[%B]", Integer.valueOf(yVar2.field_localId), Boolean.valueOf(((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).insert(yVar2)));
                    } else {
                        int i17 = yVarO02.field_status;
                        if (i17 != 2 && i17 != 3 && i17 != 4 && i17 != -1) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "hasInsertCdn, thumb cdnInfo status:%s", Integer.valueOf(i17));
                        }
                    }
                    z17 = true;
                }
            }
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "update record info, something changed, localid %d msgid %d, type %d", Integer.valueOf(b0Var.field_localId), Long.valueOf(b0Var.field_msgId), Integer.valueOf(b0Var.field_type));
            ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma().update(b0Var, d4.COL_LOCALID);
        }
        if (!z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "doSendContinue without cdn task", null);
            t2Var.b(b0Var, false);
            t2Var.f319835d = false;
            t2Var.f(null, false);
        }
        ((k1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Fa()).b();
    }
}
