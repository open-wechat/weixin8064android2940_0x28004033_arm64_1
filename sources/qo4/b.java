package qo4;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.provider.ContactsContract;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public abstract class b {
    public static String a(String str) {
        String strTrim = str.trim();
        boolean zStartsWith = strTrim.startsWith("+");
        if (zStartsWith && strTrim.length() > 1) {
            strTrim = strTrim.substring(1, strTrim.length());
        }
        Matcher matcher = Pattern.compile("[^0-9]").matcher(strTrim);
        if (!zStartsWith) {
            return matcher.replaceAll("").trim();
        }
        return "+" + matcher.replaceAll("").trim();
    }

    public static Bitmap b(String str, Context context, boolean z16) {
        if (str != null && !str.equals("")) {
            try {
                InputStream inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(context.getContentResolver(), ContentUris.withAppendedId(ContactsContract.Contacts.CONTENT_URI, x8.E1(str)), z16);
                if (inputStreamOpenContactPhotoInputStream == null) {
                    return null;
                }
                Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.K(inputStreamOpenContactPhotoInputStream);
                return bitmapK != null ? com.tencent.mm.sdk.platformtools.x.o0(bitmapK, true, 4.0f) : bitmapK;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AddressBookUtil", e16, "getAvatar, contactId:%s", str);
            }
        }
        return null;
    }

    public static String c(String str, Context context) {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        Cursor cursorQuery = null;
        if (!pp4.u.d(context, "android.permission.READ_CONTACTS", false)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressBookUtil", "no contact permission", null);
            return "";
        }
        try {
            cursorQuery = context.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, new String[]{"display_name"}, "_id = ?", new String[]{str}, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AddressBookUtil", e16, "getContactNameById:", new Object[0]);
        }
        if (cursorQuery == null) {
            return "";
        }
        String string = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : "";
        cursorQuery.close();
        return string;
    }

    public static List d(Context context) {
        Cursor cursorQuery;
        LinkedList linkedList = new LinkedList();
        ContentResolver contentResolver = context.getContentResolver();
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (!pp4.u.d(context, "android.permission.READ_CONTACTS", false)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressBookUtil", "no contact permission", null);
            return linkedList;
        }
        try {
            cursorQuery = contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressBookUtil", "getMobileInfo: exception occured [%s]", e16.getMessage());
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AddressBookUtil", e16, "", new Object[0]);
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressBookUtil", "getMobileInfo: mobile is null", null);
            return linkedList;
        }
        try {
            try {
                if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                        linkedList.add(new String[]{cursorQuery.getString(cursorQuery.getColumnIndex("contact_id")), string, cursorQuery.getString(cursorQuery.getColumnIndex("data1")), cursorQuery.getString(cursorQuery.getColumnIndex("raw_contact_id")), "" + Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("photo_id")))});
                    } while (cursorQuery.moveToNext());
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressBookUtil", "getMobileInfo: exception2 occured [%s]", e17.getMessage());
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AddressBookUtil", e17, "", new Object[0]);
            }
            return linkedList;
        } finally {
            cursorQuery.close();
        }
    }

    public static List e(Context context) {
        Cursor cursorQuery;
        LinkedList linkedList = new LinkedList();
        ContentResolver contentResolver = context.getContentResolver();
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (!pp4.u.d(context, "android.permission.READ_CONTACTS", false)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressBookUtil", "no contact permission", null);
            return linkedList;
        }
        try {
            cursorQuery = contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, "sort_key_alt");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AddressBookUtil", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressBookUtil", "exception in getMoblieOrderInfo(), [%s]", e16.getMessage());
            cursorQuery = contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);
        }
        try {
            if (cursorQuery == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressBookUtil", "getMobileInfo: mobile is null", null);
                return linkedList;
            }
            try {
                if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                    do {
                        linkedList.add(new String[]{cursorQuery.getString(cursorQuery.getColumnIndex("contact_id")), cursorQuery.getString(cursorQuery.getColumnIndex("display_name")), cursorQuery.getString(cursorQuery.getColumnIndex("data1")), cursorQuery.getString(cursorQuery.getColumnIndex("raw_contact_id"))});
                    } while (cursorQuery.moveToNext());
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AddressBookUtil", e17, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressBookUtil", "exception in getMoblieOrderInfo()2, [%s]", e17.getMessage());
            }
            return linkedList;
        } finally {
            cursorQuery.close();
        }
    }
}
