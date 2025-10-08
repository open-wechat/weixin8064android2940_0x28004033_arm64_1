package ht4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public abstract class f0 {
    public static final String COL_ROWID = "rowid";
    public static final String FIELD_PREFIX = "field_";
    public static final String SYSTEM_ROWID_FIELD = "rowid";
    private static final String TAG = "MicroMsg.SDK.IAutoDBItem";
    public long systemRowid = -1;

    /* JADX WARN: Removed duplicated region for block: B:159:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x003d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean checkIOEqual(android.content.ContentValues r10, android.database.Cursor r11) {
        /*
            r0 = 1
            r1 = 0
            if (r10 != 0) goto L9
            if (r11 != 0) goto L7
            goto L8
        L7:
            r0 = r1
        L8:
            return r0
        L9:
            if (r11 == 0) goto Lc8
            int r2 = r11.getCount()
            if (r2 == r0) goto L13
            goto Lc8
        L13:
            r11.moveToFirst()
            int r2 = r11.getColumnCount()
            int r3 = r10.size()
            java.lang.String r4 = "rowid"
            boolean r5 = r10.containsKey(r4)
            if (r5 == 0) goto L29
            int r3 = r3 + (-1)
        L29:
            int r5 = r11.getColumnIndex(r4)
            r6 = -1
            if (r5 == r6) goto L32
            int r2 = r2 + (-1)
        L32:
            if (r3 == r2) goto L35
            return r1
        L35:
            java.util.Set r2 = r10.valueSet()     // Catch: java.lang.Exception -> Lbe
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> Lbe
        L3d:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> Lbe
            if (r3 == 0) goto Lbd
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> Lbe
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Exception -> Lbe
            java.lang.Object r3 = r3.getKey()     // Catch: java.lang.Exception -> Lbe
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> Lbe
            boolean r5 = r3.equals(r4)     // Catch: java.lang.Exception -> Lbe
            if (r5 == 0) goto L56
            goto L3d
        L56:
            int r5 = r11.getColumnIndex(r3)     // Catch: java.lang.Exception -> Lbe
            if (r5 != r6) goto L5d
            return r1
        L5d:
            java.lang.Object r7 = r10.get(r3)     // Catch: java.lang.Exception -> Lbe
            boolean r7 = r7 instanceof byte[]     // Catch: java.lang.Exception -> Lbe
            if (r7 == 0) goto L96
            java.lang.Object r3 = r10.get(r3)     // Catch: java.lang.Exception -> Lbe
            byte[] r3 = (byte[]) r3     // Catch: java.lang.Exception -> Lbe
            byte[] r5 = r11.getBlob(r5)     // Catch: java.lang.Exception -> Lbe
            if (r3 != 0) goto L75
            if (r5 != 0) goto L75
        L73:
            r3 = r0
            goto L93
        L75:
            if (r3 != 0) goto L7b
            if (r5 == 0) goto L7b
        L79:
            r3 = r1
            goto L93
        L7b:
            if (r3 == 0) goto L80
            if (r5 != 0) goto L80
            goto L79
        L80:
            int r7 = r3.length     // Catch: java.lang.Exception -> Lbe
            int r8 = r5.length     // Catch: java.lang.Exception -> Lbe
            if (r7 == r8) goto L85
            goto L79
        L85:
            r7 = r1
        L86:
            int r8 = r3.length     // Catch: java.lang.Exception -> Lbe
            if (r7 >= r8) goto L73
            r8 = r3[r7]     // Catch: java.lang.Exception -> Lbe
            r9 = r5[r7]     // Catch: java.lang.Exception -> Lbe
            if (r8 == r9) goto L90
            goto L79
        L90:
            int r7 = r7 + 1
            goto L86
        L93:
            if (r3 != 0) goto L3d
            return r1
        L96:
            java.lang.String r7 = r11.getString(r5)     // Catch: java.lang.Exception -> Lbe
            if (r7 != 0) goto La3
            java.lang.Object r7 = r10.get(r3)     // Catch: java.lang.Exception -> Lbe
            if (r7 == 0) goto La3
            return r1
        La3:
            java.lang.Object r7 = r10.get(r3)     // Catch: java.lang.Exception -> Lbe
            if (r7 != 0) goto Laa
            return r1
        Laa:
            java.lang.Object r3 = r10.get(r3)     // Catch: java.lang.Exception -> Lbe
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> Lbe
            java.lang.String r5 = r11.getString(r5)     // Catch: java.lang.Exception -> Lbe
            boolean r3 = r3.equals(r5)     // Catch: java.lang.Exception -> Lbe
            if (r3 != 0) goto L3d
            return r1
        Lbd:
            return r0
        Lbe:
            r10 = move-exception
            java.lang.String r11 = ""
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r2 = "MicroMsg.SDK.IAutoDBItem"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r10, r11, r0)
        Lc8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ht4.f0.checkIOEqual(android.content.ContentValues, android.database.Cursor):boolean");
    }

    public static String getColName(Field field) {
        String name;
        if (field == null || (name = field.getName()) == null || name.length() <= 0) {
            return null;
        }
        return name.startsWith(FIELD_PREFIX) ? name.substring(6) : name;
    }

    public static Cursor getCursorForProjection(ContentValues contentValues, String[] strArr) {
        int length = strArr.length;
        Object[] objArr = new Object[length];
        for (int i16 = 0; i16 < length; i16++) {
            objArr[i16] = contentValues.get(strArr[i16]);
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    public static Field[] getValidFields(Class<?> cls) {
        return initAutoDBInfo(cls).f264825a;
    }

    public static e0 initAutoDBInfo(Class cls) {
        String str;
        int iPrimaryKey;
        e0 e0Var = new e0();
        LinkedList linkedList = new LinkedList();
        for (Field field : cls.getDeclaredFields()) {
            int modifiers = field.getModifiers();
            String name = field.getName();
            if (name != null && Modifier.isPublic(modifiers) && !Modifier.isFinal(modifiers)) {
                String strSubstring = name.startsWith(FIELD_PREFIX) ? name.substring(6) : name;
                if (field.isAnnotationPresent(k0.class)) {
                    if (((k0) field.getAnnotation(k0.class)).primaryKey() == 1) {
                        e0Var.f264826b = strSubstring;
                    }
                } else if (!name.startsWith(FIELD_PREFIX)) {
                }
                if (!x8.K0(strSubstring)) {
                    if (strSubstring.equals("rowid")) {
                        nh5.a.g("field_rowid reserved by MAutoDBItem, change now!", false);
                    }
                    linkedList.add(field);
                }
            }
        }
        Field[] fieldArr = (Field[]) linkedList.toArray(new Field[0]);
        e0Var.f264825a = fieldArr;
        String[] strArr = new String[fieldArr.length + 1];
        for (int i16 = 0; i16 < fieldArr.length; i16++) {
            strArr[i16] = getColName(fieldArr[i16]);
            nh5.a.g("getFullColumns failed:" + fieldArr[i16].getName(), !x8.K0(strArr[i16]));
        }
        strArr[fieldArr.length] = "rowid";
        e0Var.f264827c = strArr;
        Field[] fieldArr2 = e0Var.f264825a;
        HashMap map = new HashMap();
        for (Field field2 : fieldArr2) {
            String str2 = (String) ((HashMap) d0.f264824a).get(field2.getType());
            if (str2 == null) {
                m2.e(TAG, "failed identify on column: " + field2.getName() + ", skipped", null);
            } else {
                String colName = getColName(field2);
                if (!x8.K0(colName)) {
                    map.put(colName, str2);
                }
            }
        }
        e0Var.f264828d = map;
        Field[] fieldArr3 = e0Var.f264825a;
        StringBuilder sb6 = new StringBuilder();
        int i17 = 0;
        while (i17 < fieldArr3.length) {
            Field field3 = fieldArr3[i17];
            String str3 = (String) ((HashMap) d0.f264824a).get(field3.getType());
            if (str3 == null) {
                m2.e(TAG, "failed identify on column: " + field3.getName() + ", skipped", null);
            } else {
                String colName2 = getColName(field3);
                if (!x8.K0(colName2)) {
                    if (field3.isAnnotationPresent(k0.class)) {
                        str = " default '" + ((k0) field3.getAnnotation(k0.class)).defValue() + "' ";
                        iPrimaryKey = ((k0) field3.getAnnotation(k0.class)).primaryKey();
                    } else {
                        str = "";
                        iPrimaryKey = 0;
                    }
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(colName2);
                    sb7.append(" ");
                    sb7.append(str3);
                    sb7.append(str);
                    sb7.append(iPrimaryKey == 1 ? " PRIMARY KEY " : "");
                    sb6.append(sb7.toString());
                    sb6.append(i17 != fieldArr3.length - 1 ? ", " : "");
                }
            }
            i17++;
        }
        e0Var.f264829e = sb6.toString();
        return e0Var;
    }

    public void convertFrom(ContentValues contentValues, boolean z16) {
    }

    public abstract void convertFrom(Cursor cursor);

    public abstract ContentValues convertTo();

    public void createMyTable(i0 i0Var) {
    }

    public abstract e0 getDBInfo();

    public kt4.e getObserverOwner() {
        return new kt4.e();
    }

    public Object getPrimaryKeyValue() {
        return "";
    }

    public lt4.i0 getTable() {
        return new lt4.i0(getTableName());
    }

    public String getTableName() {
        return "";
    }

    public Object toJSON() {
        return "";
    }
}
