package ul;

import android.os.Parcel;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class r {

    /* renamed from: a */
    public static final Map f373966a;

    /* renamed from: b */
    public static final Map f373967b;

    static {
        HashMap map = new HashMap();
        f373966a = map;
        HashMap map2 = new HashMap();
        f373967b = map2;
        try {
            map.put(byte[].class, r.class.getMethod("keep_writeByteArray", Parcel.class, Field.class, Object.class));
            map.put(Short.TYPE, r.class.getMethod("keep_writeShort", Parcel.class, Field.class, Object.class));
            map.put(Short.class, r.class.getMethod("keep_writeShort", Parcel.class, Field.class, Object.class));
            Class cls = Boolean.TYPE;
            map.put(cls, r.class.getMethod("keep_writeBoolean", Parcel.class, Field.class, Object.class));
            map.put(Boolean.class, r.class.getMethod("keep_writeBoolean", Parcel.class, Field.class, Object.class));
            Class cls2 = Integer.TYPE;
            map.put(cls2, r.class.getMethod("keep_writeInt", Parcel.class, Field.class, Object.class));
            map.put(Integer.class, r.class.getMethod("keep_writeInt", Parcel.class, Field.class, Object.class));
            Class cls3 = Float.TYPE;
            map.put(cls3, r.class.getMethod("keep_writeFloat", Parcel.class, Field.class, Object.class));
            map.put(Float.class, r.class.getMethod("keep_writeFloat", Parcel.class, Field.class, Object.class));
            map.put(Double.TYPE, r.class.getMethod("keep_writeDouble", Parcel.class, Field.class, Object.class));
            map.put(Double.class, r.class.getMethod("keep_writeDouble", Parcel.class, Field.class, Object.class));
            Class cls4 = Long.TYPE;
            map.put(cls4, r.class.getMethod("keep_writeLong", Parcel.class, Field.class, Object.class));
            map.put(Long.class, r.class.getMethod("keep_writeLong", Parcel.class, Field.class, Object.class));
            map.put(String.class, r.class.getMethod("keep_writeString", Parcel.class, Field.class, Object.class));
            map2.put(byte[].class, r.class.getMethod("keep_readByteArray", Parcel.class, Field.class, Object.class));
            map2.put(Short.TYPE, r.class.getMethod("keep_readShort", Parcel.class, Field.class, Object.class));
            map2.put(Short.class, r.class.getMethod("keep_readShort", Parcel.class, Field.class, Object.class));
            map2.put(cls, r.class.getMethod("keep_readBoolean", Parcel.class, Field.class, Object.class));
            map2.put(Boolean.class, r.class.getMethod("keep_readBoolean", Parcel.class, Field.class, Object.class));
            map2.put(cls2, r.class.getMethod("keep_readInt", Parcel.class, Field.class, Object.class));
            map2.put(Integer.class, r.class.getMethod("keep_readInt", Parcel.class, Field.class, Object.class));
            map2.put(cls3, r.class.getMethod("keep_readFloat", Parcel.class, Field.class, Object.class));
            map2.put(Float.class, r.class.getMethod("keep_readFloat", Parcel.class, Field.class, Object.class));
            map2.put(Double.TYPE, r.class.getMethod("keep_readDouble", Parcel.class, Field.class, Object.class));
            map2.put(Double.class, r.class.getMethod("keep_readDouble", Parcel.class, Field.class, Object.class));
            map2.put(cls4, r.class.getMethod("keep_readLong", Parcel.class, Field.class, Object.class));
            map2.put(Long.class, r.class.getMethod("keep_readLong", Parcel.class, Field.class, Object.class));
            map2.put(String.class, r.class.getMethod("keep_readString", Parcel.class, Field.class, Object.class));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_readBoolean(Parcel parcel, Field field, Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            field.setBoolean(obj, parcel.readInt() != 0);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_readByteArray(Parcel parcel, Field field, Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            field.set(obj, parcel.createByteArray());
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_readDouble(Parcel parcel, Field field, Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            field.setDouble(obj, parcel.readDouble());
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_readFloat(Parcel parcel, Field field, Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            field.setFloat(obj, parcel.readFloat());
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_readInt(Parcel parcel, Field field, Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            field.setInt(obj, parcel.readInt());
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_readLong(Parcel parcel, Field field, Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            field.set(obj, Long.valueOf(parcel.readLong()));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_readShort(Parcel parcel, Field field, Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            field.setShort(obj, (short) parcel.readInt());
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_readString(Parcel parcel, Field field, Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            field.set(obj, parcel.readString());
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_writeBoolean(Parcel parcel, Field field, Object obj) {
        try {
            parcel.writeInt(field.getBoolean(obj) ? 1 : 0);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_writeByteArray(Parcel parcel, Field field, Object obj) {
        try {
            parcel.writeByteArray((byte[]) field.get(obj));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_writeDouble(Parcel parcel, Field field, Object obj) {
        try {
            parcel.writeDouble(field.getDouble(obj));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_writeFloat(Parcel parcel, Field field, Object obj) {
        try {
            parcel.writeFloat(field.getFloat(obj));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_writeInt(Parcel parcel, Field field, Object obj) {
        try {
            parcel.writeInt(field.getInt(obj));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_writeLong(Parcel parcel, Field field, Object obj) {
        try {
            parcel.writeLong(field.getLong(obj));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_writeShort(Parcel parcel, Field field, Object obj) {
        try {
            parcel.writeInt(field.getShort(obj));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }

    public static void keep_writeString(Parcel parcel, Field field, Object obj) {
        try {
            parcel.writeString((String) field.get(obj));
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
        }
    }
}
