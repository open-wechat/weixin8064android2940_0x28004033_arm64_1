package kr0;

import com.tencent.maas.camstudio.gesture.MJGestureEvent;
import com.tencent.maas.camstudio.o;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class j {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f293735a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f293736b;

    static {
        int[] iArr = new int[MJGestureEvent.MJGesturePhase.values().length];
        try {
            iArr[MJGestureEvent.MJGesturePhase.Began.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MJGestureEvent.MJGesturePhase.Changed.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MJGestureEvent.MJGesturePhase.Ended.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f293735a = iArr;
        int[] iArr2 = new int[o.values().length];
        try {
            iArr2[2] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[4] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        f293736b = iArr2;
    }
}
