package eu1;

import bv4.n0;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.storage.y2;
import ht4.e0;
import ht4.i0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import nt0.ac;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import vn.w0;
import wq4.af0;
import wq4.b4;
import xu4.a0;
import yy0.j1;

/* loaded from: classes10.dex */
public class a implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) throws SAXException, IOException {
        ArrayList arrayList;
        long jB;
        a0 a0Var;
        b4 b4Var = p0Var.f66635a;
        int i16 = b4Var.f395286g;
        if (i16 != 10002) {
            m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "not new xml type:%d ", Integer.valueOf(i16));
            return;
        }
        String strG = j1.g(b4Var.f395287h);
        if (x8.K0(strG)) {
            m2.s("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "msg content is null", null);
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null || mapC.size() <= 0) {
            return;
        }
        String str = (String) mapC.get(".sysmsg.$type");
        if (x8.K0(str)) {
            m2.s("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "empty type", null);
            return;
        }
        boolean zEqualsIgnoreCase = str.equalsIgnoreCase("EmojiBackup");
        vc5.h hVar = vc5.h.f380943a;
        if (zEqualsIgnoreCase) {
            int iD1 = x8.D1((String) mapC.get(".sysmsg.EmojiBackup.OpCode"), 0);
            if (hVar.a((String) mapC.get(".sysmsg.EmojiBackup.DeviceID"), w0.k(), "EmojiBackup", false)) {
                m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "same devices operate ignore.", null);
                return;
            }
            ArrayList arrayListA = c.a(strG);
            if (iD1 == 1) {
                if (arrayListA == null || arrayListA.size() <= 0) {
                    m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "xml syn list is null.", null);
                    return;
                } else {
                    m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "try to sync emoji from newxml. buckupList:%d", Integer.valueOf(arrayListA.size()));
                    b(0, arrayListA);
                    return;
                }
            }
            if (iD1 != 2) {
                if (iD1 == 3) {
                    m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "set batch emoji download time to 0. ", null);
                    new jq.t(0, null).a();
                    return;
                }
                return;
            }
            if (arrayListA == null || arrayListA.size() <= 0) {
                m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "xml syn list is null.", null);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            if (arrayListA.size() > 0) {
                Iterator it = arrayListA.iterator();
                while (it.hasNext()) {
                    af0 af0Var = (af0) it.next();
                    if (af0Var != null) {
                        arrayList2.add(af0Var.f394713d);
                    }
                }
            }
            ((b0) n0.c(b0.class)).getClass();
            r4.f().c().G1(arrayList2);
            rg0.j1.u().d().x(y2.USERINFO_EMOJI_BACKUP_OVERSIZE_BOOLEAN, Boolean.FALSE);
            return;
        }
        if (!str.equalsIgnoreCase("EmotionBackup")) {
            if (!str.equalsIgnoreCase("SelfieEmojiBackup")) {
                m2.e("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "not emoji message type :".concat(str), null);
                return;
            }
            if (hVar.a((String) mapC.get(".sysmsg.SelfieEmojiBackup.DeviceID"), w0.k(), "SelfieEmojiBackup", false)) {
                m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "same devices operate ignore.", null);
                return;
            }
            int iD12 = x8.D1((String) mapC.get(".sysmsg.SelfieEmojiBackup.OpCode"), 0);
            ArrayList arrayListA2 = c.a(strG);
            if (arrayListA2 == null || arrayListA2.size() <= 0) {
                m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "back up capture: empty list opCode %s", Integer.valueOf(iD12));
                return;
            }
            m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "back up capture: opCode %s, size %s", Integer.valueOf(iD12), Integer.valueOf(arrayListA2.size()));
            if (iD12 == 1) {
                m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "back up capture: add capture %s", Integer.valueOf(arrayListA2.size()));
                b(1, arrayListA2);
                return;
            }
            if (iD12 != 2) {
                if (iD12 == 3) {
                    m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "back up capture: move to top %s ", Integer.valueOf(arrayListA2.size()));
                    new jq.t(1, null).a();
                    return;
                }
                return;
            }
            m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "back up capture: delete capture %s", Integer.valueOf(arrayListA2.size()));
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = arrayListA2.iterator();
            while (it5.hasNext()) {
                af0 af0Var2 = (af0) it5.next();
                if (af0Var2 != null) {
                    arrayList3.add(af0Var2.f394713d);
                }
            }
            ((b0) n0.c(b0.class)).getClass();
            r4.f().c().v1(arrayList3);
            rg0.j1.u().d().x(y2.USERINFO_EMOJI_BACKUP_OVERSIZE_BOOLEAN, Boolean.FALSE);
            return;
        }
        int iO = x8.O((String) mapC.get(".sysmsg.EmotionBackup.OpCode"), 0);
        if (hVar.a((String) mapC.get(".sysmsg.EmotionBackup.DeviceID"), w0.k(), "EmotionBackup", false)) {
            m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "same devices operate ignore.", null);
            return;
        }
        if (!x8.K0(strG)) {
            try {
                Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new ByteArrayInputStream(strG.getBytes())));
                document.normalize();
                NodeList elementsByTagName = document.getDocumentElement().getElementsByTagName("ProductID");
                if (elementsByTagName != null && elementsByTagName.getLength() > 0) {
                    arrayList = new ArrayList();
                    int length = elementsByTagName.getLength();
                    for (int i17 = 0; i17 < length; i17++) {
                        arrayList.add(elementsByTagName.item(i17).getTextContent());
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.emoji.EmojiBackupXMLParser", "[parser] parseXML exception:%s", e16.toString());
            }
            if (arrayList != null || arrayList.size() <= 0) {
                m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "xml syn list is null.", null);
            }
            if (iO == 1) {
                m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "try to sync emoji from newxml. add buckupList:%d", Integer.valueOf(arrayList.size()));
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList.size();
                for (int i18 = 0; i18 < size; i18++) {
                    arrayList4.add(new fu1.a((String) arrayList.get(i18)));
                }
                ((b0) n0.c(b0.class)).da().f92245a.b(arrayList4);
                ((b0) n0.c(b0.class)).da().f92245a.f();
                return;
            }
            if (iO == 2) {
                m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "try to sync emoji from newxml. delete buckupList:%d", Integer.valueOf(arrayList.size()));
                ((b0) n0.c(b0.class)).getClass();
                uu4.d dVarB = r4.f().b();
                i0 i0Var = dVarB.f376117d;
                if (i0Var instanceof a0) {
                    a0Var = (a0) i0Var;
                    jB = a0Var.b(Thread.currentThread().getId());
                    m2.j("MicroMsg.emoji.EmojiGroupInfoStorage", "surround deleteByGroupIdList in a transaction, ticket = %d", Long.valueOf(jB));
                } else {
                    jB = -1;
                    a0Var = null;
                }
                if (arrayList.size() > 0) {
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        dVarB.S0((String) it6.next());
                    }
                }
                if (a0Var != null) {
                    a0Var.h(jB);
                    m2.j("MicroMsg.emoji.EmojiGroupInfoStorage", "end deleteByGroupIdList transaction", null);
                    return;
                }
                return;
            }
            return;
        }
        m2.s("MicroMsg.emoji.EmojiBackupXMLParser", "[backup emotion parser] parse xml faild. xml is null.", null);
        arrayList = null;
        if (arrayList != null) {
        }
        m2.j("MicroMsg.emoji.EmojiBackupSysCmdMsgListener", "xml syn list is null.", null);
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }

    public final void b(int i16, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            af0 af0Var = (af0) it.next();
            EmojiInfo emojiInfoX1 = r4.f().c().X1(af0Var.f394713d);
            if (emojiInfoX1 == null) {
                EmojiInfo emojiInfo = new EmojiInfo();
                ru1.m.a(af0Var, emojiInfo);
                if (i16 == 1) {
                    emojiInfo.field_groupId = "capture";
                } else {
                    emojiInfo.field_catalog = 81;
                }
                r4.f().c().insert(emojiInfo);
            } else {
                if (i16 == 1) {
                    emojiInfoX1.field_groupId = "capture";
                } else {
                    e0 e0Var = EmojiInfo.f183366z2;
                    emojiInfoX1.field_catalog = 81;
                }
                r4.f().c().F3(emojiInfoX1);
            }
        }
    }
}
