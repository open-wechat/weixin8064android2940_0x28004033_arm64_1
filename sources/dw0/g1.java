package dw0;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;
import nt0.v1;

/* loaded from: classes7.dex */
public class g1 extends ht4.q0 {

    /* renamed from: h */
    public static final String[] f216630h = {"CREATE TABLE IF NOT EXISTS voiceinfo ( FileName TEXT PRIMARY KEY, User TEXT, MsgId INT, NetOffset INT, FileNowSize INT, TotalLen INT, Status INT, CreateTime INT, LastModifyTime INT, ClientId TEXT, VoiceLength INT, MsgLocalId INT, Human TEXT, reserved1 INT, reserved2 TEXT, MsgSource TEXT, MsgFlag INT, MsgSeq INT, MasterBufId INT, checksum INT DEFAULT 0, VoiceFlag INT DEFAULT 0, VoiceInfoExt BLOB, MsgTalker TEXT  )", "CREATE INDEX IF NOT EXISTS voiceinfomsgidindex ON voiceinfo ( MsgId ) ", "CREATE UNIQUE INDEX IF NOT EXISTS voiceinfouniqueindex ON voiceinfo ( FileName )", "CREATE INDEX IF NOT EXISTS voice_unfinish_info_index ON voiceinfo ( Status,User,CreateTime )"};

    /* renamed from: i */
    public static final String[] f216631i = {"CREATE TABLE IF NOT EXISTS voiceinfo ( FileName TEXT PRIMARY KEY, User TEXT, MsgId INT, NetOffset INT, FileNowSize INT, TotalLen INT, Status INT, CreateTime INT, LastModifyTime INT, ClientId TEXT, VoiceLength INT, MsgLocalId INT, Human TEXT, reserved1 INT, reserved2 TEXT, MsgSource TEXT, MsgFlag INT, MsgSeq INT, MasterBufId INT, checksum INT DEFAULT 0, VoiceFlag INT DEFAULT 0, VoiceInfoExt BLOB, MsgTalker TEXT  )", "CREATE INDEX IF NOT EXISTS voiceinfomsgidindex ON voiceinfo ( MsgId ) ", "CREATE UNIQUE INDEX IF NOT EXISTS voiceinfouniqueindex ON voiceinfo ( FileName )", "CREATE INDEX IF NOT EXISTS voice_union_msgid_talker_index ON voiceinfo ( MsgId,MsgTalker )", "CREATE INDEX IF NOT EXISTS voice_unfinish_info_index ON voiceinfo ( Status,User,CreateTime )"};

    /* renamed from: d */
    public final xu4.a0 f216632d;

    /* renamed from: e */
    public final Map f216633e = new HashMap();

    /* renamed from: f */
    public final Map f216634f = new HashMap();

    /* renamed from: g */
    public final Map f216635g = new HashMap();

    public g1(xu4.a0 a0Var) {
        boolean z16 = false;
        Cursor cursorA = a0Var.a("PRAGMA table_info(voiceinfo)", null, 0);
        if (cursorA == null) {
            m2.j("MicroMsg.VoiceStorage", "addNewColIfNeed failed, cursor is null.", null);
        } else {
            int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            boolean z26 = false;
            boolean z27 = false;
            boolean z28 = false;
            boolean z29 = false;
            while (cursorA.moveToNext()) {
                if (columnIndex >= 0) {
                    String string = cursorA.getString(columnIndex);
                    z16 = "MsgSource".equals(string) ? true : z16;
                    z17 = "MsgFlag".equals(string) ? true : z17;
                    z18 = "MsgSeq".equals(string) ? true : z18;
                    z19 = "MasterBufId".equals(string) ? true : z19;
                    z26 = "checksum".equals(string) ? true : z26;
                    z27 = "VoiceFlag".equals(string) ? true : z27;
                    z28 = "VoiceInfoExt".equals(string) ? true : z28;
                    if ("MsgTalker".equals(string)) {
                        z29 = true;
                    }
                }
            }
            cursorA.close();
            if (!z16) {
                a0Var.i("voiceinfo", "Alter table voiceinfo add MsgSource TEXT");
            }
            if (!z17) {
                a0Var.i("voiceinfo", "Alter table voiceinfo add MsgFlag INT");
            }
            if (!z18) {
                a0Var.i("voiceinfo", "Alter table voiceinfo add MsgSeq INT");
            }
            if (!z19) {
                a0Var.i("voiceinfo", "Alter table voiceinfo add MasterBufId INT");
            }
            if (!z26) {
                a0Var.i("voiceinfo", "Alter table voiceinfo add checksum INT DEFAULT 0");
            }
            if (!z27) {
                a0Var.i("voiceinfo", "Alter table voiceinfo add VoiceFlag INT DEFAULT 0");
            }
            if (!z28) {
                a0Var.i("voiceinfo", "Alter table voiceinfo add VoiceInfoExt BLOB");
            }
            if (!z29) {
                a0Var.i("voiceinfo", "Alter table voiceinfo add MsgTalker TEXT");
            }
        }
        this.f216632d = a0Var;
    }

    public static String q0(String str, String str2) {
        boolean z16 = x8.f182599a;
        return v1.a(str, System.currentTimeMillis());
    }

