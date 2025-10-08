package com.tencent.mm.magicbrush.plugin.scl.reporter;

import kotlin.Metadata;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000e"}, d2 = {"com/tencent/mm/magicbrush/plugin/scl/reporter/MagicSclBrandReporter$PreloadScene", "", "Lcom/tencent/mm/magicbrush/plugin/scl/reporter/MagicSclBrandReporter$PreloadScene;", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "NoPreload", "OutBox", "InBox", "Expose", "mb-plugin-scl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MagicSclBrandReporter$PreloadScene {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ MagicSclBrandReporter$PreloadScene[] $VALUES;
    private final int value;
    public static final MagicSclBrandReporter$PreloadScene NoPreload = new MagicSclBrandReporter$PreloadScene("NoPreload", 0, 0);
    public static final MagicSclBrandReporter$PreloadScene OutBox = new MagicSclBrandReporter$PreloadScene("OutBox", 1, 1);
    public static final MagicSclBrandReporter$PreloadScene InBox = new MagicSclBrandReporter$PreloadScene("InBox", 2, 2);
    public static final MagicSclBrandReporter$PreloadScene Expose = new MagicSclBrandReporter$PreloadScene("Expose", 3, 3);

    private static final /* synthetic */ MagicSclBrandReporter$PreloadScene[] $values() {
        return new MagicSclBrandReporter$PreloadScene[]{NoPreload, OutBox, InBox, Expose};
    }

    static {
        MagicSclBrandReporter$PreloadScene[] magicSclBrandReporter$PreloadSceneArr$values = $values();
        $VALUES = magicSclBrandReporter$PreloadSceneArr$values;
        $ENTRIES = b.a(magicSclBrandReporter$PreloadSceneArr$values);
    }

    private MagicSclBrandReporter$PreloadScene(String str, int i16, int i17) {
        this.value = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static MagicSclBrandReporter$PreloadScene valueOf(String str) {
        return (MagicSclBrandReporter$PreloadScene) Enum.valueOf(MagicSclBrandReporter$PreloadScene.class, str);
    }

    public static MagicSclBrandReporter$PreloadScene[] values() {
        return (MagicSclBrandReporter$PreloadScene[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
