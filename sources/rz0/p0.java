package rz0;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import com.tencent.mm.sdk.platformtools.k8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.s6;
import com.tencent.mm.storage.u6;
import com.tencent.mm.storage.y2;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r53.i3;

/* loaded from: classes7.dex */
public abstract class p0 {
    public static boolean a() {
        boolean zA = rg0.j1.a();
        if (!zA) {
            m2.j("MicroMsg.FriendLogic", "canSyncAddrBook isAccHasReady: %b", Boolean.valueOf(zA));
            return false;
        }
        boolean z16 = b() == dr.h0.SUCC;
        if (!z16) {
            m2.j("MicroMsg.FriendLogic", "canSyncAddrBook userBindOpMobile: %b", Boolean.valueOf(z16));
            return false;
        }
        boolean zH = h();
        if (zH) {
            return true;
        }
        m2.j("MicroMsg.FriendLogic", "canSyncAddrBook isUploadContact: %b", Boolean.valueOf(zH));
        return false;
    }

    public static dr.h0 b() {
        dr.h0 h0Var = dr.h0.NO_INIT;
        try {
            String str = (String) rg0.j1.u().d().l(4097, "");
            String str2 = (String) rg0.j1.u().d().l(6, "");
            boolean z16 = (nt0.w1.q() & 131072) == 0;
            m2.j("MicroMsg.FriendLogic", "isUpload " + z16 + " stat " + nt0.w1.q(), null);
            if (str == null || str.length() <= 0) {
                str = null;
            }
            if (str2 == null || str2.length() <= 0) {
                str2 = null;
            }
            return (str == null && str2 == null) ? h0Var : (str == null || str2 != null) ? z16 ? dr.h0.SUCC : dr.h0.SUCC_UNLOAD : dr.h0.SET_MOBILE;
        } catch (Exception unused) {
            return h0Var;
        }
    }

