package com.tencent.luggage.xweb_ext.extendplugin.component.live.livepusher;

import ff.l1;
import kotlin.Metadata;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001f\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!\u00a8\u0006\""}, d2 = {"com/tencent/luggage/xweb_ext/extendplugin/component/live/livepusher/StickerItemInfo$TriggerAction", "", "Lcom/tencent/luggage/xweb_ext/extendplugin/component/live/livepusher/StickerItemInfo$TriggerAction;", "", "jsonVal", "I", "getJsonVal", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", "ff/l1", "DEFAULT_ACTION_LOOP", "FACE_ACTION_MOUTH_OPEN", "FACE_ACTION_MOUTH_KISS", "FACE_ACTION_LEFT_EYE_BLINK", "FACE_ACTION_RIGHT_EYE_BLINK", "FACE_ACTION_EYE_BLINK", "FACE_ACTION_EYEBROW_UP", "FACE_ACTION_HEAD_SHAKE", "FACE_ACTION_HEAD_NOD", "HAND_ACTION_HEART", "HAND_ACTION_PAPER", "HAND_ACTION_SCISSOR", "HAND_ACTION_FIST", "HAND_ACTION_ONE", "HAND_ACTION_LOVE", "HAND_ACTION_LIKE", "HAND_ACTION_OK", "HAND_ACTION_ROCK", "HAND_ACTION_SIX", "HAND_ACTION_EIGHT", "HAND_ACTION_LIFT", "HAND_ACTION_GOOD_FORTUNE", "luggage-xweb-ext_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerItemInfo$TriggerAction {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ StickerItemInfo$TriggerAction[] $VALUES;
    public static final l1 Companion;
    private final int jsonVal;
    public static final StickerItemInfo$TriggerAction DEFAULT_ACTION_LOOP = new StickerItemInfo$TriggerAction("DEFAULT_ACTION_LOOP", 0, -1);
    public static final StickerItemInfo$TriggerAction FACE_ACTION_MOUTH_OPEN = new StickerItemInfo$TriggerAction("FACE_ACTION_MOUTH_OPEN", 1, 10);
    public static final StickerItemInfo$TriggerAction FACE_ACTION_MOUTH_KISS = new StickerItemInfo$TriggerAction("FACE_ACTION_MOUTH_KISS", 2, 11);
    public static final StickerItemInfo$TriggerAction FACE_ACTION_LEFT_EYE_BLINK = new StickerItemInfo$TriggerAction("FACE_ACTION_LEFT_EYE_BLINK", 3, 12);
    public static final StickerItemInfo$TriggerAction FACE_ACTION_RIGHT_EYE_BLINK = new StickerItemInfo$TriggerAction("FACE_ACTION_RIGHT_EYE_BLINK", 4, 13);
    public static final StickerItemInfo$TriggerAction FACE_ACTION_EYE_BLINK = new StickerItemInfo$TriggerAction("FACE_ACTION_EYE_BLINK", 5, 14);
    public static final StickerItemInfo$TriggerAction FACE_ACTION_EYEBROW_UP = new StickerItemInfo$TriggerAction("FACE_ACTION_EYEBROW_UP", 6, 15);
    public static final StickerItemInfo$TriggerAction FACE_ACTION_HEAD_SHAKE = new StickerItemInfo$TriggerAction("FACE_ACTION_HEAD_SHAKE", 7, 16);
    public static final StickerItemInfo$TriggerAction FACE_ACTION_HEAD_NOD = new StickerItemInfo$TriggerAction("FACE_ACTION_HEAD_NOD", 8, 17);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_HEART = new StickerItemInfo$TriggerAction("HAND_ACTION_HEART", 9, 100);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_PAPER = new StickerItemInfo$TriggerAction("HAND_ACTION_PAPER", 10, 101);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_SCISSOR = new StickerItemInfo$TriggerAction("HAND_ACTION_SCISSOR", 11, 102);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_FIST = new StickerItemInfo$TriggerAction("HAND_ACTION_FIST", 12, 103);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_ONE = new StickerItemInfo$TriggerAction("HAND_ACTION_ONE", 13, 104);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_LOVE = new StickerItemInfo$TriggerAction("HAND_ACTION_LOVE", 14, 105);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_LIKE = new StickerItemInfo$TriggerAction("HAND_ACTION_LIKE", 15, 106);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_OK = new StickerItemInfo$TriggerAction("HAND_ACTION_OK", 16, 107);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_ROCK = new StickerItemInfo$TriggerAction("HAND_ACTION_ROCK", 17, 108);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_SIX = new StickerItemInfo$TriggerAction("HAND_ACTION_SIX", 18, 109);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_EIGHT = new StickerItemInfo$TriggerAction("HAND_ACTION_EIGHT", 19, 110);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_LIFT = new StickerItemInfo$TriggerAction("HAND_ACTION_LIFT", 20, 111);
    public static final StickerItemInfo$TriggerAction HAND_ACTION_GOOD_FORTUNE = new StickerItemInfo$TriggerAction("HAND_ACTION_GOOD_FORTUNE", 21, 112);

    private static final /* synthetic */ StickerItemInfo$TriggerAction[] $values() {
        return new StickerItemInfo$TriggerAction[]{DEFAULT_ACTION_LOOP, FACE_ACTION_MOUTH_OPEN, FACE_ACTION_MOUTH_KISS, FACE_ACTION_LEFT_EYE_BLINK, FACE_ACTION_RIGHT_EYE_BLINK, FACE_ACTION_EYE_BLINK, FACE_ACTION_EYEBROW_UP, FACE_ACTION_HEAD_SHAKE, FACE_ACTION_HEAD_NOD, HAND_ACTION_HEART, HAND_ACTION_PAPER, HAND_ACTION_SCISSOR, HAND_ACTION_FIST, HAND_ACTION_ONE, HAND_ACTION_LOVE, HAND_ACTION_LIKE, HAND_ACTION_OK, HAND_ACTION_ROCK, HAND_ACTION_SIX, HAND_ACTION_EIGHT, HAND_ACTION_LIFT, HAND_ACTION_GOOD_FORTUNE};
    }

    static {
        StickerItemInfo$TriggerAction[] stickerItemInfo$TriggerActionArr$values = $values();
        $VALUES = stickerItemInfo$TriggerActionArr$values;
        $ENTRIES = b.a(stickerItemInfo$TriggerActionArr$values);
        Companion = new l1(null);
    }

    private StickerItemInfo$TriggerAction(String str, int i16, int i17) {
        this.jsonVal = i17;
    }

    public static final StickerItemInfo$TriggerAction from(int i16) {
        Companion.getClass();
        for (StickerItemInfo$TriggerAction stickerItemInfo$TriggerAction : values()) {
            if (i16 == stickerItemInfo$TriggerAction.getJsonVal()) {
                return stickerItemInfo$TriggerAction;
            }
        }
        return null;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static StickerItemInfo$TriggerAction valueOf(String str) {
        return (StickerItemInfo$TriggerAction) Enum.valueOf(StickerItemInfo$TriggerAction.class, str);
    }

    public static StickerItemInfo$TriggerAction[] values() {
        return (StickerItemInfo$TriggerAction[]) $VALUES.clone();
    }

    public final int getJsonVal() {
        return this.jsonVal;
    }
}
