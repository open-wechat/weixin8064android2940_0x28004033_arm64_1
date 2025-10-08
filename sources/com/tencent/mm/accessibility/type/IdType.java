package com.tencent.mm.accessibility.type;

import kotlin.Metadata;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/accessibility/type/IdType;", "", "(Ljava/lang/String;I)V", "Layout", "Id", "String", "Unknow", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class IdType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ IdType[] $VALUES;
    public static final IdType Layout = new IdType("Layout", 0);
    public static final IdType Id = new IdType("Id", 1);
    public static final IdType String = new IdType("String", 2);
    public static final IdType Unknow = new IdType("Unknow", 3);

    private static final /* synthetic */ IdType[] $values() {
        return new IdType[]{Layout, Id, String, Unknow};
    }

    static {
        IdType[] idTypeArr$values = $values();
        $VALUES = idTypeArr$values;
        $ENTRIES = b.a(idTypeArr$values);
    }

    private IdType(String str, int i16) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static IdType valueOf(String str) {
        return (IdType) Enum.valueOf(IdType.class, str);
    }

    public static IdType[] values() {
        return (IdType[]) $VALUES.clone();
    }
}
