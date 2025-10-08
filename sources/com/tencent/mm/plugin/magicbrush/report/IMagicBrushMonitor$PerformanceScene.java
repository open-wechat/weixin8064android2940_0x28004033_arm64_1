package com.tencent.mm.plugin.magicbrush.report;

import kotlin.Metadata;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0011"}, d2 = {"com/tencent/mm/plugin/magicbrush/report/IMagicBrushMonitor$PerformanceScene", "", "Lcom/tencent/mm/plugin/magicbrush/report/IMagicBrushMonitor$PerformanceScene;", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "Start", "Ready", "FirstFrameFromStart", "FirstFrameFromReady", "PreloadDone", "FlutterFirstFrameFromCreate", "FrameSetCache", "mb-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class IMagicBrushMonitor$PerformanceScene {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ IMagicBrushMonitor$PerformanceScene[] $VALUES;
    private final int value;
    public static final IMagicBrushMonitor$PerformanceScene Start = new IMagicBrushMonitor$PerformanceScene("Start", 0, 1);
    public static final IMagicBrushMonitor$PerformanceScene Ready = new IMagicBrushMonitor$PerformanceScene("Ready", 1, 2);
    public static final IMagicBrushMonitor$PerformanceScene FirstFrameFromStart = new IMagicBrushMonitor$PerformanceScene("FirstFrameFromStart", 2, 3);
    public static final IMagicBrushMonitor$PerformanceScene FirstFrameFromReady = new IMagicBrushMonitor$PerformanceScene("FirstFrameFromReady", 3, 4);
    public static final IMagicBrushMonitor$PerformanceScene PreloadDone = new IMagicBrushMonitor$PerformanceScene("PreloadDone", 4, 5);
    public static final IMagicBrushMonitor$PerformanceScene FlutterFirstFrameFromCreate = new IMagicBrushMonitor$PerformanceScene("FlutterFirstFrameFromCreate", 5, 6);
    public static final IMagicBrushMonitor$PerformanceScene FrameSetCache = new IMagicBrushMonitor$PerformanceScene("FrameSetCache", 6, 7);

    private static final /* synthetic */ IMagicBrushMonitor$PerformanceScene[] $values() {
        return new IMagicBrushMonitor$PerformanceScene[]{Start, Ready, FirstFrameFromStart, FirstFrameFromReady, PreloadDone, FlutterFirstFrameFromCreate, FrameSetCache};
    }

    static {
        IMagicBrushMonitor$PerformanceScene[] iMagicBrushMonitor$PerformanceSceneArr$values = $values();
        $VALUES = iMagicBrushMonitor$PerformanceSceneArr$values;
        $ENTRIES = b.a(iMagicBrushMonitor$PerformanceSceneArr$values);
    }

    private IMagicBrushMonitor$PerformanceScene(String str, int i16, int i17) {
        this.value = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static IMagicBrushMonitor$PerformanceScene valueOf(String str) {
        return (IMagicBrushMonitor$PerformanceScene) Enum.valueOf(IMagicBrushMonitor$PerformanceScene.class, str);
    }

    public static IMagicBrushMonitor$PerformanceScene[] values() {
        return (IMagicBrushMonitor$PerformanceScene[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
