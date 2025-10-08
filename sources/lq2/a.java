package lq2;

import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;

/* loaded from: classes13.dex */
public abstract /* synthetic */ class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f299278a;

    static {
        int[] iArr = new int[YtSDKKitFramework.YtSDKKitFrameworkWorkMode.values().length];
        f299278a = iArr;
        try {
            iArr[YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_LIPREAD_TYPE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f299278a[YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_REFLECT_TYPE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f299278a[YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTION_TYPE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f299278a[YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
