package com.tencent.luggage.xweb_ext.extendplugin.component.live.livepusher;

import ff.k1;
import kotlin.Metadata;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\fj\u0002\b\r\u00a8\u0006\u000e"}, d2 = {"com/tencent/luggage/xweb_ext/extendplugin/component/live/livepusher/StickerItemInfo$StickerBackType", "", "Lcom/tencent/luggage/xweb_ext/extendplugin/component/live/livepusher/StickerItemInfo$StickerBackType;", "", "jsonVal", "I", "getJsonVal", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", "ff/k1", "BACKGROUND", "HUMAN_REGION", "luggage-xweb-ext_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerItemInfo$StickerBackType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ StickerItemInfo$StickerBackType[] $VALUES;
    public static final k1 Companion;
    private final int jsonVal;
    public static final StickerItemInfo$StickerBackType BACKGROUND = new StickerItemInfo$StickerBackType("BACKGROUND", 0, 0);
    public static final StickerItemInfo$StickerBackType HUMAN_REGION = new StickerItemInfo$StickerBackType("HUMAN_REGION", 1, 1);

    private static final /* synthetic */ StickerItemInfo$StickerBackType[] $values() {
        return new StickerItemInfo$StickerBackType[]{BACKGROUND, HUMAN_REGION};
    }

    static {
        StickerItemInfo$StickerBackType[] stickerItemInfo$StickerBackTypeArr$values = $values();
        $VALUES = stickerItemInfo$StickerBackTypeArr$values;
        $ENTRIES = b.a(stickerItemInfo$StickerBackTypeArr$values);
        Companion = new k1(null);
    }

    private StickerItemInfo$StickerBackType(String str, int i16, int i17) {
        this.jsonVal = i17;
    }

    public static final StickerItemInfo$StickerBackType from(int i16) {
        Companion.getClass();
        for (StickerItemInfo$StickerBackType stickerItemInfo$StickerBackType : values()) {
            if (i16 == stickerItemInfo$StickerBackType.getJsonVal()) {
                return stickerItemInfo$StickerBackType;
            }
        }
        return null;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static StickerItemInfo$StickerBackType valueOf(String str) {
        return (StickerItemInfo$StickerBackType) Enum.valueOf(StickerItemInfo$StickerBackType.class, str);
    }

    public static StickerItemInfo$StickerBackType[] values() {
        return (StickerItemInfo$StickerBackType[]) $VALUES.clone();
    }

    public final int getJsonVal() {
        return this.jsonVal;
    }
}
