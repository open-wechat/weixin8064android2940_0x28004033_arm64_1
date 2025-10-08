package com.tencent.mm.accessibility.type;

import kotlin.Metadata;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/accessibility/type/ViewType;", "", "(Ljava/lang/String;I)V", "Button", "TextView", "CheckBox", "SeekBar", "EditText", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ViewType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ViewType[] $VALUES;
    public static final ViewType Button = new ViewType("Button", 0);
    public static final ViewType TextView = new ViewType("TextView", 1);
    public static final ViewType CheckBox = new ViewType("CheckBox", 2);
    public static final ViewType SeekBar = new ViewType("SeekBar", 3);
    public static final ViewType EditText = new ViewType("EditText", 4);

    private static final /* synthetic */ ViewType[] $values() {
        return new ViewType[]{Button, TextView, CheckBox, SeekBar, EditText};
    }

    static {
        ViewType[] viewTypeArr$values = $values();
        $VALUES = viewTypeArr$values;
        $ENTRIES = b.a(viewTypeArr$values);
    }

    private ViewType(String str, int i16) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static ViewType valueOf(String str) {
        return (ViewType) Enum.valueOf(ViewType.class, str);
    }

    public static ViewType[] values() {
        return (ViewType[]) $VALUES.clone();
    }
}
