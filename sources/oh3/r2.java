package oh3;

import com.tencent.mm.repairer.config.msgsend.RepairerConfigAppMsgDeleteInfoAfterCgi;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gl.d4;
import java.io.IOException;
import java.util.Iterator;
import org.xml.sax.SAXException;
import wq4.s95;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class r2 implements Runnable {

    /* renamed from: d */
    public final mh3.b0 f319808d;

    /* renamed from: e */
    public final boolean f319809e;

    /* renamed from: f */
    public final /* synthetic */ t2 f319810f;

    public r2(t2 t2Var, mh3.b0 b0Var, boolean z16) {
        this.f319810f = t2Var;
        this.f319808d = b0Var;
        this.f319809e = z16;
    }

    public final byte a(zk0 zk0Var, int i16, boolean z16) throws SAXException, IOException {
        boolean z17;
        Class cls;
        boolean z18;
        String str;
        boolean z19;
        String str2;
        boolean z26;
        boolean z27;
        boolean z28;
        int i17 = zk0Var.I;
        byte b16 = 0;
        if (z16 && i17 == 17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "NormalDataCopyRunnable run() inner record", null);
            s95 s95VarA = g2.A(zk0Var.Q1);
            if (s95VarA == null) {
                return (byte) 0;
            }
            Iterator it = s95VarA.f409735f.iterator();
            while (it.hasNext()) {
                byte bA = a((zk0) it.next(), i16 + 1, z16);
                Long.toBinaryString(bA);
                b16 = (byte) (bA | b16);
                Long.toBinaryString(b16);
            }
            return b16;
        }
        boolean zK0 = x8.K0(zk0Var.f416107s);
        t2 t2Var = this.f319810f;
        mh3.b0 b0Var = this.f319808d;
        if (zK0 && x8.K0(zk0Var.X1)) {
            z17 = false;
            str2 = "NormalDataCopyRunnable cdnInfo.field_status:%s";
            cls = mh3.q.class;
            str = "[record] insert localId[%d] result[%B], recordLocalId:%d, dataId:%s, mediaId:%s";
            z26 = false;
        } else {
            String strT = g2.t(zk0Var, b0Var.field_oriMsgTalker, b0Var.field_oriMsgId, i16);
            String strT2 = g2.t(zk0Var, b0Var.field_toUser, b0Var.field_msgId, i16);
            boolean z29 = w6.d(strT, strT2, true) > 0;
            t2.a(t2Var, strT2);
            if (z29) {
                if (x8.K0(zk0Var.M)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "not find full md5, try to calculate", null);
                    zk0Var.t0(w6.q(strT2));
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (x8.K0(zk0Var.P)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "not find head 256 md5, try to calculate", null);
                    zk0Var.v0(rj.k.f(strT2, 0, 256));
                    z17 = true;
                }
            } else {
                z17 = false;
            }
            String strW = g2.w(zk0Var.T, i16);
            String strY = g2.y(strW, b0Var.field_toUser, b0Var.field_msgId, false);
            mh3.y yVarO0 = ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).O0(strY);
            if (yVarO0 == null) {
                mh3.y yVar = new mh3.y();
                yVar.field_cdnKey = zk0Var.f416111u;
                yVar.field_cdnUrl = zk0Var.f416107s;
                yVar.field_dataId = strW;
                yVar.field_mediaId = strY;
                cls = mh3.q.class;
                yVar.field_totalLen = (int) zk0Var.R;
                if (qy1.d.g().c(new RepairerConfigAppMsgDeleteInfoAfterCgi()) == 1) {
                    yVar.field_localId = zs4.b.f(yVar.field_mediaId);
                } else {
                    yVar.field_localId = yVar.field_mediaId.hashCode();
                }
                yVar.field_path = g2.t(zk0Var, b0Var.field_toUser, b0Var.field_msgId, i16);
                yVar.field_type = 2;
                yVar.field_fileType = g2.r(zk0Var.I, (int) zk0Var.R);
                yVar.field_recordLocalId = b0Var.field_localId;
                String str3 = b0Var.field_toUser;
                yVar.field_toUser = str3;
                yVar.field_isThumb = false;
                String strT3 = g2.t(zk0Var, str3, b0Var.field_msgId, i16);
                if (!x8.K0(zk0Var.X1) && !w6.k(strT3)) {
                    yVar.field_status = -1;
                    c(zk0Var, strT3, strY);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "[record] insert localId[%d] result[%B], recordLocalId:%d, dataId:%s, mediaId:%s", Integer.valueOf(yVar.field_localId), Boolean.valueOf(((t1) ((lh3.i) ((mh3.q) bv4.n0.c(cls))).Ia()).insert(yVar)), Integer.valueOf(yVar.field_recordLocalId), yVar.field_dataId, yVar.field_mediaId);
                str = "[record] insert localId[%d] result[%B], recordLocalId:%d, dataId:%s, mediaId:%s";
                str2 = "NormalDataCopyRunnable cdnInfo.field_status:%s";
                z26 = true;
            } else {
                cls = mh3.q.class;
                if (yVarO0.field_status == -1) {
                    z18 = z17;
                    str = "[record] insert localId[%d] result[%B], recordLocalId:%d, dataId:%s, mediaId:%s";
                    c(zk0Var, g2.t(zk0Var, b0Var.field_toUser, b0Var.field_msgId, i16), strY);
                    z19 = true;
                } else {
                    z18 = z17;
                    str = "[record] insert localId[%d] result[%B], recordLocalId:%d, dataId:%s, mediaId:%s";
                    z19 = false;
                }
                int i18 = yVarO0.field_status;
                if (i18 == 0) {
                    z19 = true;
                }
                str2 = "NormalDataCopyRunnable cdnInfo.field_status:%s";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", str2, Integer.valueOf(i18));
                z26 = z19;
                z17 = z18;
            }
        }
        if (x8.K0(zk0Var.f416085h) && x8.K0(zk0Var.U1)) {
            z27 = z17;
            z28 = z26;
        } else {
            String strH = g2.H(zk0Var, b0Var.field_oriMsgTalker, b0Var.field_oriMsgId, i16);
            z27 = z17;
            boolean z36 = z26;
            String strH2 = g2.H(zk0Var, b0Var.field_toUser, b0Var.field_msgId, i16);
            w6.d(strH, strH2, true);
            t2.a(t2Var, strH2);
            String strW2 = g2.w(g2.F(zk0Var.T), i16);
            String strY2 = g2.y(strW2, b0Var.field_toUser, b0Var.field_msgId, false);
            mh3.y yVarO02 = ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(cls))).Ia()).O0(strY2);
            String strH3 = g2.H(zk0Var, b0Var.field_toUser, b0Var.field_msgId, i16);
            if (yVarO02 == null) {
                mh3.y yVar2 = new mh3.y();
                yVar2.field_cdnKey = zk0Var.f416093m;
                yVar2.field_cdnUrl = zk0Var.f416085h;
                yVar2.field_dataId = strW2;
                yVar2.field_mediaId = strY2;
                yVar2.field_totalLen = (int) zk0Var.f416118x0;
                if (qy1.d.g().c(new RepairerConfigAppMsgDeleteInfoAfterCgi()) == 1) {
                    yVar2.field_localId = zs4.b.f(yVar2.field_mediaId);
                } else {
                    yVar2.field_localId = yVar2.field_mediaId.hashCode();
                }
                yVar2.field_path = g2.H(zk0Var, b0Var.field_toUser, b0Var.field_msgId, i16);
                yVar2.field_type = 2;
                yVar2.field_fileType = 1;
                yVar2.field_recordLocalId = b0Var.field_localId;
                yVar2.field_toUser = b0Var.field_toUser;
                yVar2.field_isThumb = true;
                if (!x8.K0(zk0Var.U1) && !w6.k(strH3)) {
                    yVar2.field_status = -1;
                    b(zk0Var, strH3, strY2);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", str, Integer.valueOf(yVar2.field_localId), Boolean.valueOf(((t1) ((lh3.i) ((mh3.q) bv4.n0.c(cls))).Ia()).insert(yVar2)), Integer.valueOf(yVar2.field_recordLocalId), yVar2.field_dataId, yVar2.field_mediaId);
                z28 = true;
            } else {
                if (yVarO02.field_status == -1) {
                    b(zk0Var, g2.H(zk0Var, b0Var.field_toUser, b0Var.field_msgId, i16), strY2);
                    z28 = true;
                } else {
                    z28 = z36;
                }
                int i19 = yVarO02.field_status;
                if (i19 == 0) {
                    z28 = true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", str2, Integer.valueOf(i19));
            }
        }
        byte b17 = z27 ? (byte) 1 : (byte) 0;
        return z28 ? (byte) (b17 | 2) : b17;
    }

    public final void b(zk0 zk0Var, String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "[record] downloadTpThumbUrl id:%s, mediaId:%s, thumbPath:%s", zk0Var.T, str2, str);
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_RecordMsgSendService_2";
        lVar.field_fileType = 19;
        lVar.field_authKey = zk0Var.W1;
        lVar.field_aesKey = zk0Var.Y1;
        lVar.f214975z = zk0Var.U1;
        lVar.field_fullpath = str;
        if (str2 != null) {
            str2 = str2.concat("_tp");
        }
        lVar.field_mediaId = str2;
        lVar.f214949f = new q2(this, zk0Var, str);
        if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(lVar)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordMsgSendService", "recv openim record, add task failed", null);
    }

    public final void c(zk0 zk0Var, String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "[record] downloadTpUrl id:%s, mediaId:%s, path:%s", zk0Var.T, str2, str);
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_RecordMsgSendService_1";
        lVar.field_fileType = 19;
        lVar.field_authKey = zk0Var.W1;
        lVar.field_aesKey = zk0Var.V1;
        lVar.f214975z = zk0Var.X1;
        lVar.field_fullpath = str;
        if (str2 != null) {
            str2 = str2.concat("_tp");
        }
        lVar.field_mediaId = str2;
        lVar.f214949f = new p2(this, zk0Var, str);
        if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(lVar)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordMsgSendService", "recv openim record, add task failed", null);
    }

    @Override // java.lang.Runnable
    public void run() throws SAXException, IOException {
        boolean z16;
        mh3.b0 b0Var = this.f319808d;
        tl0 tl0Var = b0Var.field_dataProto;
        t2 t2Var = this.f319810f;
        if (tl0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgSendService", "NormalDataCopyRunnable info.field_dataProto null", null);
            t2Var.f319835d = false;
            return;
        }
        Iterator it = tl0Var.f410838f.iterator();
        boolean z17 = false;
        boolean z18 = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            z16 = this.f319809e;
            if (!zHasNext) {
                break;
            }
            byte bA = a((zk0) it.next(), 1, z16);
            Long.toBinaryString(bA);
            if ((bA & 1) == 1) {
                z17 = true;
            }
            if ((bA & 2) == 2) {
                z18 = true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "NormalDataCopyRunnable startEmbedded:%s infochanged:%s, needRun:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18));
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "update record info, something changed, localid %d msgid %d, type %d", Integer.valueOf(b0Var.field_localId), Long.valueOf(b0Var.field_msgId), Integer.valueOf(b0Var.field_type));
            ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma().update(b0Var, d4.COL_LOCALID);
        }
        if (!z18) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "NormalDataCopyRunnable doSendContinue", null);
            t2Var.b(b0Var, false);
            t2Var.f319835d = false;
            t2Var.f(null, false);
        }
        ((k1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Fa()).b();
    }
}
