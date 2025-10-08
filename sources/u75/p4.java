package u75;

import com.tencent.pigeon.voipmp.ShutdownCode;
import com.tencent.pigeon.voipmp.TalkState;

/* loaded from: classes11.dex */
public abstract /* synthetic */ class p4 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f371121a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f371122b;

    static {
        int[] iArr = new int[TalkState.values().length];
        try {
            iArr[TalkState.INVITING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TalkState.INVITED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TalkState.TALKING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[TalkState.CALLEND.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f371121a = iArr;
        int[] iArr2 = new int[ShutdownCode.values().length];
        try {
            iArr2[ShutdownCode.CRASH.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ShutdownCode.OTHER_APP_BROKEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ShutdownCode.WEAK_NET_BROKEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[ShutdownCode.REC_ERROR_BROKEN.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        f371122b = iArr2;
    }
}
