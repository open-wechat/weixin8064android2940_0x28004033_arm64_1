package lx1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.fs4;
import wq4.ku3;

/* loaded from: classes14.dex */
public abstract class b {
    public static fs4 a() {
        byte[] bArrA = gx1.c.a("hell_ac_ble_mmkv_key");
        if (bArrA == null || bArrA.length <= 0) {
            return null;
        }
        fs4 fs4Var = new fs4();
        try {
            fs4Var.parseFrom(bArrA);
            return fs4Var;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.ActivityBundleDao", e16, "ActivityBundleDao _doRead parse", new Object[0]);
            return null;
        }
    }

    public static void b(String str, String str2) {
        LinkedList linkedList;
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
            if (ku3Var != null && str.equals(ku3Var.f403456d)) {
                linkedList.remove(ku3Var);
                break;
            }
        }
        ku3 ku3Var2 = new ku3();
        ku3Var2.f403456d = str;
        ku3Var2.f403457e = str2;
        linkedList.add(ku3Var2);
        try {
            gx1.c.d("hell_ac_ble_mmkv_key", fs4VarA.toByteArray());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.ActivityBundleDao", e16, "ActivityBundleDao writeBack", new Object[0]);
        }
    }

    public static String c(String str) {
        fs4 fs4VarA = a();
        if (fs4VarA == null) {
            return null;
        }
        LinkedList linkedList = fs4VarA.f399354d;
        if (linkedList.isEmpty()) {
            return null;
        }
        Iterator it = linkedList.iterator();
        ku3 ku3Var = null;
        while (it.hasNext()) {
            ku3 ku3Var2 = (ku3) it.next();
            if (ku3Var2 != null && str.equals(ku3Var2.f403456d)) {
                ku3Var = ku3Var2;
            }
        }
        if (ku3Var == null) {
            return null;
        }
        return ku3Var.f403457e;
    }
}
