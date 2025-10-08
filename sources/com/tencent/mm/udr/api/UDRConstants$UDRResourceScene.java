package com.tencent.mm.udr.api;

import kotlin.Metadata;
import wh5.a;
import wh5.b;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012\u00a8\u0006\u0013"}, d2 = {"com/tencent/mm/udr/api/UDRConstants$UDRResourceScene", "", "Lcom/tencent/mm/udr/api/UDRConstants$UDRResourceScene;", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "Check", "BatchCheck", "PeriodCheck", "Download", "Clean", "Update", "SpecifiedCheck", "BugFixCDN", "UserClean", "udr-common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class UDRConstants$UDRResourceScene extends Enum<UDRConstants$UDRResourceScene> {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ UDRConstants$UDRResourceScene[] $VALUES;
    private final int value;
    public static final UDRConstants$UDRResourceScene Check = new UDRConstants$UDRResourceScene("Check", 0, 1);
    public static final UDRConstants$UDRResourceScene BatchCheck = new UDRConstants$UDRResourceScene("BatchCheck", 1, 2);
    public static final UDRConstants$UDRResourceScene PeriodCheck = new UDRConstants$UDRResourceScene("PeriodCheck", 2, 3);
    public static final UDRConstants$UDRResourceScene Download = new UDRConstants$UDRResourceScene("Download", 3, 4);
    public static final UDRConstants$UDRResourceScene Clean = new UDRConstants$UDRResourceScene("Clean", 4, 5);
    public static final UDRConstants$UDRResourceScene Update = new UDRConstants$UDRResourceScene("Update", 5, 6);
    public static final UDRConstants$UDRResourceScene SpecifiedCheck = new UDRConstants$UDRResourceScene("SpecifiedCheck", 6, 7);
    public static final UDRConstants$UDRResourceScene BugFixCDN = new UDRConstants$UDRResourceScene("BugFixCDN", 7, 8);
    public static final UDRConstants$UDRResourceScene UserClean = new UDRConstants$UDRResourceScene("UserClean", 8, 9);

    private static final /* synthetic */ UDRConstants$UDRResourceScene[] $values() {
        return new UDRConstants$UDRResourceScene[]{Check, BatchCheck, PeriodCheck, Download, Clean, Update, SpecifiedCheck, BugFixCDN, UserClean};
    }

    static {
        UDRConstants$UDRResourceScene[] uDRConstants$UDRResourceSceneArr$values = $values();
        $VALUES = uDRConstants$UDRResourceSceneArr$values;
        $ENTRIES = b.a(uDRConstants$UDRResourceSceneArr$values);
    }

    private UDRConstants$UDRResourceScene(String str, int i16, int i17) {
        super(str, i16);
        this.value = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static UDRConstants$UDRResourceScene valueOf(String str) {
        return (UDRConstants$UDRResourceScene) Enum.valueOf(UDRConstants$UDRResourceScene.class, str);
    }

    public static UDRConstants$UDRResourceScene[] values() {
        return (UDRConstants$UDRResourceScene[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
