package s82;

import com.tencent.trtc.TXChorusMusicPlayer;

/* loaded from: classes14.dex */
public abstract /* synthetic */ class w {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f353813a;

    static {
        int[] iArr = new int[TXChorusMusicPlayer.TXChorusRole.values().length];
        try {
            iArr[TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TXChorusMusicPlayer.TXChorusRole.TXChorusRoleBackSinger.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TXChorusMusicPlayer.TXChorusRole.TXChorusRoleAnchor.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f353813a = iArr;
    }
}
