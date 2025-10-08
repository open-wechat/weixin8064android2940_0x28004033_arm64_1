package gp3;

/* loaded from: classes7.dex */
public class a extends com.tencent.mm.protobuf.e {
    public a() {
        super(new com.tencent.mm.protobuf.j[0]);
    }

    public final Boolean getBooleanWrapper(int i16) {
        Object orDefault = getOrDefault(i16);
        if (orDefault instanceof Boolean) {
            return (Boolean) orDefault;
        }
        return null;
    }

    public final Double getDoubleWrapper(int i16) {
        Object orDefault = getOrDefault(i16);
        if (orDefault instanceof Double) {
            return (Double) orDefault;
        }
        return null;
    }

    public final Float getFloatWrapper(int i16) {
        return (Float) getOrDefault(i16);
    }

    public final Integer getIntegerWrapper(int i16) {
        return (Integer) getOrDefault(i16);
    }

    public final Long getLongWrapper(int i16) {
        return (Long) getOrDefault(i16);
    }
}
