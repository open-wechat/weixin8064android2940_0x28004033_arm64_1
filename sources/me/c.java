package me;

import io.flutter.embedding.engine.systemchannels.PlatformChannel;

/* loaded from: classes12.dex */
public abstract /* synthetic */ class c {

    /* renamed from: a */
    public static final /* synthetic */ int[] f304376a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f304377b;

    /* renamed from: c */
    public static final /* synthetic */ int[] f304378c;

    static {
        int[] iArr = new int[PlatformChannel.Brightness.values().length];
        f304378c = iArr;
        try {
            iArr[PlatformChannel.Brightness.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f304378c[PlatformChannel.Brightness.LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[PlatformChannel.SystemUiOverlay.values().length];
        f304377b = iArr2;
        try {
            iArr2[PlatformChannel.SystemUiOverlay.TOP_OVERLAYS.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f304377b[PlatformChannel.SystemUiOverlay.BOTTOM_OVERLAYS.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr3 = new int[PlatformChannel.HapticFeedbackType.values().length];
        f304376a = iArr3;
        try {
            iArr3[PlatformChannel.HapticFeedbackType.STANDARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f304376a[PlatformChannel.HapticFeedbackType.LIGHT_IMPACT.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f304376a[PlatformChannel.HapticFeedbackType.MEDIUM_IMPACT.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f304376a[PlatformChannel.HapticFeedbackType.HEAVY_IMPACT.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f304376a[PlatformChannel.HapticFeedbackType.SELECTION_CLICK.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
    }
}
