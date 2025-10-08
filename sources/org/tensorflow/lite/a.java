package org.tensorflow.lite;

/* loaded from: classes11.dex */
public enum a {
    FLOAT32(1),
    INT32(2),
    UINT8(3),
    INT64(4),
    STRING(5),
    BOOL(6),
    /* JADX INFO: Fake field, exist only in values array */
    INT8(9);


    /* renamed from: n, reason: collision with root package name */
    public static final a[] f321673n = values();

    /* renamed from: d, reason: collision with root package name */
    public final int f321675d;

    a(int i16) {
        this.f321675d = i16;
    }

    public int h() {
        switch (this) {
            case FLOAT32:
            case INT32:
                return 4;
            case UINT8:
            case INT8:
                return 1;
            case INT64:
                return 8;
            case STRING:
            case BOOL:
                return -1;
            default:
                throw new IllegalArgumentException("DataType error: DataType " + this + " is not supported yet");
        }
    }

    public String i() {
        switch (this) {
            case FLOAT32:
                return "float";
            case INT32:
                return "int";
            case UINT8:
            case INT8:
                return "byte";
            case INT64:
                return "long";
            case STRING:
                return "string";
            case BOOL:
                return "bool";
            default:
                throw new IllegalArgumentException("DataType error: DataType " + this + " is not supported yet");
        }
    }
}
