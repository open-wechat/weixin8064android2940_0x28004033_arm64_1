package lx1;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.tencent.mm.sdk.platformtools.m2;
import h65.j;
import java.util.Iterator;
import java.util.LinkedList;
import mx1.l;
import wq4.fs4;
import wq4.ku3;

/* loaded from: classes14.dex */
public abstract class e {
    public static fs4 a() {
        byte[] bArrA = gx1.c.a("mmkv_key_page_se_dao");
        if (bArrA == null || bArrA.length <= 0) {
            return null;
        }
        fs4 fs4Var = new fs4();
        try {
            fs4Var.parseFrom(bArrA);
            return fs4Var;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.PageStateDao", e16, "PageStateDao _doRead parse", new Object[0]);
            return null;
        }
    }

    public static String b(int i16) {
        String str;
        fs4 fs4VarA = a();
        if (fs4VarA == null) {
            return null;
        }
        String strValueOf = String.valueOf(i16);
        Iterator it = fs4VarA.f399354d.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            ku3 ku3Var = (ku3) it.next();
            if (ku3Var != null && strValueOf.equals(ku3Var.f403456d)) {
                str = ku3Var.f403457e;
                break;
            }
        }
        if (str == null || str.equals("")) {
            return null;
        }
        String[] strArrSplit = str.split("\\|");
        if (strArrSplit.length != 3) {
            return null;
        }
        return strArrSplit[0];
    }

    public static h65.c c(int i16) {
        String str;
        fs4 fs4VarA = a();
        if (fs4VarA == null) {
            return null;
        }
        String strValueOf = String.valueOf(i16);
        Iterator it = fs4VarA.f399354d.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            ku3 ku3Var = (ku3) it.next();
            if (ku3Var != null && strValueOf.equals(ku3Var.f403456d)) {
                str = ku3Var.f403457e;
                break;
            }
        }
        if (str == null || str.equals("")) {
            return null;
        }
        String[] strArrSplit = str.split("\\|");
        if (strArrSplit.length != 3) {
            return null;
        }
        return j.d(strArrSplit[0], Boolean.valueOf(strArrSplit[1]), strArrSplit[2]);
    }

    public static void d(String str, String str2, int i16) {
        LinkedList linkedList;
        Fragment fragmentE;
        if (str == null || str.isEmpty()) {
            return;
        }
        String canonicalName = (TextUtils.isEmpty(str2) && fx1.b.m(str) && (fragmentE = l.e(str)) != null) ? fragmentE.getClass().getCanonicalName() : null;
        if (canonicalName == null) {
            canonicalName = "NULL";
        }
        String str3 = str + "|" + (!canonicalName.equals("NULL")) + "|" + canonicalName;
        String strValueOf = String.valueOf(i16);
        fs4 fs4VarA = a();
        if (fs4VarA == null) {
            fs4VarA = new fs4();
        }
        Iterator it = fs4VarA.f399354d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedList = fs4VarA.f399354d;
            if (!zHasNext) {
                break;
            }
            ku3 ku3Var = (ku3) it.next();
            if (ku3Var != null && strValueOf.equals(ku3Var.f403456d)) {
                linkedList.remove(ku3Var);
                break;
            }
        }
        ku3 ku3Var2 = new ku3();
        ku3Var2.f403456d = strValueOf;
        ku3Var2.f403457e = str3;
        linkedList.add(ku3Var2);
        try {
            gx1.c.d("mmkv_key_page_se_dao", fs4VarA.toByteArray());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.PageStateDao", e16, "PageStateDao writeBack", new Object[0]);
        }
    }
}
