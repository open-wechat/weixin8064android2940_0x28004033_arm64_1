package com.tencent.map.lib.models;

/* loaded from: classes11.dex */
public enum DownloadPriority {
    NONE(-1),
    HIGH(0),
    MIDDLE(1),
    LOW(2);

    private final int mValue;

    /* renamed from: com.tencent.map.lib.models.DownloadPriority$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30112a;

        static {
            int[] iArr = new int[DownloadPriority.values().length];
            f30112a = iArr;
            try {
                iArr[DownloadPriority.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30112a[DownloadPriority.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30112a[DownloadPriority.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    DownloadPriority(int i16) {
        this.mValue = i16;
    }

    public static DownloadPriority get(int i16) {
        for (DownloadPriority downloadPriority : values()) {
            if (downloadPriority.mValue == i16) {
                return downloadPriority;
            }
        }
        return NONE;
    }

    public static int getThreadPriority(int i16) {
        int i17 = AnonymousClass1.f30112a[get(i16).ordinal()];
        if (i17 != 1) {
            return i17 != 2 ? 5 : 1;
        }
        return 10;
    }

    public final int getValue() {
        return this.mValue;
    }
}
