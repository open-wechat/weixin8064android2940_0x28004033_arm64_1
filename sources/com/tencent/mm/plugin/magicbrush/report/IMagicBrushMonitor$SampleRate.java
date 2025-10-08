package com.tencent.mm.plugin.magicbrush.report;

import kotlin.Metadata;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000e"}, d2 = {"com/tencent/mm/plugin/magicbrush/report/IMagicBrushMonitor$SampleRate", "", "Lcom/tencent/mm/plugin/magicbrush/report/IMagicBrushMonitor$SampleRate;", "", "value", "F", "getValue", "()F", "<init>", "(Ljava/lang/String;IF)V", "OneTenth", "OnePercent", "OneThousandth", "OneTenThousandth", "mb-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class IMagicBrushMonitor$SampleRate {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ IMagicBrushMonitor$SampleRate[] $VALUES;
    private final float value;
    public static final IMagicBrushMonitor$SampleRate OneTenth = new IMagicBrushMonitor$SampleRate("OneTenth", 0, 0.1f);
    public static final IMagicBrushMonitor$SampleRate OnePercent = new IMagicBrushMonitor$SampleRate("OnePercent", 1, 0.01f);
    public static final IMagicBrushMonitor$SampleRate OneThousandth = new IMagicBrushMonitor$SampleRate("OneThousandth", 2, 0.001f);
    public static final IMagicBrushMonitor$SampleRate OneTenThousandth = new IMagicBrushMonitor$SampleRate("OneTenThousandth", 3, 1.0E-4f);

    private static final /* synthetic */ IMagicBrushMonitor$SampleRate[] $values() {
        return new IMagicBrushMonitor$SampleRate[]{OneTenth, OnePercent, OneThousandth, OneTenThousandth};
    }

    static {
        IMagicBrushMonitor$SampleRate[] iMagicBrushMonitor$SampleRateArr$values = $values();
        $VALUES = iMagicBrushMonitor$SampleRateArr$values;
        $ENTRIES = b.a(iMagicBrushMonitor$SampleRateArr$values);
    }

    private IMagicBrushMonitor$SampleRate(String str, int i16, float f16) {
        this.value = f16;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static IMagicBrushMonitor$SampleRate valueOf(String str) {
        return (IMagicBrushMonitor$SampleRate) Enum.valueOf(IMagicBrushMonitor$SampleRate.class, str);
    }

    public static IMagicBrushMonitor$SampleRate[] values() {
        return (IMagicBrushMonitor$SampleRate[]) $VALUES.clone();
    }

    public final float getValue() {
        return this.value;
    }
}
