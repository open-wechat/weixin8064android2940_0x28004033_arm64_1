package q24;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.sdk.platformtools.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashMap;
import nt0.n8;
import sn0.g0;

/* loaded from: classes7.dex */
public abstract class r {
    public static boolean a(String str) throws IOException {
        if (str == null) {
            return false;
        }
        q qVarC = c(str);
        if (qVarC == null) {
            return true;
        }
        int i16 = qVarC.field_msglocalid;
        if (i16 != 0) {
            g0.g7(qVarC.field_user, i16);
        }
        l.fa().e(str);
        b0 b0VarFa = l.fa();
        String strB = b(str, false);
        HashMap map = (HashMap) b0VarFa.f332677e;
        i iVar = (i) map.get(strB);
        if (iVar != null) {
            RandomAccessFile randomAccessFile = iVar.f332696a;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                    iVar.f332696a = null;
                } catch (IOException unused) {
                }
            }
            map.remove(strB);
        }
        z7 z7VarA = z7.a(b(str, false));
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        return z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b);
    }

    public static String b(String str, boolean z16) {
        n8.b().getClass();
        String strC = h1.c(lh3.l.a(), "recbiz_", str, ".rec", 2);
        if (x8.K0(strC)) {
            return null;
        }
        if (z16) {
            return strC;
        }
        z7 z7VarA = z7.a(strC);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return strC;
    }

    public static q c(String str) {
        q qVar;
        Cursor cursorA = l.fa().f332676d.a("SELECT filename, user, msgid, offset, filenowsize, totallen, status, createtime, lastmodifytime, clientid, voicelenght, msglocalid, human, voiceformat, nettimes, reserved1, reserved2 FROM VoiceRemindInfo WHERE filename= ?", new String[]{str}, 2);
        if (cursorA.moveToFirst()) {
            qVar = new q();
            qVar.convertFrom(cursorA);
        } else {
            qVar = null;
        }
        cursorA.close();
        return qVar;
    }

    public static i d(String str) {
        b0 b0VarFa = l.fa();
        String strB = b(str, false);
        HashMap map = (HashMap) b0VarFa.f332677e;
        if (map.get(strB) == null) {
            map.put(strB, new i(strB));
        }
        return (i) map.get(strB);
    }

    public static boolean e(String str) {
        if (str == null) {
            return false;
        }
        q qVarC = c(str);
        if (qVarC == null) {
            m2.e("MicroMsg.VoiceRemindLogic", "Set error failed file:".concat(str), null);
            return false;
        }
        qVarC.field_status = 98;
        qVarC.field_lastmodifytime = System.currentTimeMillis() / 1000;
        qVarC.U = km.f31538e;
        boolean zF = f(qVarC);
        if (qVarC.field_msglocalid == 0 || x8.K0(qVarC.field_user)) {
            m2.e("MicroMsg.VoiceRemindLogic", "setError failed msg id:" + qVarC.field_msglocalid + " user:" + qVarC.field_user, null);
            return zF;
        }
        i8 i8VarCh = g0.ch(qVarC.field_user, qVarC.field_msglocalid);
        if (i8VarCh == null) {
            m2.e("MicroMsg.VoiceRemindLogic", "setError error, cannot get the msgInfo, create a default one", null);
            i8VarCh = new i8();
        }
        i8VarCh.setMsgId(qVarC.field_msglocalid);
        i8VarCh.C1(5);
        i8VarCh.G1(qVarC.field_user);
        i8VarCh.g1(p.a(qVarC.field_human, -1L, true));
        ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
        return zF;
    }

    public static boolean f(q qVar) {
        if (qVar == null || qVar.U == -1) {
            return false;
        }
        b0 b0VarFa = l.fa();
        String str = qVar.field_filename;
        b0VarFa.getClass();
        nh5.a.g(null, str.length() > 0);
        ContentValues contentValuesConvertTo = qVar.convertTo();
        if (contentValuesConvertTo.size() <= 0) {
            m2.e("MicroMsg.VoiceRemindStorage", "update failed, no values set", null);
            return false;
        }
        if (b0VarFa.f332676d.e("VoiceRemindInfo", contentValuesConvertTo, "filename= ?", new String[]{str}) <= 0) {
            return false;
        }
        b0VarFa.doNotify();
        return true;
    }
}
