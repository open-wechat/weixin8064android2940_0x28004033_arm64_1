package ke;

import io.flutter.embedding.engine.systemchannels.TextInputChannel;

/* loaded from: classes12.dex */
public abstract /* synthetic */ class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f288721a;

    static {
        int[] iArr = new int[TextInputChannel.WxKeyboardType.values().length];
        try {
            iArr[TextInputChannel.WxKeyboardType.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TextInputChannel.WxKeyboardType.NUMBER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TextInputChannel.WxKeyboardType.DIGIT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[TextInputChannel.WxKeyboardType.IDCARD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[TextInputChannel.WxKeyboardType.SAFEPASSWORD.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f288721a = iArr;
    }
}