    public static void c(long j16, String str) {
        m2.j("MicroMsg.FriendLogic", "clearFMsgAndFConvByTalker, rowId: %d, talker: %s", Long.valueOf(j16), str);
        m2.j("MicroMsg.FriendLogic", "clearFMsgAndFConvByTalker, delete fconversation, ret = " + ((s6) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).sa()).x0(j16, str), null);
        m2.j("MicroMsg.FriendLogic", "clearFMsgAndFConvByTalker, delete fmsginfo, ret = " + ((u6) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ya()).G0(str), null);
    }

    public static List d() {
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        Cursor cursorA = nz0.k.aa().f350877d.a("select addr_upload2.md5 from addr_upload2 where addr_upload2.uploadtime = 0 AND addr_upload2.type = 1", null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            arrayList.add(cursorA.getString(0));
        }
        cursorA.close();
        return arrayList;
    }

    public static String e(String str) {
        String string;
        string = "";
        if (str != null && !str.equals("")) {
            ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
            b bVarAa = nz0.k.aa();
            bVarAa.getClass();
            Cursor cursorA = bVarAa.f350877d.a("select addr_upload2.realname from addr_upload2 where addr_upload2.id = " + a.d(str) + "", null, 2);
            if (cursorA != null) {
                string = cursorA.moveToFirst() ? cursorA.getString(0) : "";
                cursorA.close();
            }
        }
        return string;
    }

    public static List f() {
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        Cursor cursorA = nz0.k.aa().f350877d.a("select addr_upload2.moblie from addr_upload2 where addr_upload2.uploadtime = 0 AND addr_upload2.type = 0", null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            String strA = qo4.b.a(cursorA.getString(0));
            if (strA.length() > 0) {
                arrayList.add(strA);
            }
        }
        cursorA.close();
        return arrayList;
    }

    public static boolean g() {
        dr.h0 h0VarB = b();
        m2.j("MicroMsg.FriendLogic", "isTipInMobileFriend, state %s", h0VarB.toString());
        if (h0VarB == dr.h0.SUCC) {
            boolean zM1 = x8.m1((Boolean) rg0.j1.u().d().l(12322, Boolean.FALSE), false);
            m2.j("MicroMsg.FriendLogic", "USERINFO_UPLOAD_ADDR_LOOK_UP %B", Boolean.valueOf(zM1));
            if (!zM1) {
                return true;
            }
        }
        return false;
    }

    public static boolean h() {
        if (rg0.j1.u() != null && rg0.j1.u().d() != null) {
            return x8.m1((Boolean) rg0.j1.u().d().l(12322, Boolean.TRUE), true);
        }
        m2.e("MicroMsg.FriendLogic", "[arthurdan.UploadPhone] Notice!!!! MMKernel.storage() is null!!!", null);
        return false;
    }

    public static boolean i(String str, Context context, byte[] bArr) throws Throwable {
        Cursor cursorQuery;
        boolean z16 = false;
        if (str == null || str.equals("")) {
            return false;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        Cursor cursor = null;
        try {
            if (!pp4.u.d(context, "android.permission.READ_CONTACTS", true)) {
                m2.e("MicroMsg.AddressBookUtil", "no contact permission", null);
                return false;
            }
            try {
                ContentResolver contentResolver = context.getContentResolver();
                long jE1 = x8.E1(str);
                ContentValues contentValues = new ContentValues();
                cursorQuery = contentResolver.query(ContactsContract.Data.CONTENT_URI, null, String.format("%s=%d and %s='%s'", "raw_contact_id", Long.valueOf(jE1), "mimetype", "vnd.android.cursor.item/photo"), null, null);
                if (cursorQuery != null) {
                    try {
                        int i16 = cursorQuery.moveToFirst() ? cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("_id")) : -1;
                        contentValues.put("raw_contact_id", Long.valueOf(jE1));
                        contentValues.put("is_super_primary", (Integer) 1);
                        contentValues.put("data15", bArr);
                        contentValues.put("mimetype", "vnd.android.cursor.item/photo");
                        if (i16 < 0) {
                            contentResolver.insert(ContactsContract.Data.CONTENT_URI, contentValues);
                            cursorQuery.close();
                            return true;
                        }
                        if (contentResolver.update(ContactsContract.Data.CONTENT_URI, contentValues, "_id = " + i16, null) > 0) {
                            z16 = true;
                        }
                    } catch (Exception e16) {
                        e = e16;
                        cursor = cursorQuery;
                        m2.n("MicroMsg.AddressBookUtil", e, "", new Object[0]);
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                        if (cursor == null) {
                            return false;
                        }
                        cursor.close();
                        return false;
                    } catch (Throwable th6) {
                        th = th6;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                } else if (cursorQuery == null) {
                    return false;
                }
                cursorQuery.close();
                return z16;
            } catch (Exception e17) {
                e = e17;
            }
        } catch (Throwable th7) {
            th = th7;
            cursorQuery = null;
        }
    }

    public static void j(boolean z16) {
        if (z16 && !((Boolean) rg0.j1.u().d().l(12322, Boolean.FALSE)).booleanValue()) {
            rg0.j1.u().d().x(y2.USERINFO_ACCOUNT_MANAGER_NEW_ACCOUNTS_BOOLEAN_SYNC, Boolean.TRUE);
        }
        rg0.j1.u().d().w(12322, Boolean.valueOf(z16));
    }

    public static void k(List list) {
        int iE;
        Object obj = null;
        if (list == null) {
            m2.e("MicroMsg.FriendLogic", "set uploaded mobile contact failed, null info list", null);
            return;
        }
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        b bVarAa = nz0.k.aa();
        bVarAa.getClass();
        k8 k8Var = new k8("MicroMsg.AddrUploadStorage", "set uploaded transaction");
        k8Var.a("transation begin");
        long id6 = Thread.currentThread().getId();
        xu4.a0 a0Var = bVarAa.f350877d;
        long jB = a0Var.b(id6);
        boolean z16 = false;
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null && str.length() > 0) {
                    a aVar = new a();
                    aVar.O = 8;
                    aVar.f350849d = x8.i1();
                    ContentValues contentValuesC = aVar.c();
                    if (contentValuesC.size() > 0) {
                        iE = a0Var.e("addr_upload2", contentValuesC, "id=?", new String[]{"" + a.d(str)});
                    } else {
                        iE = 0;
                    }
                    m2.j("MicroMsg.AddrUploadStorage", "local contact uploaded : " + str + ", update result: " + iE, null);
                    obj = null;
                }
            }
            z16 = true;
        } catch (Exception e16) {
            obj = null;
            m2.e("MicroMsg.AddrUploadStorage", "" + e16.getMessage(), null);
        }
        a0Var.h(jB);
        k8Var.a("transation end");
        k8Var.b();
        if (z16) {
            bVarAa.b(3, bVarAa, obj);
        }
    }

    public static void l(int i16, List list) {
        boolean zMoveToFirst;
        int iE;
        String[] strArr = null;
        if (list == null) {
            m2.e("MicroMsg.FriendLogic", "sync address book failed, null info list", null);
            return;
        }
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        b bVarAa = nz0.k.aa();
        bVarAa.getClass();
        if (list.size() <= 0) {
            return;
        }
        k8 k8Var = new k8("MicroMsg.AddrUploadStorage", "transaction");
        k8Var.a("transation begin");
        long id6 = Thread.currentThread().getId();
        xu4.a0 a0Var = bVarAa.f350877d;
        long jB = a0Var.b(id6);
        boolean z16 = false;
        int i17 = 0;
        while (true) {
            try {
                if (i17 >= list.size()) {
                    break;
                }
                a aVar = (a) list.get(i17);
                if (aVar != null) {
                    Cursor cursorA = a0Var.a("select addr_upload2.id,addr_upload2.md5,addr_upload2.peopleid,addr_upload2.uploadtime,addr_upload2.realname,addr_upload2.realnamepyinitial,addr_upload2.realnamequanpin,addr_upload2.username,addr_upload2.nickname,addr_upload2.nicknamepyinitial,addr_upload2.nicknamequanpin,addr_upload2.type,addr_upload2.moblie,addr_upload2.email,addr_upload2.status,addr_upload2.reserved1,addr_upload2.reserved2,addr_upload2.reserved3,addr_upload2.reserved4,addr_upload2.lvbuf,addr_upload2.showhead from addr_upload2  where addr_upload2.id = " + a.d(aVar.e()) + "", strArr, 2);
                    if (cursorA == null) {
                        zMoveToFirst = z16 ? 1 : 0;
                    } else {
                        zMoveToFirst = cursorA.moveToFirst();
                        cursorA.close();
                    }
                    if (zMoveToFirst) {
                        int iD = a.d(aVar.e());
                        ContentValues contentValuesC = aVar.c();
                        if (contentValuesC.size() > 0) {
                            iE = a0Var.e("addr_upload2", contentValuesC, "id=?", new String[]{"" + iD});
                        } else {
                            iE = 0;
                        }
                        if (iE == 0) {
                            Object[] objArr = new Object[2];
                            objArr[0] = aVar.f();
                            String str = aVar.f350859n;
                            if (str == null) {
                                str = "";
                            }
                            objArr[1] = str;
                            m2.j("MicroMsg.AddrUploadStorage", "batchSet update result=0, num:%s email:%s", objArr);
                            z16 = false;
                        } else if (iE < 0) {
                            Object[] objArr2 = new Object[2];
                            objArr2[0] = aVar.f();
                            String str2 = aVar.f350859n;
                            if (str2 == null) {
                                str2 = "";
                            }
                            objArr2[1] = str2;
                            m2.j("MicroMsg.AddrUploadStorage", "batchSet update failed, num:%s email:%s", objArr2);
                        } else {
                            z16 = false;
                            bVarAa.b(3, bVarAa, aVar.e());
                        }
                    } else {
                        aVar.O = -1;
                        if (((int) a0Var.y("addr_upload2", d4.COL_ID, aVar.c(), z16)) == -1) {
                            Object[] objArr3 = new Object[2];
                            objArr3[z16 ? 1 : 0] = aVar.f();
                            String str3 = aVar.f350859n;
                            if (str3 == null) {
                                str3 = "";
                            }
                            objArr3[1] = str3;
                            m2.j("MicroMsg.AddrUploadStorage", "batchSet insert failed, num:%s email:%s", objArr3);
                        } else {
                            bVarAa.b(2, bVarAa, aVar.e());
                        }
                    }
                }
                i17++;
                strArr = null;
            } catch (Exception e16) {
                m2.e("MicroMsg.AddrUploadStorage", "" + e16.getMessage(), null);
            }
        }
        a0Var.h(jB);
        k8Var.a("transation end");
        k8Var.b();
    }
}
