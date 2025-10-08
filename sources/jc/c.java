package jc;

import com.tencent.kinda.gen.BioType;

/* loaded from: classes10.dex */
public abstract /* synthetic */ class c {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f279055a;

    static {
        int[] iArr = new int[BioType.values().length];
        try {
            iArr[BioType.FINGERPRINT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BioType.FACEID.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f279055a = iArr;
    }
}
