package com.tencent.wcdb.base;

import com.tencent.wcdb.winq.ColumnType;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes10.dex */
public class Value {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Object value;

    /* renamed from: com.tencent.wcdb.base.Value$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$wcdb$winq$ColumnType;

        static {
            int[] iArr = new int[ColumnType.values().length];
            $SwitchMap$com$tencent$wcdb$winq$ColumnType = iArr;
            try {
                iArr[ColumnType.Null.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.Integer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.Float.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.Text.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.BLOB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public Value() {
        this.value = null;
    }

    public boolean equals(Object obj) {
        if (obj == this || obj == this.value) {
            return true;
        }
        if (obj instanceof Value) {
            Value value = (Value) obj;
            int i16 = AnonymousClass1.$SwitchMap$com$tencent$wcdb$winq$ColumnType[getType().ordinal()];
            if (i16 == 1) {
                return value.getLong() == 0;
            }
            if (i16 == 2) {
                return ((Long) this.value).longValue() == value.getLong();
            }
            if (i16 == 3) {
                return ((Double) this.value).doubleValue() == value.getDouble();
            }
            if (i16 == 4) {
                return this.value.equals(value.getText());
            }
            if (i16 == 5) {
                return Arrays.equals((byte[]) this.value, value.getBLOB());
            }
        }
        return Objects.deepEquals(obj, this.value);
    }

    public byte[] getBLOB() {
        Object obj = this.value;
        if (obj == null) {
            return null;
        }
        return obj instanceof byte[] ? (byte[]) obj : obj.toString().getBytes();
    }

    public boolean getBool() {
        return getLong() != 0;
    }

    public byte getByte() {
        return (byte) getLong();
    }

    public double getDouble() {
        Object obj = this.value;
        if (!(obj instanceof Double) && !(obj instanceof Long)) {
            if (!(obj instanceof String)) {
                return 0.0d;
            }
            try {
                return Double.parseDouble((String) obj);
            } catch (NumberFormatException unused) {
                return 0.0d;
            }
        }
        return ((Double) obj).doubleValue();
    }

    public float getFloat() {
        return (float) getDouble();
    }

    public int getInt() {
        return (int) getLong();
    }

    public long getLong() {
        Object obj = this.value;
        if (!(obj instanceof Long) && !(obj instanceof Double)) {
            if (!(obj instanceof String)) {
                return 0L;
            }
            try {
                return Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                return 0L;
            }
        }
        return ((Long) obj).longValue();
    }

    public short getShort() {
        return (short) getLong();
    }

    public String getText() {
        Object obj = this.value;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof byte[]) {
            return new String((byte[]) obj);
        }
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public ColumnType getType() {
        Object obj = this.value;
        if (obj == null) {
            return ColumnType.Null;
        }
        Class<?> cls = obj.getClass();
        if (cls == Long.class) {
            return ColumnType.Integer;
        }
        if (cls == String.class) {
            return ColumnType.Text;
        }
        if (cls == byte[].class) {
            return ColumnType.BLOB;
        }
        if (cls == Double.class) {
            return ColumnType.Float;
        }
        throw new AssertionError();
    }

    public int hashCode() {
        Object obj = this.value;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public Value(boolean z16) {
        this.value = Long.valueOf(z16 ? 1L : 0L);
    }

    public Value(byte b16) {
        this.value = Long.valueOf(b16);
    }

    public Value(int i16) {
        this.value = Long.valueOf(i16);
    }

    public Value(long j16) {
        this.value = Long.valueOf(j16);
    }

    public Value(float f16) {
        this.value = Double.valueOf(f16);
    }

    public Value(double d16) {
        this.value = Double.valueOf(d16);
    }

    public Value(String str) {
        this.value = str;
    }

    public Value(byte[] bArr) {
        this.value = bArr;
    }

    public Value(Object obj) {
        if (obj == null) {
            this.value = null;
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls != Long.class && cls != Double.class && cls != String.class && cls != byte[].class) {
            if (cls != Integer.class && cls != Short.class && cls != Byte.class) {
                if (cls == Float.class) {
                    this.value = Double.valueOf(((Number) obj).doubleValue());
                    return;
                } else {
                    this.value = obj.toString();
                    return;
                }
            }
            this.value = Long.valueOf(((Number) obj).longValue());
            return;
        }
        this.value = obj;
    }

    public Value(Value value) {
        this(value == null ? null : value.value);
    }
}
