package ht4;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f264824a;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        f264824a = map3;
        try {
            map.put(byte[].class, new l());
            map.put(Short.TYPE, new v());
            map.put(Short.class, new w());
            Class cls = Boolean.TYPE;
            map.put(cls, new x());
            map.put(Boolean.class, new y());
            Class cls2 = Integer.TYPE;
            map.put(cls2, new z());
            map.put(Integer.class, new a0());
            Class cls3 = Float.TYPE;
            map.put(cls3, new b0());
            map.put(Float.class, new c0());
            map.put(Double.TYPE, new b());
            map.put(Double.class, new c());
            Class cls4 = Long.TYPE;
            map.put(cls4, new d());
            map.put(Long.class, new e());
            map.put(String.class, new f());
            map2.put(byte[].class, new g());
            map2.put(Short.TYPE, new h());
            map2.put(Short.class, new i());
            map2.put(cls, new j());
            map2.put(Boolean.class, new k());
            map2.put(cls2, new m());
            map2.put(Integer.class, new n());
            map2.put(cls3, new o());
            map2.put(Float.class, new p());
            map2.put(Double.TYPE, new q());
            map2.put(Double.class, new r());
            map2.put(cls4, new s());
            map2.put(Long.class, new t());
            map2.put(String.class, new u());
            map3.put(byte[].class, "BLOB");
            map3.put(Short.TYPE, "SHORT");
            map3.put(Short.class, "SHORT");
            map3.put(cls, "INTEGER");
            map3.put(Boolean.class, "INTEGER");
            map3.put(cls2, "INTEGER");
            map3.put(Integer.class, "INTEGER");
            map3.put(cls3, "FLOAT");
            map3.put(Float.class, "FLOAT");
            map3.put(Double.TYPE, "DOUBLE");
            map3.put(Double.class, "DOUBLE");
            map3.put(cls4, "LONG");
            map3.put(Long.class, "LONG");
            map3.put(String.class, "TEXT");
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_getBlob(Field field, Object obj, ContentValues contentValues) {
        try {
            contentValues.put(f0.getColName(field), (byte[]) field.get(obj));
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_getBoolean(Field field, Object obj, ContentValues contentValues) {
        try {
            contentValues.put(f0.getColName(field), Integer.valueOf(field.getBoolean(obj) ? 1 : 0));
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_getDouble(Field field, Object obj, ContentValues contentValues) {
        try {
            if (field.getType().equals(Double.TYPE)) {
                contentValues.put(f0.getColName(field), Double.valueOf(field.getDouble(obj)));
            } else {
                contentValues.put(f0.getColName(field), (Double) field.get(obj));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_getFloat(Field field, Object obj, ContentValues contentValues) {
        try {
            if (field.getType().equals(Float.TYPE)) {
                contentValues.put(f0.getColName(field), Float.valueOf(field.getFloat(obj)));
            } else {
                contentValues.put(f0.getColName(field), (Float) field.get(obj));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_getInt(Field field, Object obj, ContentValues contentValues) {
        try {
            if (field.getType().equals(Integer.TYPE)) {
                contentValues.put(f0.getColName(field), Integer.valueOf(field.getInt(obj)));
            } else {
                contentValues.put(f0.getColName(field), (Integer) field.get(obj));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_getLong(Field field, Object obj, ContentValues contentValues) {
        try {
            if (field.getType().equals(Long.TYPE)) {
                contentValues.put(f0.getColName(field), Long.valueOf(field.getLong(obj)));
            } else {
                contentValues.put(f0.getColName(field), (Long) field.get(obj));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_getShort(Field field, Object obj, ContentValues contentValues) {
        try {
            contentValues.put(f0.getColName(field), Short.valueOf(field.getShort(obj)));
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_getString(Field field, Object obj, ContentValues contentValues) {
        try {
            contentValues.put(f0.getColName(field), (String) field.get(obj));
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_setBlob(Field field, Object obj, Cursor cursor, int i16) throws IllegalAccessException, IllegalArgumentException {
        try {
            field.set(obj, cursor.getBlob(i16));
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_setBoolean(Field field, Object obj, Cursor cursor, int i16) throws IllegalAccessException, IllegalArgumentException {
        try {
            if (field.getType().equals(Boolean.TYPE)) {
                field.setBoolean(obj, cursor.getInt(i16) != 0);
            } else {
                field.set(obj, Integer.valueOf(cursor.getInt(i16)));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_setDouble(Field field, Object obj, Cursor cursor, int i16) throws IllegalAccessException, IllegalArgumentException {
        try {
            if (field.getType().equals(Double.TYPE)) {
                field.setDouble(obj, cursor.getDouble(i16));
            } else {
                field.set(obj, Double.valueOf(cursor.getDouble(i16)));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_setFloat(Field field, Object obj, Cursor cursor, int i16) throws IllegalAccessException, IllegalArgumentException {
        try {
            if (field.getType().equals(Float.TYPE)) {
                field.setFloat(obj, cursor.getFloat(i16));
            } else {
                field.set(obj, Float.valueOf(cursor.getFloat(i16)));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_setInt(Field field, Object obj, Cursor cursor, int i16) throws IllegalAccessException, IllegalArgumentException {
        try {
            if (field.getType().equals(Integer.TYPE)) {
                field.setInt(obj, cursor.getInt(i16));
            } else {
                field.set(obj, Integer.valueOf(cursor.getInt(i16)));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_setLong(Field field, Object obj, Cursor cursor, int i16) throws IllegalAccessException, IllegalArgumentException {
        try {
            if (field.getType().equals(Long.TYPE)) {
                field.setLong(obj, cursor.getLong(i16));
            } else {
                field.set(obj, Long.valueOf(cursor.getLong(i16)));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_setShort(Field field, Object obj, Cursor cursor, int i16) throws IllegalAccessException, IllegalArgumentException {
        try {
            if (field.getType().equals(Short.TYPE)) {
                field.setShort(obj, cursor.getShort(i16));
            } else {
                field.set(obj, Short.valueOf(cursor.getShort(i16)));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }

    public static void keep_setString(Field field, Object obj, Cursor cursor, int i16) throws IllegalAccessException, IllegalArgumentException {
        try {
            field.set(obj, cursor.getString(i16));
        } catch (Exception e16) {
            m2.n("MicroMsg.SDK.CursorFieldHelper", e16, "", new Object[0]);
        }
    }
}
