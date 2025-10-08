package q2;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class k {
    public static final int a(long j16, long j17) {
        boolean zB = b(j16);
        return zB != b(j17) ? zB ? -1 : 1 : (int) Math.signum(Float.intBitsToFloat((int) (j16 >> 32)) - Float.intBitsToFloat((int) (j17 >> 32)));
    }

    public static final boolean b(long j16) {
        return ((int) (j16 & KeyboardMap.kValueMask)) != 0;
    }
}
