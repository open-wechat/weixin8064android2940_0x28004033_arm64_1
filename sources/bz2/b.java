package bz2;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import pp4.u;

/* loaded from: classes10.dex */
public class b {

    /* renamed from: a */
    public static final String f18722a = new String(Character.toChars(91));

    /* renamed from: b */
    public static HashMap f18723b = new HashMap();

    public static c a(Cursor cursor, int i16, int i17, int i18) throws NoSuchAlgorithmException {
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = a3.f181960a;
        ((g70.f) jVar).getClass();
        boolean zD = u.d(context, "android.permission.READ_CONTACTS", true);
        String strA = null;
        if (!zD) {
            m2.e("MicroMsg.IPCallAddressBookInfoExtracter", "no contact permission", null);
            return null;
        }
        c cVar = new c();
        cVar.f18725t = new ArrayList();
        String string = cursor.getString(i16);
        String string2 = cursor.getString(i17);
        String string3 = cursor.getString(i18);
        cVar.field_contactId = string;
        cVar.field_systemAddressBookUsername = string2;
        if (!x8.K0(string3) && !cVar.f18725t.contains(string3)) {
            cVar.f18725t.add(string3);
        }
        if (x8.K0(cVar.field_systemAddressBookUsername) && cVar.f18725t.size() > 0) {
            cVar.field_systemAddressBookUsername = (String) cVar.f18725t.get(0);
        }
        Iterator it = cVar.f18725t.iterator();
        String str = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String strJ = cz2.c.j((String) it.next());
            if (!x8.K0(strJ)) {
                if (!strJ.endsWith("@stranger")) {
                    str = strJ;
                    break;
                }
                str = strJ;
            }
        }
        if (!x8.K0(str)) {
            cVar.field_wechatUsername = str;
        }
        if (x8.K0(cVar.field_systemAddressBookUsername)) {
            cVar.field_sortKey = "";
        } else {
            try {
                strA = yy0.k.a(cVar.field_systemAddressBookUsername);
            } catch (Exception e16) {
                e16.getMessage();
            }
            if (x8.K0(strA)) {
                cVar.field_sortKey = "";
            } else if (Character.isLetter(strA.charAt(0))) {
                cVar.field_sortKey = strA.toUpperCase();
            } else {
                cVar.field_sortKey = f18722a + strA.toUpperCase();
            }
        }
        return cVar;
    }

    public static ArrayList b() {
        ArrayList arrayList;
        System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = a3.f181960a;
        ((g70.f) jVar).getClass();
        if (!u.d(context, "android.permission.READ_CONTACTS", true)) {
            m2.e("MicroMsg.IPCallAddressBookInfoExtracter", "no contact permission", null);
            return arrayList2;
        }
        Cursor cursorQuery = a3.f181960a.getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_id", "display_name", "data1"}, "mimetype='vnd.android.cursor.item/phone_v2'", null, null);
        HashMap map = new HashMap();
        System.currentTimeMillis();
        if (cursorQuery == null) {
            return arrayList2;
        }
        try {
            try {
                cursorQuery.getCount();
                if (cursorQuery.moveToFirst()) {
                    int columnIndex = cursorQuery.getColumnIndex("contact_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("display_name");
                    int columnIndex3 = cursorQuery.getColumnIndex("data1");
                    while (!cursorQuery.isAfterLast()) {
                        c cVarA = a(cursorQuery, columnIndex, columnIndex2, columnIndex3);
                        if (cVarA != null && (arrayList = cVarA.f18725t) != null && arrayList.size() > 0 && !x8.K0(cVarA.field_contactId)) {
                            if (map.containsKey(cVarA.field_contactId)) {
                                c cVar = (c) map.get(cVarA.field_contactId);
                                if (cVarA.f18725t.size() > 0 && !cVar.f18725t.contains(cVarA.f18725t.get(0))) {
                                    cVar.f18725t.add((String) cVarA.f18725t.get(0));
                                }
                            } else {
                                map.put(cVarA.field_contactId, cVarA);
                            }
                        }
                        cursorQuery.moveToNext();
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.IPCallAddressBookInfoExtracter", "getAllAddressItemFromSystemPhoneBook error: %s, class: %s", e16.getMessage(), e16.getClass().getSimpleName());
            }
            arrayList2.addAll(map.values());
            f18723b = map;
            System.currentTimeMillis();
            arrayList2.size();
            return arrayList2;
        } finally {
            cursorQuery.close();
        }
    }
}