    public static String s0(long j16) {
        return j16 + "_m";
    }

    public w0 G0(String str, long j16) {
        boolean zA = sn0.p.T0.a("voiceinfo");
        xu4.a0 a0Var = this.f216632d;
        w0 w0Var = null;
        if (zA) {
            Cursor cursorA = a0Var.a(("SELECT FileName, User, MsgId, NetOffset, FileNowSize, TotalLen, Status, CreateTime, LastModifyTime, ClientId, VoiceLength, MsgLocalId, Human, reserved1, reserved2, MsgSource, MsgFlag, MsgSeq, MasterBufId, checksum, VoiceFlag, VoiceInfoExt, MsgTalker FROM voiceinfo WHERE MsgLocalId=" + j16) + " AND MsgTalker=" + str, null, 2);
            if (cursorA.moveToFirst()) {
                w0Var = new w0();
                w0Var.a(cursorA);
            }
            cursorA.close();
        } else {
            Cursor cursorA2 = a0Var.a("SELECT FileName, User, MsgId, NetOffset, FileNowSize, TotalLen, Status, CreateTime, LastModifyTime, ClientId, VoiceLength, MsgLocalId, Human, reserved1, reserved2, MsgSource, MsgFlag, MsgSeq, MasterBufId, checksum, VoiceFlag, VoiceInfoExt, MsgTalker FROM voiceinfo WHERE MsgLocalId=" + j16, null, 2);
            if (cursorA2.moveToFirst()) {
                w0Var = new w0();
                w0Var.a(cursorA2);
            }
            cursorA2.close();
        }
        return w0Var;
    }

    public boolean O0(w0 w0Var) {
        nh5.a.g(null, w0Var != null);
        if (TextUtils.isEmpty(w0Var.f216756x)) {
            w0Var.f216756x = "";
            w0Var.f216733a |= 4194304;
        }
        sn0.p.a6(w0Var.f216745m, w0Var.f216756x);
        ContentValues contentValuesB = w0Var.b();
        if (contentValuesB.size() <= 0) {
            m2.e("MicroMsg.VoiceStorage", "insert falied, no values set", null);
        } else if (this.f216632d.y("voiceinfo", "FileName", contentValuesB, false) != -1) {
            doNotify();
            return true;
        }
        return false;
    }

    public boolean e(String str) {
        nh5.a.g(null, str.length() > 0);
        if (this.f216632d.delete("voiceinfo", "FileName= ?", new String[]{str}) <= 0) {
            m2.s("MicroMsg.VoiceStorage", "delete failed, no such file:".concat(str), null);
        }
        return true;
    }

    public void e0(v55.p pVar, String str) {
        String strVb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).vb(pVar, str, false);
        int iB = v0.b(strVb, true);
        Map map = this.f216633e;
        if (iB == 0) {
            a aVar = (a) ((HashMap) map).get(strVb);
            if (aVar != null) {
                aVar.b();
                ((HashMap) map).remove(strVb);
                return;
            }
            return;
        }
        if (iB == 1) {
            Map map2 = this.f216634f;
            n0 n0Var = (n0) ((HashMap) map2).get(strVb);
            if (n0Var != null) {
                n0Var.b();
                ((HashMap) map2).remove(strVb);
                return;
            }
            return;
        }
        if (iB != 2) {
            a aVar2 = (a) ((HashMap) map).get(strVb);
            if (aVar2 != null) {
                aVar2.b();
                ((HashMap) map).remove(strVb);
                return;
            }
            return;
        }
        Map map3 = this.f216635g;
        x xVar = (x) ((HashMap) map3).get(strVb);
        if (xVar != null) {
            xVar.b();
            ((HashMap) map3).remove(strVb);
        }
    }

    public w0 t0(String str) {
        w0 w0Var;
        Cursor cursorA = this.f216632d.a("SELECT FileName, User, MsgId, NetOffset, FileNowSize, TotalLen, Status, CreateTime, LastModifyTime, ClientId, VoiceLength, MsgLocalId, Human, reserved1, reserved2, MsgSource, MsgFlag, MsgSeq, MasterBufId, checksum, VoiceFlag, VoiceInfoExt, MsgTalker FROM voiceinfo WHERE FileName= ?", new String[]{str}, 2);
        if (cursorA.moveToFirst()) {
            w0Var = new w0();
            w0Var.a(cursorA);
        } else {
            w0Var = null;
        }
        cursorA.close();
        return w0Var;
    }

    public w0 x0(long j16) {
        w0 w0Var = null;
        Cursor cursorA = this.f216632d.a("SELECT FileName, User, MsgId, NetOffset, FileNowSize, TotalLen, Status, CreateTime, LastModifyTime, ClientId, VoiceLength, MsgLocalId, Human, reserved1, reserved2, MsgSource, MsgFlag, MsgSeq, MasterBufId, checksum, VoiceFlag, VoiceInfoExt, MsgTalker FROM voiceinfo WHERE MsgId=" + j16, null, 2);
        if (cursorA.moveToFirst()) {
            w0Var = new w0();
            w0Var.a(cursorA);
        }
        cursorA.close();
        return w0Var;
    }
}
