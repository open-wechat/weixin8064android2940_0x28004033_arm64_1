package my2;

import com.tencent.ilink.network.CloudCgiType;

/* loaded from: classes14.dex */
public abstract /* synthetic */ class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f307719a;

    static {
        int[] iArr = new int[CloudCgiType.values().length];
        try {
            iArr[CloudCgiType.kAuthRequest.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CloudCgiType.kTransferRequest.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f307719a = iArr;
    }
}
