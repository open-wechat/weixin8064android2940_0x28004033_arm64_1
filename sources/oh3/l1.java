package oh3;

import android.database.Cursor;
import gl.d4;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import org.xml.sax.SAXException;

/* loaded from: classes7.dex */
public class l1 implements mh3.x {
    @Override // mh3.x
    public void b1(int i16, mh3.y yVar) throws SAXException, IOException {
        boolean z16;
        mh3.b0 b0Var;
        t2 t2VarKa = ((lh3.i) bv4.n0.c(lh3.i.class)).Ka();
        t2VarKa.getClass();
        if (1 != i16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgSendService", "on cdn storage changed, but not care type %d", Integer.valueOf(i16));
            return;
        }
        if (yVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgSendService", "on cdn storage changed, but cdninfo is null", null);
            return;
        }
        if (2 != yVar.field_type) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgSendService", "on cdn storage changed, but cdninfo type is not upload , mediaid:%s, recordLocalId:%d, status:%d", yVar.field_mediaId, Integer.valueOf(yVar.field_recordLocalId), Integer.valueOf(yVar.field_status));
            return;
        }
        int i17 = yVar.field_status;
        if (i17 == 0 || 1 == i17 || -1 == i17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgSendService", "on cdn storage changed, but not care status", null);
            return;
        }
        mh3.u uVarIa = ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia();
        int i18 = yVar.field_recordLocalId;
        t1 t1Var = (t1) uVarIa;
        t1Var.getClass();
        LinkedList<mh3.y> linkedList = new LinkedList();
        Cursor cursorA = t1Var.f319833d.a("SELECT * FROM RecordCDNInfo WHERE recordLocalId = " + i18, null, 2);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                mh3.y yVar2 = new mh3.y();
                yVar2.convertFrom(cursorA);
                linkedList.add(yVar2);
            }
            cursorA.close();
        }
        linkedList.size();
        for (mh3.y yVar3 : linkedList) {
            int i19 = yVar3.field_status;
            if (i19 == 0 || 1 == i19 || -1 == i19) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgSendService", "on cdn storage changed, but %s not finish", yVar3.field_mediaId);
                z16 = false;
                break;
            }
        }
        z16 = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "on cdn storage changed cdnInfoList.size:%d,", Integer.valueOf(linkedList.size()));
        if (z16) {
            mh3.w wVarMa = ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma();
            int i26 = yVar.field_recordLocalId;
            c2 c2Var = (c2) wVarMa;
            c2Var.getClass();
            Cursor cursorA2 = c2Var.f319639d.a("SELECT * FROM RecordMessageInfo WHERE localId=" + i26 + "", null, 2);
            if (cursorA2 == null || !cursorA2.moveToFirst()) {
                b0Var = null;
            } else {
                b0Var = new mh3.b0();
                b0Var.convertFrom(cursorA2);
            }
            if (cursorA2 != null) {
                cursorA2.close();
            }
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(yVar.field_recordLocalId);
            objArr[1] = Boolean.valueOf(b0Var != null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "finish get record info, id %d result %B", objArr);
            if (b0Var != null) {
                LinkedList linkedList2 = b0Var.field_dataProto.f410838f;
                for (mh3.y yVar4 : linkedList) {
                    String str = yVar4.field_dataId;
                    if (yVar4.field_isThumb) {
                        t2VarKa.e(yVar4, linkedList2, 1);
                    } else {
                        t2VarKa.d(yVar4, linkedList2, 1);
                    }
                }
                t2VarKa.b(b0Var, true);
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).delete((mh3.y) it.next(), d4.COL_LOCALID);
            }
            t2VarKa.f319835d = false;
            t2VarKa.f(null, false);
        }
    }
}
